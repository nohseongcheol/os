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
            JFrame 창 = new JFrame("한글 Okufakwako · Ifonti 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Okufakwako → Ctrl+Space → Enter");
            JTextField Okufakwako = new JTextField();
            Font Ifonti = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Ifonti.deriveFont(16f)); Okufakwako.setFont(Ifonti);
            Okufakwako.enableInputMethods(true);
            Okufakwako.addActionListener(사건 -> {
                String 결과 = Okufakwako.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), 결과, StandardCharsets.UTF_8);
                } catch (Exception Iphoso) { throw new RuntimeException(Iphoso); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(결과.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(Okufakwako, BorderLayout.CENTER);
            창.add(판); 창.setSize(850, 230); 창.setLocation(100, 100);
            창.setAlwaysOnTop(true); 창.setVisible(true); Okufakwako.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point Ijamo = Okufakwako.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Ijamo.x + 100) + " " + (Ijamo.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
