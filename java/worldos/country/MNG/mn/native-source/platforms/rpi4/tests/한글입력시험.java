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
            JFrame цонх = new JFrame("한글 Оролт · үсгийн_хэв_утга шалгах");
            JPanel хувилбар_утга = new JPanel(new BorderLayout(10, 15));
            хувилбар_утга.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel заавал_унших_eb81d7d9 = new JLabel("Ctrl+Space → 한글 Оролт → Ctrl+Space → Enter");
            JTextField Оролт = new JTextField();
            Font үсгийн_хэв_утга = new Font("Dialog", Font.PLAIN, 20);
            заавал_унших_eb81d7d9.setFont(үсгийн_хэв_утга.deriveFont(16f)); Оролт.setFont(үсгийн_хэв_утга);
            Оролт.enableInputMethods(true);
            Оролт.addActionListener(үйлдэл -> {
                String дүн = Оролт.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), дүн, StandardCharsets.UTF_8);
                } catch (Exception Алдаа) { throw new RuntimeException(Алдаа); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(дүн.getBytes(StandardCharsets.UTF_8)));
            });
            хувилбар_утга.add(заавал_унших_eb81d7d9, BorderLayout.NORTH); хувилбар_утга.add(Оролт, BorderLayout.CENTER);
            цонх.add(хувилбар_утга); цонх.setSize(850, 230); цонх.setLocation(100, 100);
            цонх.setAlwaysOnTop(true); цонх.setVisible(true); Оролт.requestFocusInWindow();
            Timer Бэлтгэх = new Timer(1000, үйлдэл -> {
                Point Байрлал = Оролт.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Байрлал.x + 100) + " " + (Байрлал.y + 30));
            });
            Бэлтгэх.setRepeats(false); Бэлтгэх.start();
        });
    }
}
