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
            JFrame 창 = new JFrame("한글 입력 · Stavasnið 확인");
            JPanel útgáva = new JPanel(new BorderLayout(10, 15));
            útgáva.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 입력 → Ctrl+Space → Enter");
            JTextField 입력 = new JTextField();
            Font Stavasnið = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Stavasnið.deriveFont(16f)); 입력.setFont(Stavasnið);
            입력.enableInputMethods(true);
            입력.addActionListener(사건 -> {
                String úrslit = 입력.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), úrslit, StandardCharsets.UTF_8);
                } catch (Exception Brek) { throw new RuntimeException(Brek); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(úrslit.getBytes(StandardCharsets.UTF_8)));
            });
            útgáva.add(안내, BorderLayout.NORTH); útgáva.add(입력, BorderLayout.CENTER);
            창.add(útgáva); 창.setSize(850, 230); 창.setLocation(100, 100);
            창.setAlwaysOnTop(true); 창.setVisible(true); 입력.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point støða = 입력.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (støða.x + 100) + " " + (støða.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
