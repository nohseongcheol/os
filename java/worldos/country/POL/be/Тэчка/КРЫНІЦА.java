// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class КРЫНІЦА {
    public static void main(String[] аргументыКаманды) throws Exception {
        Path Файл = Path.of("Тэкст.txt");
        Files.writeString(Файл, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Файл));
        SwingUtilities.invokeLater(() -> {
            JFrame акно = new JFrame("WorldOS · OpenJDK · Swing");
            JButton кнопка = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            кнопка.setFont(new Font("Dialog", Font.PLAIN, 24));
            кнопка.addActionListener(Падзея -> JOptionPane.showMessageDialog(акно, "Swing is running inside Linux."));
            акно.add(кнопка);
            акно.setSize(720, 200);
            акно.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            акно.setLocationRelativeTo(null);
            акно.setVisible(true);
        });
    }
}
