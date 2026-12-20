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
public class yerel_BLD_test {
    public static void main(String[] bağımsız_değişkenler) throws Exception {
        Path Belgeler = Files.createTempFile("한글-", ".txt");
        Files.writeString(Belgeler, "안녕하세요 😀", StandardCharsets.UTF_8);
        if (!Files.readString(Belgeler).equals("안녕하세요 😀")) throw new AssertionError("file");
        Files.delete(Belgeler);
        long sayı = 0x123456789abcdef0L;
        if (Long.reverseBytes(Long.reverseBytes(sayı)) != sayı || Math.sqrt(81.0) != 9.0)
            throw new AssertionError("numeric");
        try (ServerSocket sunucu_değer = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            Throwable[] hata = new Throwable[1];
            Thread göreviYap = new Thread(() -> {
                try (Socket Bağlan = new Socket(InetAddress.getLoopbackAddress(), sunucu_değer.getLocalPort())) {
                    new DataOutputStream(Bağlan.getOutputStream()).writeUTF("한글 yuva_değer");
                } catch (Throwable e) { hata[0] = e; }
            });
            sunucu_değer.setSoTimeout(10000); göreviYap.start();
            try (Socket 받은연결 = sunucu_değer.accept()) {
                받은연결.setSoTimeout(10000);
                if (!new DataInputStream(받은연결.getInputStream()).readUTF().equals("한글 yuva_değer"))
                    throw new AssertionError("socket");
            }
            göreviYap.join(10000);
            if (göreviYap.isAlive() || hata[0] != null) throw new AssertionError("thread", hata[0]);
        }
        SwingUtilities.invokeAndWait(() -> {
            boolean[] basılıMı = {false};
            JButton düğme = new JButton("한글 düğme");
            düğme.addActionListener(e -> basılıMı[0] = true); düğme.doClick();
            if (!basılıMı[0] || !SwingUtilities.isEventDispatchThread()) throw new AssertionError("Swing");
            if (bağımsız_değişkenler.length != 0) {
                JFrame Pencere = new JFrame("OpenJDK Öz oluştur sınamalar");
                Pencere.add(düğme); Pencere.pack(); Pencere.setVisible(true); Pencere.dispose();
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
        source = out / 'yerel_BLD_test.java'; source.write_text(SOURCE, encoding='utf-8')
        subprocess.check_call([str(jdk / 'bin/javac'), '-encoding', 'UTF-8', '-d', str(out), str(source)], timeout=60)
        cmd = [str(jdk / 'bin/java'), '-Xverify:all', '-Djava.awt.headless=' + ('false' if args.window else 'true'), '-cp', str(out), 'yerel_BLD_test']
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
