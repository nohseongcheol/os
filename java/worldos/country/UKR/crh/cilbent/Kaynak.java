// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class Kaynak {
    public static void main(String[] arguments) throws Exception {
        Path Dosya = Path.of("Metin.txt");
        Files.writeString(Dosya, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Dosya));
        SwingUtilities.invokeLater(() -> {
            JFrame Pencere = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(Pencere, "Swing is running inside Linux."));
            Pencere.add(button);
            Pencere.setSize(720, 200);
            Pencere.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            Pencere.setLocationRelativeTo(null);
            Pencere.setVisible(true);
        });
    }
}
