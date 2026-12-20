// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Argumentai) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame Langas = new JFrame("한글 Įvesti · šriftas_VALUE patvirtinti");
            JPanel versija_VALUE = new JPanel(new BorderLayout(10, 15));
            versija_VALUE.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Įvesti → Ctrl+Space → Enter");
            JTextField Įvesti = new JTextField();
            Font šriftas_VALUE = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(šriftas_VALUE.deriveFont(16f)); Įvesti.setFont(šriftas_VALUE);
            Įvesti.enableInputMethods(true);
            Įvesti.addActionListener(Įvykis -> {
                String REZULTATAS = Įvesti.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), REZULTATAS, StandardCharsets.UTF_8);
                } catch (Exception KLAIDA) { throw new RuntimeException(KLAIDA); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(REZULTATAS.getBytes(StandardCharsets.UTF_8)));
            });
            versija_VALUE.add(안내, BorderLayout.NORTH); versija_VALUE.add(Įvesti, BorderLayout.CENTER);
            Langas.add(versija_VALUE); Langas.setSize(850, 230); Langas.setLocation(100, 100);
            Langas.setAlwaysOnTop(true); Langas.setVisible(true); Įvesti.requestFocusInWindow();
            Timer Parengti = new Timer(1000, Įvykis -> {
                Point Pozicija = Įvesti.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Pozicija.x + 100) + " " + (Pozicija.y + 30));
            });
            Parengti.setRepeats(false); Parengti.start();
        });
    }
}
