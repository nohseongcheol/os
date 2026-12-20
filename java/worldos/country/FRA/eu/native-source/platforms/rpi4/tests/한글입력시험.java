// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Argumentuak) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame Leihoa = new JFrame("한글 Sarrera · letra_tipo_balio egiaztatu");
            JPanel bertsio_balio = new JPanel(new BorderLayout(10, 15));
            bertsio_balio.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel IRAKHAU_eb81d7d9 = new JLabel("Ctrl+Space → 한글 Sarrera → Ctrl+Space → Enter");
            JTextField Sarrera = new JTextField();
            Font letra_tipo_balio = new Font("Dialog", Font.PLAIN, 20);
            IRAKHAU_eb81d7d9.setFont(letra_tipo_balio.deriveFont(16f)); Sarrera.setFont(letra_tipo_balio);
            Sarrera.enableInputMethods(true);
            Sarrera.addActionListener(Gertaera -> {
                String EMAITZA = Sarrera.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), EMAITZA, StandardCharsets.UTF_8);
                } catch (Exception errorea) { throw new RuntimeException(errorea); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(EMAITZA.getBytes(StandardCharsets.UTF_8)));
            });
            bertsio_balio.add(IRAKHAU_eb81d7d9, BorderLayout.NORTH); bertsio_balio.add(Sarrera, BorderLayout.CENTER);
            Leihoa.add(bertsio_balio); Leihoa.setSize(850, 230); Leihoa.setLocation(100, 100);
            Leihoa.setAlwaysOnTop(true); Leihoa.setVisible(true); Sarrera.requestFocusInWindow();
            Timer 준비 = new Timer(1000, Gertaera -> {
                Point Posizioa = Sarrera.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Posizioa.x + 100) + " " + (Posizioa.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
