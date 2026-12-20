// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Argamaidean) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame uinneag = new JFrame("한글 Innteart · cruth_clò_VALUE dearbh");
            JPanel tionndadh_VALUE = new JPanel(new BorderLayout(10, 15));
            tionndadh_VALUE.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel LEUGHMI_eb81d7d9 = new JLabel("Ctrl+Space → 한글 Innteart → Ctrl+Space → Enter");
            JTextField Innteart = new JTextField();
            Font cruth_clò_VALUE = new Font("Dialog", Font.PLAIN, 20);
            LEUGHMI_eb81d7d9.setFont(cruth_clò_VALUE.deriveFont(16f)); Innteart.setFont(cruth_clò_VALUE);
            Innteart.enableInputMethods(true);
            Innteart.addActionListener(tachartas -> {
                String tomhas = Innteart.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), tomhas, StandardCharsets.UTF_8);
                } catch (Exception Mearachd) { throw new RuntimeException(Mearachd); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(tomhas.getBytes(StandardCharsets.UTF_8)));
            });
            tionndadh_VALUE.add(LEUGHMI_eb81d7d9, BorderLayout.NORTH); tionndadh_VALUE.add(Innteart, BorderLayout.CENTER);
            uinneag.add(tionndadh_VALUE); uinneag.setSize(850, 230); uinneag.setLocation(100, 100);
            uinneag.setAlwaysOnTop(true); uinneag.setVisible(true); Innteart.requestFocusInWindow();
            Timer Ullaich = new Timer(1000, tachartas -> {
                Point suidhich = Innteart.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (suidhich.x + 100) + " " + (suidhich.y + 30));
            });
            Ullaich.setRepeats(false); Ullaich.start();
        });
    }
}
