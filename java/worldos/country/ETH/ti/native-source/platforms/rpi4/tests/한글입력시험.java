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
            JFrame መስኮት = new JFrame("한글 입력 · ቅርጺ_ፊደል_ዋጋ ኣረጋግጽ");
            JPanel ሕታም_ዋጋ = new JPanel(new BorderLayout(10, 15));
            ሕታም_ዋጋ.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel ኣንብበኒ_eb81d7d9 = new JLabel("Ctrl+Space → 한글 입력 → Ctrl+Space → Enter");
            JTextField 입력 = new JTextField();
            Font ቅርጺ_ፊደል_ዋጋ = new Font("Dialog", Font.PLAIN, 20);
            ኣንብበኒ_eb81d7d9.setFont(ቅርጺ_ፊደል_ዋጋ.deriveFont(16f)); 입력.setFont(ቅርጺ_ፊደል_ዋጋ);
            입력.enableInputMethods(true);
            입력.addActionListener(ፍጻመ -> {
                String 결과 = 입력.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), 결과, StandardCharsets.UTF_8);
                } catch (Exception ጌጋ) { throw new RuntimeException(ጌጋ); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(결과.getBytes(StandardCharsets.UTF_8)));
            });
            ሕታም_ዋጋ.add(ኣንብበኒ_eb81d7d9, BorderLayout.NORTH); ሕታም_ዋጋ.add(입력, BorderLayout.CENTER);
            መስኮት.add(ሕታም_ዋጋ); መስኮት.setSize(850, 230); መስኮት.setLocation(100, 100);
            መስኮት.setAlwaysOnTop(true); መስኮት.setVisible(true); 입력.requestFocusInWindow();
            Timer ኣዳልው = new Timer(1000, ፍጻመ -> {
                Point ኣቀማምጣ = 입력.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (ኣቀማምጣ.x + 100) + " " + (ኣቀማምጣ.y + 30));
            });
            ኣዳልው.setRepeats(false); ኣዳልው.start();
        });
    }
}
