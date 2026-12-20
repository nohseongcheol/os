// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class સ્રોત {
    public static void main(String[] દલીલો) throws Exception {
        Path ફાઈલ = Path.of("લખાણ.txt");
        Files.writeString(ફાઈલ, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ફાઈલ));
        SwingUtilities.invokeLater(() -> {
            JFrame વિંડો = new JFrame("WorldOS · OpenJDK · Swing");
            JButton બટન = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            બટન.setFont(new Font("Dialog", Font.PLAIN, 24));
            બટન.addActionListener(ઘટના -> JOptionPane.showMessageDialog(વિંડો, "Swing is running inside Linux."));
            વિંડો.add(બટન);
            વિંડો.setSize(720, 200);
            વિંડો.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            વિંડો.setLocationRelativeTo(null);
            વિંડો.setVisible(true);
        });
    }
}
