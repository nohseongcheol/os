// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class Born {
    public static void main(String[] Argumenten) throws Exception {
        Path Datei = Path.of("Text.txt");
        Files.writeString(Datei, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Datei));
        SwingUtilities.invokeLater(() -> {
            JFrame Finster = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(Finster, "Swing is running inside Linux."));
            Finster.add(button);
            Finster.setSize(720, 200);
            Finster.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            Finster.setLocationRelativeTo(null);
            Finster.setVisible(true);
        });
    }
}
