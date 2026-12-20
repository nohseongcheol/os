// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Јава;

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

/** Корисник 홈에서 Java 원문을 Уреди·컴파일·실행하는 작은 Swing 작업마당. */
public final class 작업마당 {
    private final JFrame Прозор = new JFrame("jkoros — Јава 작업마당");
    private final JTextArea ИЗВОР = new JTextArea();
    private final JTextArea Излаз = new JTextArea(8, 80);
    private final JTextField 파일이름 = new JTextField("인사.java", 20);
    private final JTextField 클래스이름 = new JTextField("인사", 16);
    private final Path 작업폴더 = Path.of(System.getProperty("user.home"), "workspace");
    private final ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
    private volatile Process 과정;
    private final String Библиотека = "/opt/jkoros/lib/한국어자바.jar";

    private void 알림(String Текст) { SwingUtilities.invokeLater(() -> Излаз.append(Текст + "\n")); }
    private void дугме(JPanel 판, String Назив, Runnable 행동) {
        JButton дугме = new JButton(Назив);
        дугме.addActionListener(Догађај -> 행동.run());
        판.add(дугме);
    }
    private boolean 저장() {
        try {
            Path ПУТАЊА = 작업폴더.resolve(파일이름.getText());
            Files.createDirectories(ПУТАЊА.getParent());
            Датотека.Пише(ПУТАЊА, ИЗВОР.getText());
            알림("저장: " + ПУТАЊА);
            return true;
        } catch (Exception ГРЕШКА) { 알림(ГРЕШКА.toString()); return false; }
    }
    private void Отвори() {
        try { ИЗВОР.setText(Датотека.Чита(작업폴더.resolve(파일이름.getText()))); }
        catch (Exception ГРЕШКА) { 알림(ГРЕШКА.toString()); }
    }
    private int Наредба(List<String> Наредба) throws Exception {
        과정 = new ProcessBuilder(Наредба).directory(작업폴더.toFile()).redirectErrorStream(true).start();
        try (BufferedReader Ред = new BufferedReader(new InputStreamReader(과정.getInputStream(), StandardCharsets.UTF_8))) {
            String Текст;
            while ((Текст = Ред.readLine()) != null) 알림(Текст);
        }
        int 상태 = 과정.waitFor(); 과정 = null;
        알림("종료 코드: " + 상태);
        return 상태;
    }
    private void 번역(boolean 실행, boolean 실행파일) {
        if (!저장()) return;
        String Унос = 파일이름.getText(), 진입 = 클래스이름.getText();
        일꾼.submit(() -> {
            try {
                Files.createDirectories(작업폴더.resolve("classes"));
                if (실행파일) {
                    Наредба(Arrays.asList("jclassc", "--target", "openjdk", "--entry", 진입,
                        "--classpath", Библиотека, "-o", "실행프로그램", Унос));
                } else if (Наредба(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", Библиотека,
                        "-d", "classes", Унос)) == 0 && 실행) {
                    Наредба(Arrays.asList("java", "-cp", "classes:" + Библиотека, 진입));
                }
            } catch (Exception ГРЕШКА) { 알림(ГРЕШКА.toString()); }
        });
    }
    private void 멈춤() {
        Process 현재 = 과정;
        if (현재 != null) { 현재.descendants().forEach(ProcessHandle::destroy); 현재.destroy(); }
    }
    private 작업마당() throws IOException {
        Files.createDirectories(작업폴더);
        Font Слова = new Font("Monospaced", Font.PLAIN, 16);
        ИЗВОР.setFont(Слова); Излаз.setFont(Слова); Излаз.setEditable(false);
        ИЗВОР.setTabSize(4);
        ИЗВОР.setMargin(new Insets(10, 12, 10, 12));
        Излаз.setMargin(new Insets(8, 12, 8, 12));
        ИЗВОР.setBackground(new Color(250, 251, 252));
        ИЗВОР.setForeground(new Color(32, 43, 58));
        JPanel 명령판 = new JPanel();
        명령판.add(new JLabel("Датотека")); 명령판.add(파일이름);
        명령판.add(new JLabel("주 클래스")); 명령판.add(클래스이름);
        дугме(명령판, "Отвори", this::Отвори); дугме(명령판, "저장", this::저장);
        дугме(명령판, "컴파일", () -> 번역(false, false));
        дугме(명령판, "실행", () -> 번역(true, false));
        дугме(명령판, "실행 Датотека 만들기", () -> 번역(false, true));
        дугме(명령판, "멈춤", this::멈춤);
        JSplitPane 나눔 = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(ИЗВОР), new JScrollPane(Излаз));
        나눔.setResizeWeight(0.75);
        Прозор.add(명령판, BorderLayout.NORTH); Прозор.add(나눔, BorderLayout.CENTER);
        Прозор.setSize(1200, 750); Прозор.setLocationRelativeTo(null);
        Прозор.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Прозор.addWindowListener(new WindowAdapter() {
            public void windowClosed(WindowEvent Догађај) { 멈춤(); 일꾼.shutdownNow(); }
        });
        Отвори(); Прозор.setVisible(true);
    }
    public static void main(String[] Аргументи) {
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
            } catch (Exception ГРЕШКА) { ГРЕШКА.printStackTrace(); }
        });
    }
}
