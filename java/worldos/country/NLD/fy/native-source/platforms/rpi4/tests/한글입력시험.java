// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Arguminten) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame Finster = new JFrame("한글 Ynfier · Lettertype 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Ynfier → Ctrl+Space → Enter");
            JTextField Ynfier = new JTextField();
            Font Lettertype = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Lettertype.deriveFont(16f)); Ynfier.setFont(Lettertype);
            Ynfier.enableInputMethods(true);
            Ynfier.addActionListener(사건 -> {
                String ôfrin = Ynfier.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), ôfrin, StandardCharsets.UTF_8);
                } catch (Exception Flater) { throw new RuntimeException(Flater); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(ôfrin.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(Ynfier, BorderLayout.CENTER);
            Finster.add(판); Finster.setSize(850, 230); Finster.setLocation(100, 100);
            Finster.setAlwaysOnTop(true); Finster.setVisible(true); Ynfier.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point plak = Ynfier.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (plak.x + 100) + " " + (plak.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
