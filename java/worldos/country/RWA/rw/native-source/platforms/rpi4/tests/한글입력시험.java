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
            JFrame idirishya = new JFrame("한글 Iyinjiza · imyandikire_agaciro gusuzuma");
            JPanel verisiyo_agaciro = new JPanel(new BorderLayout(10, 15));
            verisiyo_agaciro.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel NSOMA_eb81d7d9 = new JLabel("Ctrl+Space → 한글 Iyinjiza → Ctrl+Space → Enter");
            JTextField Iyinjiza = new JTextField();
            Font imyandikire_agaciro = new Font("Dialog", Font.PLAIN, 20);
            NSOMA_eb81d7d9.setFont(imyandikire_agaciro.deriveFont(16f)); Iyinjiza.setFont(imyandikire_agaciro);
            Iyinjiza.enableInputMethods(true);
            Iyinjiza.addActionListener(icyabaye -> {
                String Igisubizo = Iyinjiza.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), Igisubizo, StandardCharsets.UTF_8);
                } catch (Exception IKOSA) { throw new RuntimeException(IKOSA); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(Igisubizo.getBytes(StandardCharsets.UTF_8)));
            });
            verisiyo_agaciro.add(NSOMA_eb81d7d9, BorderLayout.NORTH); verisiyo_agaciro.add(Iyinjiza, BorderLayout.CENTER);
            idirishya.add(verisiyo_agaciro); idirishya.setSize(850, 230); idirishya.setLocation(100, 100);
            idirishya.setAlwaysOnTop(true); idirishya.setVisible(true); Iyinjiza.requestFocusInWindow();
            Timer Gutegura = new Timer(1000, icyabaye -> {
                Point umwanya = Iyinjiza.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (umwanya.x + 100) + " " + (umwanya.y + 30));
            });
            Gutegura.setRepeats(false); Gutegura.start();
        });
    }
}
