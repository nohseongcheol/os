// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class Inkomoko {
    public static void main(String[] arguments) throws Exception {
        Path Idosiye = Path.of("Umwandiko.txt");
        Files.writeString(Idosiye, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Idosiye));
        SwingUtilities.invokeLater(() -> {
            JFrame idirishya = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(icyabaye -> JOptionPane.showMessageDialog(idirishya, "Swing is running inside Linux."));
            idirishya.add(button);
            idirishya.setSize(720, 200);
            idirishya.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            idirishya.setLocationRelativeTo(null);
            idirishya.setVisible(true);
        });
    }
}
