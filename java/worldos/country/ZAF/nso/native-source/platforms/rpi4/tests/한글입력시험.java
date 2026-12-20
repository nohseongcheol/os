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
            JFrame lefastere = new JFrame("한글 Tlaleletšo · fonte_boleng kgonthiša");
            JPanel bešene_boleng = new JPanel(new BorderLayout(10, 15));
            bešene_boleng.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel faele_ya_MPALE_eb81d7d9 = new JLabel("Ctrl+Space → 한글 Tlaleletšo → Ctrl+Space → Enter");
            JTextField Tlaleletšo = new JTextField();
            Font fonte_boleng = new Font("Dialog", Font.PLAIN, 20);
            faele_ya_MPALE_eb81d7d9.setFont(fonte_boleng.deriveFont(16f)); Tlaleletšo.setFont(fonte_boleng);
            Tlaleletšo.enableInputMethods(true);
            Tlaleletšo.addActionListener(tiragalo -> {
                String 결과 = Tlaleletšo.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), 결과, StandardCharsets.UTF_8);
                } catch (Exception Phošo) { throw new RuntimeException(Phošo); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(결과.getBytes(StandardCharsets.UTF_8)));
            });
            bešene_boleng.add(faele_ya_MPALE_eb81d7d9, BorderLayout.NORTH); bešene_boleng.add(Tlaleletšo, BorderLayout.CENTER);
            lefastere.add(bešene_boleng); lefastere.setSize(850, 230); lefastere.setLocation(100, 100);
            lefastere.setAlwaysOnTop(true); lefastere.setVisible(true); Tlaleletšo.requestFocusInWindow();
            Timer Lokišetša = new Timer(1000, tiragalo -> {
                Point Boemo = Tlaleletšo.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Boemo.x + 100) + " " + (Boemo.y + 30));
            });
            Lokišetša.setRepeats(false); Lokišetša.start();
        });
    }
}
