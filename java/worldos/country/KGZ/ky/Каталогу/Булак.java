// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class Булак {
    public static void main(String[] arguments) throws Exception {
        Path Файл = Path.of("Текст.txt");
        Files.writeString(Файл, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Файл));
        SwingUtilities.invokeLater(() -> {
            JFrame терезе = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(окуя -> JOptionPane.showMessageDialog(терезе, "Swing is running inside Linux."));
            терезе.add(button);
            терезе.setSize(720, 200);
            терезе.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            терезе.setLocationRelativeTo(null);
            терезе.setVisible(true);
        });
    }
}
