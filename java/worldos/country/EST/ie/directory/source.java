// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path Figura = Path.of("Textu.txt");
        Files.writeString(Figura, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Figura));
        SwingUtilities.invokeLater(() -> {
            JFrame Fenestre = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(Fenestre, "Swing is running inside Linux."));
            Fenestre.add(button);
            Fenestre.setSize(720, 200);
            Fenestre.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            Fenestre.setLocationRelativeTo(null);
            Fenestre.setVisible(true);
        });
    }
}
