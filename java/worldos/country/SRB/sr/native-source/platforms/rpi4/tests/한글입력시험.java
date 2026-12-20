// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Аргументи) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame Прозор = new JFrame("한글 Унос · Слова 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Унос → Ctrl+Space → Enter");
            JTextField Унос = new JTextField();
            Font Слова = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(Слова.deriveFont(16f)); Унос.setFont(Слова);
            Унос.enableInputMethods(true);
            Унос.addActionListener(Догађај -> {
                String ИСХОД = Унос.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), ИСХОД, StandardCharsets.UTF_8);
                } catch (Exception ГРЕШКА) { throw new RuntimeException(ГРЕШКА); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(ИСХОД.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(Унос, BorderLayout.CENTER);
            Прозор.add(판); Прозор.setSize(850, 230); Прозор.setLocation(100, 100);
            Прозор.setAlwaysOnTop(true); Прозор.setVisible(true); Унос.requestFocusInWindow();
            Timer 준비 = new Timer(1000, Догађај -> {
                Point Положај = Унос.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Положај.x + 100) + " " + (Положај.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
