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
            JFrame 창 = new JFrame("한글 Naqa · Bocquu 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Naqa → Ctrl+Space → Enter");
            JTextField Naqa = new JTextField();
            Font Bocquu = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Bocquu.deriveFont(16f)); Naqa.setFont(Bocquu);
            Naqa.enableInputMethods(true);
            Naqa.addActionListener(사건 -> {
                String Bu_aa = Naqa.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), Bu_aa, StandardCharsets.UTF_8);
                } catch (Exception Dogoggora) { throw new RuntimeException(Dogoggora); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(Bu_aa.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(Naqa, BorderLayout.CENTER);
            창.add(판); 창.setSize(850, 230); 창.setLocation(100, 100);
            창.setAlwaysOnTop(true); 창.setVisible(true); Naqa.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point Qubannoo = Naqa.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Qubannoo.x + 100) + " " + (Qubannoo.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
