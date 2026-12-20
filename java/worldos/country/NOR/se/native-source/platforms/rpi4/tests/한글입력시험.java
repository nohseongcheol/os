// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Argumeanttat) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame 창 = new JFrame("한글 biebman · 글꼴 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 biebman → Ctrl+Space → Enter");
            JTextField biebman = new JTextField();
            Font 글꼴 = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(글꼴.deriveFont(16f)); biebman.setFont(글꼴);
            biebman.enableInputMethods(true);
            biebman.addActionListener(사건 -> {
                String boađus = biebman.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), boađus, StandardCharsets.UTF_8);
                } catch (Exception Meattáhus) { throw new RuntimeException(Meattáhus); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(boađus.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(biebman, BorderLayout.CENTER);
            창.add(판); 창.setSize(850, 230); 창.setLocation(100, 100);
            창.setAlwaysOnTop(true); 창.setVisible(true); biebman.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point 위치 = biebman.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (위치.x + 100) + " " + (위치.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
