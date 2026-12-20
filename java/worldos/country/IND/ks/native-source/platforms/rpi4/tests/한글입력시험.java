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
            JFrame 창 = new JFrame("한글 ان_پٹ · فانٹ 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 ان_پٹ → Ctrl+Space → Enter");
            JTextField ان_پٹ = new JTextField();
            Font فانٹ = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(فانٹ.deriveFont(16f)); ان_پٹ.setFont(فانٹ);
            ان_پٹ.enableInputMethods(true);
            ان_پٹ.addActionListener(사건 -> {
                String نتیجئ = ان_پٹ.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), نتیجئ, StandardCharsets.UTF_8);
                } catch (Exception نُقُص) { throw new RuntimeException(نُقُص); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(نتیجئ.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(ان_پٹ, BorderLayout.CENTER);
            창.add(판); 창.setSize(850, 230); 창.setLocation(100, 100);
            창.setAlwaysOnTop(true); 창.setVisible(true); ان_پٹ.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point जाय_प्य्यटठ = ان_پٹ.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (जाय_प्य्यटठ.x + 100) + " " + (जाय_प्य्यटठ.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
