// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Argumenti) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame okno = new JFrame("한글 Vnos · pisava_VALUE 확인");
            JPanel različica_VALUE = new JPanel(new BorderLayout(10, 15));
            različica_VALUE.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 Vnos → Ctrl+Space → Enter");
            JTextField Vnos = new JTextField();
            Font pisava_VALUE = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(pisava_VALUE.deriveFont(16f)); Vnos.setFont(pisava_VALUE);
            Vnos.enableInputMethods(true);
            Vnos.addActionListener(dogodek -> {
                String REZULTAT = Vnos.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), REZULTAT, StandardCharsets.UTF_8);
                } catch (Exception NAPAKA) { throw new RuntimeException(NAPAKA); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(REZULTAT.getBytes(StandardCharsets.UTF_8)));
            });
            različica_VALUE.add(안내, BorderLayout.NORTH); različica_VALUE.add(Vnos, BorderLayout.CENTER);
            okno.add(različica_VALUE); okno.setSize(850, 230); okno.setLocation(100, 100);
            okno.setAlwaysOnTop(true); okno.setVisible(true); Vnos.requestFocusInWindow();
            Timer Pripravi = new Timer(1000, dogodek -> {
                Point Položaj = Vnos.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Položaj.x + 100) + " " + (Položaj.y + 30));
            });
            Pripravi.setRepeats(false); Pripravi.start();
        });
    }
}
