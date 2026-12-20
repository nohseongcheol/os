// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Arventennoù) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame Prenestr = new JFrame("한글 Enankañ · nodrezh 확인");
            JPanel stumm = new JPanel(new BorderLayout(10, 15));
            stumm.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Enankañ → Ctrl+Space → Enter");
            JTextField Enankañ = new JTextField();
            Font nodrezh = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(nodrezh.deriveFont(16f)); Enankañ.setFont(nodrezh);
            Enankañ.enableInputMethods(true);
            Enankañ.addActionListener(사건 -> {
                String disoc_h = Enankañ.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), disoc_h, StandardCharsets.UTF_8);
                } catch (Exception Fazi) { throw new RuntimeException(Fazi); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(disoc_h.getBytes(StandardCharsets.UTF_8)));
            });
            stumm.add(안내, BorderLayout.NORTH); stumm.add(Enankañ, BorderLayout.CENTER);
            Prenestr.add(stumm); Prenestr.setSize(850, 230); Prenestr.setLocation(100, 100);
            Prenestr.setAlwaysOnTop(true); Prenestr.setVisible(true); Enankañ.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point Lec_hiadur = Enankañ.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Lec_hiadur.x + 100) + " " + (Lec_hiadur.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
