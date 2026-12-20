// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class کۆدی_سەرچاوە {
    public static void main(String[] arguments) throws Exception {
        Path فایل = Path.of("دەق.txt");
        Files.writeString(فایل, "Hello from WorldOS!\n");
        System.out.print(Files.readString(فایل));
        SwingUtilities.invokeLater(() -> {
            JFrame پەنجەرە = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(پێشهات -> JOptionPane.showMessageDialog(پەنجەرە, "Swing is running inside Linux."));
            پەنجەرە.add(button);
            پەنجەرە.setSize(720, 200);
            پەنجەرە.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            پەنجەرە.setLocationRelativeTo(null);
            پەنجەرە.setVisible(true);
        });
    }
}
