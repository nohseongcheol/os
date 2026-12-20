// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class KJELDE {
    public static void main(String[] Argument) throws Exception {
        Path Fil = Path.of("Tekst.txt");
        Files.writeString(Fil, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Fil));
        SwingUtilities.invokeLater(() -> {
            JFrame vindauge = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(Hending -> JOptionPane.showMessageDialog(vindauge, "Swing is running inside Linux."));
            vindauge.add(button);
            vindauge.setSize(720, 200);
            vindauge.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            vindauge.setLocationRelativeTo(null);
            vindauge.setVisible(true);
        });
    }
}
