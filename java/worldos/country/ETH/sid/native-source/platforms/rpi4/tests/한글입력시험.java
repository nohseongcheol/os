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
            JFrame 창 = new JFrame("한글 Eo · Borrangicho 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Eo → Ctrl+Space → Enter");
            JTextField Eo = new JTextField();
            Font Borrangicho = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Borrangicho.deriveFont(16f)); Eo.setFont(Borrangicho);
            Eo.enableInputMethods(true);
            Eo.addActionListener(사건 -> {
                String Guma = Eo.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), Guma, StandardCharsets.UTF_8);
                } catch (Exception So_ro) { throw new RuntimeException(So_ro); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(Guma.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(Eo, BorderLayout.CENTER);
            창.add(판); 창.setSize(850, 230); 창.setLocation(100, 100);
            창.setAlwaysOnTop(true); 창.setVisible(true); Eo.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point Ofolla = Eo.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Ofolla.x + 100) + " " + (Ofolla.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
