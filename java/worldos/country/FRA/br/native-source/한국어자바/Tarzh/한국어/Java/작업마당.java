// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;
import javax.swing.*;
import javax.swing.plaf.FontUIResource;

/** Arveriad 홈에서 Java 원문을 Kemmañ·컴파일·실행하는 작은 Swing 작업마당. */
public final class 작업마당 {
    private final JFrame Prenestr = new JFrame("jkoros — Java 작업마당");
    private final JTextArea Tarzh = new JTextArea();
    private final JTextArea Ec_hankad = new JTextArea(8, 80);
    private final JTextField 파일이름 = new JTextField("인사.java", 20);
    private final JTextField 클래스이름 = new JTextField("인사", 16);
    private final Path 작업폴더 = Path.of(System.getProperty("user.home"), "workspace");
    private final ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
    private volatile Process 과정;
    private final String Levraoueg = "/opt/jkoros/lib/한국어자바.jar";

    private void 알림(String Testenn) { SwingUtilities.invokeLater(() -> Ec_hankad.append(Testenn + "\n")); }
    private void 단추(JPanel stumm, String Anv, Runnable 행동) {
        JButton 단추 = new JButton(Anv);
        단추.addActionListener(사건 -> 행동.run());
        stumm.add(단추);
    }
    private boolean 저장() {
        try {
            Path TREUG = 작업폴더.resolve(파일이름.getText());
            Files.createDirectories(TREUG.getParent());
            Restr.Skrivañ(TREUG, Tarzh.getText());
            알림("저장: " + TREUG);
            return true;
        } catch (Exception Fazi) { 알림(Fazi.toString()); return false; }
    }
    private void Digeriñ() {
        try { Tarzh.setText(Restr.Lenn(작업폴더.resolve(파일이름.getText()))); }
        catch (Exception Fazi) { 알림(Fazi.toString()); }
    }
    private int Arc_had(List<String> Arc_had) throws Exception {
        과정 = new ProcessBuilder(Arc_had).directory(작업폴더.toFile()).redirectErrorStream(true).start();
        try (BufferedReader 줄 = new BufferedReader(new InputStreamReader(과정.getInputStream(), StandardCharsets.UTF_8))) {
            String Testenn;
            while ((Testenn = 줄.readLine()) != null) 알림(Testenn);
        }
        int Stad = 과정.waitFor(); 과정 = null;
        알림("종료 코드: " + Stad);
        return Stad;
    }
    private void 번역(boolean 실행, boolean 실행파일) {
        if (!저장()) return;
        String Enankañ = 파일이름.getText(), 진입 = 클래스이름.getText();
        일꾼.submit(() -> {
            try {
                Files.createDirectories(작업폴더.resolve("classes"));
                if (실행파일) {
                    Arc_had(Arrays.asList("jclassc", "--target", "openjdk", "--entry", 진입,
                        "--classpath", Levraoueg, "-o", "실행프로그램", Enankañ));
                } else if (Arc_had(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", Levraoueg,
                        "-d", "classes", Enankañ)) == 0 && 실행) {
                    Arc_had(Arrays.asList("java", "-cp", "classes:" + Levraoueg, 진입));
                }
            } catch (Exception Fazi) { 알림(Fazi.toString()); }
        });
    }
    private void 멈춤() {
        Process 현재 = 과정;
        if (현재 != null) { 현재.descendants().forEach(ProcessHandle::destroy); 현재.destroy(); }
    }
    private 작업마당() throws IOException {
        Files.createDirectories(작업폴더);
        Font nodrezh = new Font("Monospaced", Font.PLAIN, 16);
        Tarzh.setFont(nodrezh); Ec_hankad.setFont(nodrezh); Ec_hankad.setEditable(false);
        Tarzh.setTabSize(4);
        Tarzh.setMargin(new Insets(10, 12, 10, 12));
        Ec_hankad.setMargin(new Insets(8, 12, 8, 12));
        Tarzh.setBackground(new Color(250, 251, 252));
        Tarzh.setForeground(new Color(32, 43, 58));
        JPanel 명령판 = new JPanel();
        명령판.add(new JLabel("Restr")); 명령판.add(파일이름);
        명령판.add(new JLabel("주 클래스")); 명령판.add(클래스이름);
        단추(명령판, "Digeriñ", this::Digeriñ); 단추(명령판, "저장", this::저장);
        단추(명령판, "컴파일", () -> 번역(false, false));
        단추(명령판, "실행", () -> 번역(true, false));
        단추(명령판, "실행 Restr 만들기", () -> 번역(false, true));
        단추(명령판, "멈춤", this::멈춤);
        JSplitPane 나눔 = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(Tarzh), new JScrollPane(Ec_hankad));
        나눔.setResizeWeight(0.75);
        Prenestr.add(명령판, BorderLayout.NORTH); Prenestr.add(나눔, BorderLayout.CENTER);
        Prenestr.setSize(1200, 750); Prenestr.setLocationRelativeTo(null);
        Prenestr.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Prenestr.addWindowListener(new WindowAdapter() {
            public void windowClosed(WindowEvent 사건) { 멈춤(); 일꾼.shutdownNow(); }
        });
        Digeriñ(); Prenestr.setVisible(true);
    }
    public static void main(String[] Arventennoù) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
                FontUIResource 기본글꼴 = new FontUIResource("Dialog", Font.PLAIN, 14);
                for (Object 항목 : new ArrayList<>(UIManager.getDefaults().keySet())) {
                    if (UIManager.get(항목) instanceof Font) UIManager.put(항목, 기본글꼴);
                }
                new 작업마당();
            } catch (Exception Fazi) { Fazi.printStackTrace(); }
        });
    }
}
