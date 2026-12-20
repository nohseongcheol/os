// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path anaajaalaa = Path.of("text.txt");
        Files.writeString(anaajaalaa, "Hello from WorldOS!\n");
        System.out.print(Files.readString(anaajaalaa));
        SwingUtilities.invokeLater(() -> {
            JFrame analaaya = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(analaaya, "Swing is running inside Linux."));
            analaaya.add(button);
            analaaya.setSize(720, 200);
            analaaya.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            analaaya.setLocationRelativeTo(null);
            analaaya.setVisible(true);
        });
    }
}
