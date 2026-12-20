// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] 인수) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame Fenestra = new JFrame("한글 Dijitasion · Caràtare 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Dijitasion → Ctrl+Space → Enter");
            JTextField Dijitasion = new JTextField();
            Font Caràtare = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Caràtare.deriveFont(16f)); Dijitasion.setFont(Caràtare);
            Dijitasion.enableInputMethods(true);
            Dijitasion.addActionListener(사건 -> {
                String rexultà = Dijitasion.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), rexultà, StandardCharsets.UTF_8);
                } catch (Exception Erore) { throw new RuntimeException(Erore); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(rexultà.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(Dijitasion, BorderLayout.CENTER);
            Fenestra.add(판); Fenestra.setSize(850, 230); Fenestra.setLocation(100, 100);
            Fenestra.setAlwaysOnTop(true); Fenestra.setVisible(true); Dijitasion.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point posision = Dijitasion.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (posision.x + 100) + " " + (posision.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
