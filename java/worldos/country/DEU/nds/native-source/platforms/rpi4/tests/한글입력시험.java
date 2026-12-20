// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Argumenten) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame Finster = new JFrame("한글 입력 · Schriftart 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 입력 → Ctrl+Space → Enter");
            JTextField 입력 = new JTextField();
            Font Schriftart = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Schriftart.deriveFont(16f)); 입력.setFont(Schriftart);
            입력.enableInputMethods(true);
            입력.addActionListener(사건 -> {
                String 결과 = 입력.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), 결과, StandardCharsets.UTF_8);
                } catch (Exception Fehler) { throw new RuntimeException(Fehler); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(결과.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(입력, BorderLayout.CENTER);
            Finster.add(판); Finster.setSize(850, 230); Finster.setLocation(100, 100);
            Finster.setAlwaysOnTop(true); Finster.setVisible(true); 입력.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point Positschoon = 입력.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Positschoon.x + 100) + " " + (Positschoon.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
