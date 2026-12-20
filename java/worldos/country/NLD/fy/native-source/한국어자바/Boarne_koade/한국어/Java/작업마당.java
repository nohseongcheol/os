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

/** Brûker 홈에서 Java 원문을 Bewurkje·컴파일·실행하는 작은 Swing 작업마당. */
public final class 작업마당 {
    private final JFrame Finster = new JFrame("jkoros — Java 작업마당");
    private final JTextArea Boarne_koade = new JTextArea();
    private final JTextArea Utkomst = new JTextArea(8, 80);
    private final JTextField 파일이름 = new JTextField("인사.java", 20);
    private final JTextField 클래스이름 = new JTextField("인사", 16);
    private final Path 작업폴더 = Path.of(System.getProperty("user.home"), "workspace");
    private final ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
    private volatile Process 과정;
    private final String Biblioteek = "/opt/jkoros/lib/한국어자바.jar";

    private void 알림(String Tekst) { SwingUtilities.invokeLater(() -> Utkomst.append(Tekst + "\n")); }
    private void 단추(JPanel 판, String Namme, Runnable 행동) {
        JButton 단추 = new JButton(Namme);
        단추.addActionListener(사건 -> 행동.run());
        판.add(단추);
    }
    private boolean 저장() {
        try {
            Path 경로 = 작업폴더.resolve(파일이름.getText());
            Files.createDirectories(경로.getParent());
            Bestân.Skriuwe(경로, Boarne_koade.getText());
            알림("저장: " + 경로);
            return true;
        } catch (Exception Flater) { 알림(Flater.toString()); return false; }
    }
    private void Iepenje() {
        try { Boarne_koade.setText(Bestân.Lêze(작업폴더.resolve(파일이름.getText()))); }
        catch (Exception Flater) { 알림(Flater.toString()); }
    }
    private int Kommando(List<String> Kommando) throws Exception {
        과정 = new ProcessBuilder(Kommando).directory(작업폴더.toFile()).redirectErrorStream(true).start();
        try (BufferedReader 줄 = new BufferedReader(new InputStreamReader(과정.getInputStream(), StandardCharsets.UTF_8))) {
            String Tekst;
            while ((Tekst = 줄.readLine()) != null) 알림(Tekst);
        }
        int 상태 = 과정.waitFor(); 과정 = null;
        알림("종료 코드: " + 상태);
        return 상태;
    }
    private void 번역(boolean 실행, boolean 실행파일) {
        if (!저장()) return;
        String Ynfier = 파일이름.getText(), 진입 = 클래스이름.getText();
        일꾼.submit(() -> {
            try {
                Files.createDirectories(작업폴더.resolve("classes"));
                if (실행파일) {
                    Kommando(Arrays.asList("jclassc", "--target", "openjdk", "--entry", 진입,
                        "--classpath", Biblioteek, "-o", "실행프로그램", Ynfier));
                } else if (Kommando(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", Biblioteek,
                        "-d", "classes", Ynfier)) == 0 && 실행) {
                    Kommando(Arrays.asList("java", "-cp", "classes:" + Biblioteek, 진입));
                }
            } catch (Exception Flater) { 알림(Flater.toString()); }
        });
    }
    private void 멈춤() {
        Process 현재 = 과정;
        if (현재 != null) { 현재.descendants().forEach(ProcessHandle::destroy); 현재.destroy(); }
    }
    private 작업마당() throws IOException {
        Files.createDirectories(작업폴더);
        Font Lettertype = new Font("Monospaced", Font.PLAIN, 16);
        Boarne_koade.setFont(Lettertype); Utkomst.setFont(Lettertype); Utkomst.setEditable(false);
        Boarne_koade.setTabSize(4);
        Boarne_koade.setMargin(new Insets(10, 12, 10, 12));
        Utkomst.setMargin(new Insets(8, 12, 8, 12));
        Boarne_koade.setBackground(new Color(250, 251, 252));
        Boarne_koade.setForeground(new Color(32, 43, 58));
        JPanel 명령판 = new JPanel();
        명령판.add(new JLabel("Bestân")); 명령판.add(파일이름);
        명령판.add(new JLabel("주 클래스")); 명령판.add(클래스이름);
        단추(명령판, "Iepenje", this::Iepenje); 단추(명령판, "저장", this::저장);
        단추(명령판, "컴파일", () -> 번역(false, false));
        단추(명령판, "실행", () -> 번역(true, false));
        단추(명령판, "실행 Bestân 만들기", () -> 번역(false, true));
        단추(명령판, "멈춤", this::멈춤);
        JSplitPane 나눔 = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(Boarne_koade), new JScrollPane(Utkomst));
        나눔.setResizeWeight(0.75);
        Finster.add(명령판, BorderLayout.NORTH); Finster.add(나눔, BorderLayout.CENTER);
        Finster.setSize(1200, 750); Finster.setLocationRelativeTo(null);
        Finster.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Finster.addWindowListener(new WindowAdapter() {
            public void windowClosed(WindowEvent 사건) { 멈춤(); 일꾼.shutdownNow(); }
        });
        Iepenje(); Finster.setVisible(true);
    }
    public static void main(String[] Arguminten) {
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
            } catch (Exception Flater) { Flater.printStackTrace(); }
        });
    }
}
