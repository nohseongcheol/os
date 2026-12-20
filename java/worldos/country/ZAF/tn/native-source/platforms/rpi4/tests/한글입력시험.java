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
            JFrame fensetere = new JFrame("한글 Tsenya · mofutatlhaka_Boleng netefatsa");
            JPanel kgaolo_Boleng = new JPanel(new BorderLayout(10, 15));
            kgaolo_Boleng.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel MPUISE_eb81d7d9 = new JLabel("Ctrl+Space → 한글 Tsenya → Ctrl+Space → Enter");
            JTextField Tsenya = new JTextField();
            Font mofutatlhaka_Boleng = new Font("Dialog", Font.PLAIN, 20);
            MPUISE_eb81d7d9.setFont(mofutatlhaka_Boleng.deriveFont(16f)); Tsenya.setFont(mofutatlhaka_Boleng);
            Tsenya.enableInputMethods(true);
            Tsenya.addActionListener(tiragalo -> {
                String botso = Tsenya.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), botso, StandardCharsets.UTF_8);
                } catch (Exception phoso) { throw new RuntimeException(phoso); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(botso.getBytes(StandardCharsets.UTF_8)));
            });
            kgaolo_Boleng.add(MPUISE_eb81d7d9, BorderLayout.NORTH); kgaolo_Boleng.add(Tsenya, BorderLayout.CENTER);
            fensetere.add(kgaolo_Boleng); fensetere.setSize(850, 230); fensetere.setLocation(100, 100);
            fensetere.setAlwaysOnTop(true); fensetere.setVisible(true); Tsenya.requestFocusInWindow();
            Timer Baakanya = new Timer(1000, tiragalo -> {
                Point felo = Tsenya.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (felo.x + 100) + " " + (felo.y + 30));
            });
            Baakanya.setRepeats(false); Baakanya.start();
        });
    }
}
