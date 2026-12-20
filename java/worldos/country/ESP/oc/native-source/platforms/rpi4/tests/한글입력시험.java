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
            JFrame Fenèstra = new JFrame("한글 Entrada · polissa 확인");
            JPanel 판 = new JPanel(new BorderLayout(10, 15));
            판.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Entrada → Ctrl+Space → Enter");
            JTextField Entrada = new JTextField();
            Font polissa = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(polissa.deriveFont(16f)); Entrada.setFont(polissa);
            Entrada.enableInputMethods(true);
            Entrada.addActionListener(Eveniment -> {
                String resultat = Entrada.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), resultat, StandardCharsets.UTF_8);
                } catch (Exception ERROR) { throw new RuntimeException(ERROR); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(resultat.getBytes(StandardCharsets.UTF_8)));
            });
            판.add(안내, BorderLayout.NORTH); 판.add(Entrada, BorderLayout.CENTER);
            Fenèstra.add(판); Fenèstra.setSize(850, 230); Fenèstra.setLocation(100, 100);
            Fenèstra.setAlwaysOnTop(true); Fenèstra.setVisible(true); Entrada.requestFocusInWindow();
            Timer 준비 = new Timer(1000, Eveniment -> {
                Point Posicion = Entrada.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Posicion.x + 100) + " " + (Posicion.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
