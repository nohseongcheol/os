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
            JFrame Аԥенџьыр = new JFrame("한글 Аҭагалара · ашрифт 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Аҭагалара → Ctrl+Space → Enter");
            JTextField Аҭагалара = new JTextField();
            Font ашрифт = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(ашрифт.deriveFont(16f)); Аҭагалара.setFont(ашрифт);
            Аҭагалара.enableInputMethods(true);
            Аҭагалара.addActionListener(사건 -> {
                String Алҵшәа = Аҭагалара.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), Алҵшәа, StandardCharsets.UTF_8);
                } catch (Exception Агха) { throw new RuntimeException(Агха); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(Алҵшәа.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(Аҭагалара, BorderLayout.CENTER);
            Аԥенџьыр.add(판); Аԥенџьыр.setSize(850, 230); Аԥенџьыр.setLocation(100, 100);
            Аԥенџьыр.setAlwaysOnTop(true); Аԥенџьыр.setVisible(true); Аҭагалара.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point Аҭагылазаашьа = Аҭагалара.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Аҭагылазаашьа.x + 100) + " " + (Аҭагылазаашьа.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
