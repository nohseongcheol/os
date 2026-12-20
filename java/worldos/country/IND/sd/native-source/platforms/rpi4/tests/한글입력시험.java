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
            JFrame دري = new JFrame("한글 اِن_پُٽ · فانٽ_قدر تصديق_ڪريو");
            JPanel ورزين_قدر = new JPanel(new BorderLayout(10, 15));
            ورزين_قدر.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel پڙهو_فائل_eb81d7d9 = new JLabel("Ctrl+Space → 한글 اِن_پُٽ → Ctrl+Space → Enter");
            JTextField اِن_پُٽ = new JTextField();
            Font فانٽ_قدر = new Font("Dialog", Font.PLAIN, 20);
            پڙهو_فائل_eb81d7d9.setFont(فانٽ_قدر.deriveFont(16f)); اِن_پُٽ.setFont(فانٽ_قدر);
            اِن_پُٽ.enableInputMethods(true);
            اِن_پُٽ.addActionListener(واقعو -> {
                String نتيجو = اِن_پُٽ.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), نتيجو, StandardCharsets.UTF_8);
                } catch (Exception نقص) { throw new RuntimeException(نقص); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(نتيجو.getBytes(StandardCharsets.UTF_8)));
            });
            ورزين_قدر.add(پڙهو_فائل_eb81d7d9, BorderLayout.NORTH); ورزين_قدر.add(اِن_پُٽ, BorderLayout.CENTER);
            دري.add(ورزين_قدر); دري.setSize(850, 230); دري.setLocation(100, 100);
            دري.setAlwaysOnTop(true); دري.setVisible(true); اِن_پُٽ.requestFocusInWindow();
            Timer تياري_ڪريو = new Timer(1000, واقعو -> {
                Point بيهڪ = اِن_پُٽ.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (بيهڪ.x + 100) + " " + (بيهڪ.y + 30));
            });
            تياري_ڪريو.setRepeats(false); تياري_ڪريو.start();
        });
    }
}
