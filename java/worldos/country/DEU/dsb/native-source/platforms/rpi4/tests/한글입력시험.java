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
            JFrame Wokno = new JFrame("한글 Zapódaśe · Pismo 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Zapódaśe → Ctrl+Space → Enter");
            JTextField Zapódaśe = new JTextField();
            Font Pismo = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Pismo.deriveFont(16f)); Zapódaśe.setFont(Pismo);
            Zapódaśe.enableInputMethods(true);
            Zapódaśe.addActionListener(사건 -> {
                String wuslědk = Zapódaśe.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), wuslědk, StandardCharsets.UTF_8);
                } catch (Exception Zmólka) { throw new RuntimeException(Zmólka); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(wuslědk.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(Zapódaśe, BorderLayout.CENTER);
            Wokno.add(판); Wokno.setSize(850, 230); Wokno.setLocation(100, 100);
            Wokno.setAlwaysOnTop(true); Wokno.setVisible(true); Zapódaśe.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point Pozicija = Zapódaśe.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Pozicija.x + 100) + " " + (Pozicija.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
