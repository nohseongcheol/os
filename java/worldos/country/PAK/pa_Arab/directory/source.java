// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path فائل = Path.of("text.txt");
        Files.writeString(فائل, "Hello from WorldOS!\n");
        System.out.print(Files.readString(فائل));
        SwingUtilities.invokeLater(() -> {
            JFrame کھڑکی = new JFrame("WorldOS · OpenJDK · Swing");
            JButton بٹن = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            بٹن.setFont(new Font("Dialog", Font.PLAIN, 24));
            بٹن.addActionListener(واقعہ -> JOptionPane.showMessageDialog(کھڑکی, "Swing is running inside Linux."));
            کھڑکی.add(بٹن);
            کھڑکی.setSize(720, 200);
            کھڑکی.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            کھڑکی.setLocationRelativeTo(null);
            کھڑکی.setVisible(true);
        });
    }
}
