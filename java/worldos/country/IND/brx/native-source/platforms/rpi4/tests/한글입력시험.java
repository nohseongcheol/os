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
            JFrame 창 = new JFrame("한글 इनपुट_खालाम · फन्ट 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 इनपुट_खालाम → Ctrl+Space → Enter");
            JTextField इनपुट_खालाम = new JTextField();
            Font फन्ट = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(फन्ट.deriveFont(16f)); इनपुट_खालाम.setFont(फन्ट);
            इनपुट_खालाम.enableInputMethods(true);
            इनपुट_खालाम.addActionListener(사건 -> {
                String फिथाय = इनपुट_खालाम.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), फिथाय, StandardCharsets.UTF_8);
                } catch (Exception गोरोनथि) { throw new RuntimeException(गोरोनथि); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(फिथाय.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(इनपुट_खालाम, BorderLayout.CENTER);
            창.add(판); 창.setSize(850, 230); 창.setLocation(100, 100);
            창.setAlwaysOnTop(true); 창.setVisible(true); इनपुट_खालाम.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point थासारि = इनपुट_खालाम.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (थासारि.x + 100) + " " + (थासारि.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
