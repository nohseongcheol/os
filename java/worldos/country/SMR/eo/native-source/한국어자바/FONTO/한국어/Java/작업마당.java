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

/** Uzanto 홈에서 Java 원문을 Redakti·컴파일·실행하는 작은 Swing 작업마당. */
public final class 작업마당 {
    private final JFrame Fenestro = new JFrame("jkoros — Java 작업마당");
    private final JTextArea FONTO = new JTextArea();
    private final JTextArea Eligo = new JTextArea(8, 80);
    private final JTextField 파일이름 = new JTextField("인사.java", 20);
    private final JTextField 클래스이름 = new JTextField("인사", 16);
    private final Path 작업폴더 = Path.of(System.getProperty("user.home"), "workspace");
    private final ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
    private volatile Process 과정;
    private final String Biblioteko = "/opt/jkoros/lib/한국어자바.jar";

    private void 알림(String Teksto) { SwingUtilities.invokeLater(() -> Eligo.append(Teksto + "\n")); }
    private void butono(JPanel versio, String Nomo, Runnable 행동) {
        JButton butono = new JButton(Nomo);
        butono.addActionListener(사건 -> 행동.run());
        versio.add(butono);
    }
    private boolean 저장() {
        try {
            Path Vojo = 작업폴더.resolve(파일이름.getText());
            Files.createDirectories(Vojo.getParent());
            Dosiero.Skribo(Vojo, FONTO.getText());
            알림("저장: " + Vojo);
            return true;
        } catch (Exception eraro) { 알림(eraro.toString()); return false; }
    }
    private void Malfermu() {
        try { FONTO.setText(Dosiero.Lego(작업폴더.resolve(파일이름.getText()))); }
        catch (Exception eraro) { 알림(eraro.toString()); }
    }
    private int Komando(List<String> Komando) throws Exception {
        과정 = new ProcessBuilder(Komando).directory(작업폴더.toFile()).redirectErrorStream(true).start();
        try (BufferedReader Linio = new BufferedReader(new InputStreamReader(과정.getInputStream(), StandardCharsets.UTF_8))) {
            String Teksto;
            while ((Teksto = Linio.readLine()) != null) 알림(Teksto);
        }
        int Stato = 과정.waitFor(); 과정 = null;
        알림("종료 kodo: " + Stato);
        return Stato;
    }
    private void 번역(boolean 실행, boolean 실행파일) {
        if (!저장()) return;
        String Enigo = 파일이름.getText(), 진입 = 클래스이름.getText();
        일꾼.submit(() -> {
            try {
                Files.createDirectories(작업폴더.resolve("classes"));
                if (실행파일) {
                    Komando(Arrays.asList("jclassc", "--target", "openjdk", "--entry", 진입,
                        "--classpath", Biblioteko, "-o", "실행프로그램", Enigo));
                } else if (Komando(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", Biblioteko,
                        "-d", "classes", Enigo)) == 0 && 실행) {
                    Komando(Arrays.asList("java", "-cp", "classes:" + Biblioteko, 진입));
                }
            } catch (Exception eraro) { 알림(eraro.toString()); }
        });
    }
    private void 멈춤() {
        Process 현재 = 과정;
        if (현재 != null) { 현재.descendants().forEach(ProcessHandle::destroy); 현재.destroy(); }
    }
    private 작업마당() throws IOException {
        Files.createDirectories(작업폴더);
        Font tiparo = new Font("Monospaced", Font.PLAIN, 16);
        FONTO.setFont(tiparo); Eligo.setFont(tiparo); Eligo.setEditable(false);
        FONTO.setTabSize(4);
        FONTO.setMargin(new Insets(10, 12, 10, 12));
        Eligo.setMargin(new Insets(8, 12, 8, 12));
        FONTO.setBackground(new Color(250, 251, 252));
        FONTO.setForeground(new Color(32, 43, 58));
        JPanel 명령판 = new JPanel();
        명령판.add(new JLabel("Dosiero")); 명령판.add(파일이름);
        명령판.add(new JLabel("주 클래스")); 명령판.add(클래스이름);
        butono(명령판, "Malfermu", this::Malfermu); butono(명령판, "저장", this::저장);
        butono(명령판, "컴파일", () -> 번역(false, false));
        butono(명령판, "실행", () -> 번역(true, false));
        butono(명령판, "실행 Dosiero 만들기", () -> 번역(false, true));
        butono(명령판, "멈춤", this::멈춤);
        JSplitPane 나눔 = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(FONTO), new JScrollPane(Eligo));
        나눔.setResizeWeight(0.75);
        Fenestro.add(명령판, BorderLayout.NORTH); Fenestro.add(나눔, BorderLayout.CENTER);
        Fenestro.setSize(1200, 750); Fenestro.setLocationRelativeTo(null);
        Fenestro.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Fenestro.addWindowListener(new WindowAdapter() {
            public void windowClosed(WindowEvent 사건) { 멈춤(); 일꾼.shutdownNow(); }
        });
        Malfermu(); Fenestro.setVisible(true);
    }
    public static void main(String[] Argumentoj) {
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
            } catch (Exception eraro) { eraro.printStackTrace(); }
        });
    }
}
