// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Ifukal) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame Asfaylu = new JFrame("한글 Anekcam · Tasefsit 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Anekcam → Ctrl+Space → Enter");
            JTextField Anekcam = new JTextField();
            Font Tasefsit = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Tasefsit.deriveFont(16f)); Anekcam.setFont(Tasefsit);
            Anekcam.enableInputMethods(true);
            Anekcam.addActionListener(사건 -> {
                String Agmuḍ = Anekcam.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), Agmuḍ, StandardCharsets.UTF_8);
                } catch (Exception Agul) { throw new RuntimeException(Agul); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(Agmuḍ.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(Anekcam, BorderLayout.CENTER);
            Asfaylu.add(판); Asfaylu.setSize(850, 230); Asfaylu.setLocation(100, 100);
            Asfaylu.setAlwaysOnTop(true); Asfaylu.setVisible(true); Anekcam.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point Adeg = Anekcam.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Adeg.x + 100) + " " + (Adeg.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
