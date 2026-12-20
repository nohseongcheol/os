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

/** 사용자 홈에서 Java 원문을 편집·컴파일·실행하는 작은 Swing 작업마당. */
public final class 작업마당 {
    private final JFrame Purnea = new JFrame("jkoros — Java 작업마당");
    private final JTextArea Sourdant = new JTextArea();
    private final JTextArea 출력 = new JTextArea(8, 80);
    private final JTextField 파일이름 = new JTextField("인사.java", 20);
    private final JTextField 클래스이름 = new JTextField("인사", 16);
    private final Path 작업폴더 = Path.of(System.getProperty("user.home"), "workspace");
    private final ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
    private volatile Process 과정;
    private final String 라이브러리 = "/opt/jkoros/lib/한국어자바.jar";

    private void 알림(String Tecse) { SwingUtilities.invokeLater(() -> 출력.append(Tecse + "\n")); }
    private void 단추(JPanel 판, String No, Runnable 행동) {
        JButton 단추 = new JButton(No);
        단추.addActionListener(사건 -> 행동.run());
        판.add(단추);
    }
    private boolean 저장() {
        try {
            Path Tchimin = 작업폴더.resolve(파일이름.getText());
            Files.createDirectories(Tchimin.getParent());
            Fitchî.Sicrire(Tchimin, Sourdant.getText());
            알림("저장: " + Tchimin);
            return true;
        } catch (Exception AROKE) { 알림(AROKE.toString()); return false; }
    }
    private void Drovi() {
        try { Sourdant.setText(Fitchî.Lére(작업폴더.resolve(파일이름.getText()))); }
        catch (Exception AROKE) { 알림(AROKE.toString()); }
    }
    private int Comande(List<String> Comande) throws Exception {
        과정 = new ProcessBuilder(Comande).directory(작업폴더.toFile()).redirectErrorStream(true).start();
        try (BufferedReader 줄 = new BufferedReader(new InputStreamReader(과정.getInputStream(), StandardCharsets.UTF_8))) {
            String Tecse;
            while ((Tecse = 줄.readLine()) != null) 알림(Tecse);
        }
        int 상태 = 과정.waitFor(); 과정 = null;
        알림("종료 코드: " + 상태);
        return 상태;
    }
    private void 번역(boolean 실행, boolean 실행파일) {
        if (!저장()) return;
        String 입력 = 파일이름.getText(), 진입 = 클래스이름.getText();
        일꾼.submit(() -> {
            try {
                Files.createDirectories(작업폴더.resolve("classes"));
                if (실행파일) {
                    Comande(Arrays.asList("jclassc", "--target", "openjdk", "--entry", 진입,
                        "--classpath", 라이브러리, "-o", "실행프로그램", 입력));
                } else if (Comande(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", 라이브러리,
                        "-d", "classes", 입력)) == 0 && 실행) {
                    Comande(Arrays.asList("java", "-cp", "classes:" + 라이브러리, 진입));
                }
            } catch (Exception AROKE) { 알림(AROKE.toString()); }
        });
    }
    private void 멈춤() {
        Process 현재 = 과정;
        if (현재 != null) { 현재.descendants().forEach(ProcessHandle::destroy); 현재.destroy(); }
    }
    private 작업마당() throws IOException {
        Files.createDirectories(작업폴더);
        Font Fonte = new Font("Monospaced", Font.PLAIN, 16);
        Sourdant.setFont(Fonte); 출력.setFont(Fonte); 출력.setEditable(false);
        Sourdant.setTabSize(4);
        Sourdant.setMargin(new Insets(10, 12, 10, 12));
        출력.setMargin(new Insets(8, 12, 8, 12));
        Sourdant.setBackground(new Color(250, 251, 252));
        Sourdant.setForeground(new Color(32, 43, 58));
        JPanel 명령판 = new JPanel();
        명령판.add(new JLabel("Fitchî")); 명령판.add(파일이름);
        명령판.add(new JLabel("주 클래스")); 명령판.add(클래스이름);
        단추(명령판, "Drovi", this::Drovi); 단추(명령판, "저장", this::저장);
        단추(명령판, "컴파일", () -> 번역(false, false));
        단추(명령판, "실행", () -> 번역(true, false));
        단추(명령판, "실행 Fitchî 만들기", () -> 번역(false, true));
        단추(명령판, "멈춤", this::멈춤);
        JSplitPane 나눔 = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(Sourdant), new JScrollPane(출력));
        나눔.setResizeWeight(0.75);
        Purnea.add(명령판, BorderLayout.NORTH); Purnea.add(나눔, BorderLayout.CENTER);
        Purnea.setSize(1200, 750); Purnea.setLocationRelativeTo(null);
        Purnea.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Purnea.addWindowListener(new WindowAdapter() {
            public void windowClosed(WindowEvent 사건) { 멈춤(); 일꾼.shutdownNow(); }
        });
        Drovi(); Purnea.setVisible(true);
    }
    public static void main(String[] Årgumints) {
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
            } catch (Exception AROKE) { AROKE.printStackTrace(); }
        });
    }
}
