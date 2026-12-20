// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path Figure = Path.of("Test.txt");
        Files.writeString(Figure, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Figure));
        SwingUtilities.invokeLater(() -> {
            JFrame Barcon = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(Barcon, "Swing is running inside Linux."));
            Barcon.add(button);
            Barcon.setSize(720, 200);
            Barcon.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            Barcon.setLocationRelativeTo(null);
            Barcon.setVisible(true);
        });
    }
}
