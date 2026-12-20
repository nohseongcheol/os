// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] आर्गुमेंट्स) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame विंडो = new JFrame("한글 इनपुट · फाँट 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 इनपुट → Ctrl+Space → Enter");
            JTextField इनपुट = new JTextField();
            Font फाँट = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(फाँट.deriveFont(16f)); इनपुट.setFont(फाँट);
            इनपुट.enableInputMethods(true);
            इनपुट.addActionListener(사건 -> {
                String नतीजा = इनपुट.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), नतीजा, StandardCharsets.UTF_8);
                } catch (Exception त्रुटि) { throw new RuntimeException(त्रुटि); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(नतीजा.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(इनपुट, BorderLayout.CENTER);
            विंडो.add(판); विंडो.setSize(850, 230); विंडो.setLocation(100, 100);
            विंडो.setAlwaysOnTop(true); विंडो.setVisible(true); इनपुट.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point स्थिति = इनपुट.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (स्थिति.x + 100) + " " + (स्थिति.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
