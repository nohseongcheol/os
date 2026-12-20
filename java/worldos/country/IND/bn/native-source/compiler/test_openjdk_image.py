#!/usr/bin/env python3
"""Execute a source-built host JDK; this is deliberately not a native-kernel test."""
import argparse
import json
from pathlib import Path
import subprocess
from openjdk_probe import digest

SOURCE = r'''
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.net.*;
import java.io.*;
import javax.swing.*;
public class 자체빌드시험 {
    public static void main(String[] আর্গুমেন্ট_তালিকা) throws Exception {
        Path নথিপত্র = Files.createTempFile("한글-", ".txt");
        Files.writeString(নথিপত্র, "안녕하세요 😀", StandardCharsets.UTF_8);
        if (!Files.readString(নথিপত্র).equals("안녕하세요 😀")) throw new AssertionError("file");
        Files.delete(নথিপত্র);
        long 수 = 0x123456789abcdef0L;
        if (Long.reverseBytes(Long.reverseBytes(수)) != 수 || Math.sqrt(81.0) != 9.0)
            throw new AssertionError("numeric");
        try (ServerSocket সার্ভার_মান = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            Throwable[] ত্রুটি = new Throwable[1];
            Thread 작업 = new Thread(() -> {
                try (Socket সংযোগ_স্থাপনা = new Socket(InetAddress.getLoopbackAddress(), সার্ভার_মান.getLocalPort())) {
                    new DataOutputStream(সংযোগ_স্থাপনা.getOutputStream()).writeUTF("한글 소켓");
                } catch (Throwable e) { ত্রুটি[0] = e; }
            });
            সার্ভার_মান.setSoTimeout(10000); 작업.start();
            try (Socket 받은연결 = সার্ভার_মান.accept()) {
                받은연결.setSoTimeout(10000);
                if (!new DataInputStream(받은연결.getInputStream()).readUTF().equals("한글 소켓"))
                    throw new AssertionError("socket");
            }
            작업.join(10000);
            if (작업.isAlive() || ত্রুটি[0] != null) throw new AssertionError("thread", ত্রুটি[0]);
        }
        SwingUtilities.invokeAndWait(() -> {
            boolean[] 눌림 = {false};
            JButton বোতাম = new JButton("한글 বোতাম");
            বোতাম.addActionListener(e -> 눌림[0] = true); বোতাম.doClick();
            if (!눌림[0] || !SwingUtilities.isEventDispatchThread()) throw new AssertionError("Swing");
            if (আর্গুমেন্ট_তালিকা.length != 0) {
                JFrame উইন্ডো = new JFrame("OpenJDK নিজ গঠন_সিস্টেম 시험");
                উইন্ডো.add(বোতাম); উইন্ডো.pack(); উইন্ডো.setVisible(true); উইন্ডো.dispose();
            }
        });
        System.out.println("OpenJDK SOURCE SMOKE PASS");
    }
}
'''


def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--jdk', type=Path, required=True)
    p.add_argument('--output', type=Path, required=True)
    p.add_argument('--window', action='store_true', help='Also create a JFrame; requires DISPLAY')
    args = p.parse_args(); jdk = args.jdk.resolve(); out = args.output.resolve()
    out.mkdir(parents=True, exist_ok=True)
    report = {'passed': False, 'executed_on': 'build host Linux', 'own_kernel_tested': False,
              'jdk': str(jdk), 'window_tested': args.window,
              'java_sha256': digest(jdk / 'bin/java'), 'libjvm_sha256': digest(jdk / 'lib/server/libjvm.so')}
    path = out / 'report.json'; path.write_text(json.dumps(report, indent=2) + '\n')
    try:
        report['java_version'] = subprocess.check_output([str(jdk / 'bin/java'), '-version'], stderr=subprocess.STDOUT, timeout=30).decode()
        report['javac_version'] = subprocess.check_output([str(jdk / 'bin/javac'), '-version'], stderr=subprocess.STDOUT, timeout=30).decode()
        source = out / '자체빌드시험.java'; source.write_text(SOURCE, encoding='utf-8')
        subprocess.check_call([str(jdk / 'bin/javac'), '-encoding', 'UTF-8', '-d', str(out), str(source)], timeout=60)
        cmd = [str(jdk / 'bin/java'), '-Xverify:all', '-Djava.awt.headless=' + ('false' if args.window else 'true'), '-cp', str(out), '자체빌드시험']
        if args.window: cmd += ['window']
        result = subprocess.check_output(cmd, stderr=subprocess.STDOUT, timeout=60).decode()
        (out / 'program.log').write_text(result)
        if 'OpenJDK SOURCE SMOKE PASS' not in result: raise RuntimeError(result)
        report.update(passed=True, checks=['source-built java and javac execute', 'long/double and standard library',
            'Unicode file IO', 'native Java Thread plus Linux loopback TCP', 'Swing EDT and ActionListener'])
        if args.window: report['checks'].append('headful JFrame create/show/dispose')
        print(result.strip())
    finally:
        path.write_text(json.dumps(report, ensure_ascii=False, indent=2) + '\n')


if __name__ == '__main__': main()
