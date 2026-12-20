// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Argumente) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame Fereastră = new JFrame("한글 intrare · font_VALUE verifica");
            JPanel versiune_VALUE = new JPanel(new BorderLayout(10, 15));
            versiune_VALUE.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 intrare → Ctrl+Space → Enter");
            JTextField intrare = new JTextField();
            Font font_VALUE = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(font_VALUE.deriveFont(16f)); intrare.setFont(font_VALUE);
            intrare.enableInputMethods(true);
            intrare.addActionListener(Eveniment -> {
                String KR = intrare.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), KR, StandardCharsets.UTF_8);
                } catch (Exception eroare) { throw new RuntimeException(eroare); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(KR.getBytes(StandardCharsets.UTF_8)));
            });
            versiune_VALUE.add(안내, BorderLayout.NORTH); versiune_VALUE.add(intrare, BorderLayout.CENTER);
            Fereastră.add(versiune_VALUE); Fereastră.setSize(850, 230); Fereastră.setLocation(100, 100);
            Fereastră.setAlwaysOnTop(true); Fereastră.setVisible(true); intrare.requestFocusInWindow();
            Timer Pregătiți = new Timer(1000, Eveniment -> {
                Point Poziție = intrare.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Poziție.x + 100) + " " + (Poziție.y + 30));
            });
            Pregătiți.setRepeats(false); Pregătiți.start();
        });
    }
}
