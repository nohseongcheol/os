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
            JFrame 창 = new JFrame("한글 inndata · 글꼴 확인");
            JPanel utgave = new JPanel(new BorderLayout(10, 15));
            utgave.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel 안내 = new JLabel("Ctrl+Space → 한글 inndata → Ctrl+Space → Enter");
            JTextField inndata = new JTextField();
            Font 글꼴 = new Font("Dialog", Font.PLAIN, 20);
            안내.setFont(글꼴.deriveFont(16f)); inndata.setFont(글꼴);
            inndata.enableInputMethods(true);
            inndata.addActionListener(사건 -> {
                String 결과 = inndata.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), 결과, StandardCharsets.UTF_8);
                } catch (Exception 오류) { throw new RuntimeException(오류); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(결과.getBytes(StandardCharsets.UTF_8)));
            });
            utgave.add(안내, BorderLayout.NORTH); utgave.add(inndata, BorderLayout.CENTER);
            창.add(utgave); 창.setSize(850, 230); 창.setLocation(100, 100);
            창.setAlwaysOnTop(true); 창.setVisible(true); inndata.requestFocusInWindow();
            Timer 준비 = new Timer(1000, 사건 -> {
                Point 위치 = inndata.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (위치.x + 100) + " " + (위치.y + 30));
            });
            준비.setRepeats(false); 준비.start();
        });
    }
}
