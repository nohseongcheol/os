// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class ЭХ {
    public static void main(String[] arguments) throws Exception {
        Path Файл = Path.of("Бичвэр.txt");
        Files.writeString(Файл, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Файл));
        SwingUtilities.invokeLater(() -> {
            JFrame цонх = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(үйлдэл -> JOptionPane.showMessageDialog(цонх, "Swing is running inside Linux."));
            цонх.add(button);
            цонх.setSize(720, 200);
            цонх.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            цонх.setLocationRelativeTo(null);
            цонх.setVisible(true);
        });
    }
}
