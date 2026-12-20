// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path фајл = Path.of("text.txt");
        Files.writeString(фајл, "Hello from WorldOS!\n");
        System.out.print(Files.readString(фајл));
        SwingUtilities.invokeLater(() -> {
            JFrame прозор = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(догађај -> JOptionPane.showMessageDialog(прозор, "Swing is running inside Linux."));
            прозор.add(button);
            прозор.setSize(720, 200);
            прозор.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            прозор.setLocationRelativeTo(null);
            прозор.setVisible(true);
        });
    }
}
