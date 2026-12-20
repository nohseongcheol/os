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
            JFrame Ôkno = new JFrame("한글 Wkludzanie · Fōnt 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Wkludzanie → Ctrl+Space → Enter");
            JTextField Wkludzanie = new JTextField();
            Font Fōnt = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Fōnt.deriveFont(16f)); Wkludzanie.setFont(Fōnt);
            Wkludzanie.enableInputMethods(true);
            Wkludzanie.addActionListener(사건 -> {
                String Wynik = Wkludzanie.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), Wynik, StandardCharsets.UTF_8);
                } catch (Exception Feler) { throw new RuntimeException(Feler); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(Wynik.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(Wkludzanie, BorderLayout.CENTER);
            Ôkno.add(판); Ôkno.setSize(850, 230); Ôkno.setLocation(100, 100);
            Ôkno.setAlwaysOnTop(true); Ôkno.setVisible(true); Wkludzanie.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point Położynie = Wkludzanie.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Położynie.x + 100) + " " + (Położynie.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
