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

/** 사용자 홈에서 Java 원문을 Modificar·컴파일·실행하는 작은 Swing 작업마당. */
public final class 작업마당 {
    private final JFrame 창 = new JFrame("jkoros — Java 작업마당");
    private final JTextArea Fonte = new JTextArea();
    private final JTextArea Exito = new JTextArea(8, 80);
    private final JTextField 파일이름 = new JTextField("인사.java", 20);
    private final JTextField 클래스이름 = new JTextField("인사", 16);
    private final Path 작업폴더 = Path.of(System.getProperty("user.home"), "workspace");
    private final ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
    private volatile Process 과정;
    private final String 라이브러리 = "/opt/jkoros/lib/한국어자바.jar";

    private void 알림(String texto) { SwingUtilities.invokeLater(() -> Exito.append(texto + "\n")); }
    private void 단추(JPanel version, String Nomine, Runnable 행동) {
        JButton 단추 = new JButton(Nomine);
        단추.addActionListener(사건 -> 행동.run());
        version.add(단추);
    }
    private boolean Salvar() {
        try {
            Path Percurso = 작업폴더.resolve(파일이름.getText());
            Files.createDirectories(Percurso.getParent());
            File.Scribe(Percurso, Fonte.getText());
            알림("Salvar: " + Percurso);
            return true;
        } catch (Exception 오류) { 알림(오류.toString()); return false; }
    }
    private void Aperir() {
        try { Fonte.setText(File.Lege(작업폴더.resolve(파일이름.getText()))); }
        catch (Exception 오류) { 알림(오류.toString()); }
    }
    private int Commando(List<String> Commando) throws Exception {
        과정 = new ProcessBuilder(Commando).directory(작업폴더.toFile()).redirectErrorStream(true).start();
        try (BufferedReader rango = new BufferedReader(new InputStreamReader(과정.getInputStream(), StandardCharsets.UTF_8))) {
            String texto;
            while ((texto = rango.readLine()) != null) 알림(texto);
        }
        int 상태 = 과정.waitFor(); 과정 = null;
        알림("종료 코드: " + 상태);
        return 상태;
    }
    private void 번역(boolean 실행, boolean 실행파일) {
        if (!Salvar()) return;
        String 입력 = 파일이름.getText(), 진입 = 클래스이름.getText();
        일꾼.submit(() -> {
            try {
                Files.createDirectories(작업폴더.resolve("classes"));
                if (실행파일) {
                    Commando(Arrays.asList("jclassc", "--target", "openjdk", "--entry", 진입,
                        "--classpath", 라이브러리, "-o", "실행프로그램", 입력));
                } else if (Commando(Arrays.asList("javac", "-encoding", "UTF-8", "-cp", 라이브러리,
                        "-d", "classes", 입력)) == 0 && 실행) {
                    Commando(Arrays.asList("java", "-cp", "classes:" + 라이브러리, 진입));
                }
            } catch (Exception 오류) { 알림(오류.toString()); }
        });
    }
    private void 멈춤() {
        Process 현재 = 과정;
        if (현재 != null) { 현재.descendants().forEach(ProcessHandle::destroy); 현재.destroy(); }
    }
    private 작업마당() throws IOException {
        Files.createDirectories(작업폴더);
        Font Typo_de_characteres = new Font("Monospaced", Font.PLAIN, 16);
        Fonte.setFont(Typo_de_characteres); Exito.setFont(Typo_de_characteres); Exito.setEditable(false);
        Fonte.setTabSize(4);
        Fonte.setMargin(new Insets(10, 12, 10, 12));
        Exito.setMargin(new Insets(8, 12, 8, 12));
        Fonte.setBackground(new Color(250, 251, 252));
        Fonte.setForeground(new Color(32, 43, 58));
        JPanel 명령판 = new JPanel();
        명령판.add(new JLabel("File")); 명령판.add(파일이름);
        명령판.add(new JLabel("주 클래스")); 명령판.add(클래스이름);
        단추(명령판, "Aperir", this::Aperir); 단추(명령판, "Salvar", this::Salvar);
        단추(명령판, "컴파일", () -> 번역(false, false));
        단추(명령판, "실행", () -> 번역(true, false));
        단추(명령판, "실행 File 만들기", () -> 번역(false, true));
        단추(명령판, "멈춤", this::멈춤);
        JSplitPane 나눔 = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(Fonte), new JScrollPane(Exito));
        나눔.setResizeWeight(0.75);
        창.add(명령판, BorderLayout.NORTH); 창.add(나눔, BorderLayout.CENTER);
        창.setSize(1200, 750); 창.setLocationRelativeTo(null);
        창.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        창.addWindowListener(new WindowAdapter() {
            public void windowClosed(WindowEvent 사건) { 멈춤(); 일꾼.shutdownNow(); }
        });
        Aperir(); 창.setVisible(true);
    }
    public static void main(String[] Argumentos) {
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
            } catch (Exception 오류) { 오류.printStackTrace(); }
        });
    }
}
