// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Årgumints) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame Purnea = new JFrame("한글 입력 · Fonte 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 입력 → Ctrl+Space → Enter");
            JTextField 입력 = new JTextField();
            Font Fonte = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Fonte.deriveFont(16f)); 입력.setFont(Fonte);
            입력.enableInputMethods(true);
            입력.addActionListener(사건 -> {
                String rizultat = 입력.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), rizultat, StandardCharsets.UTF_8);
                } catch (Exception AROKE) { throw new RuntimeException(AROKE); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(rizultat.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(입력, BorderLayout.CENTER);
            Purnea.add(판); Purnea.setSize(850, 230); Purnea.setLocation(100, 100);
            Purnea.setAlwaysOnTop(true); Purnea.setVisible(true); 입력.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point Eplaeçmint = 입력.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Eplaeçmint.x + 100) + " " + (Eplaeçmint.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
