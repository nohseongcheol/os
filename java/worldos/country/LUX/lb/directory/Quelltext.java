// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class Quelltext {
    public static void main(String[] arguments) throws Exception {
        Path Fichier = Path.of("text.txt");
        Files.writeString(Fichier, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Fichier));
        SwingUtilities.invokeLater(() -> {
            JFrame Fënster = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(Evenement -> JOptionPane.showMessageDialog(Fënster, "Swing is running inside Linux."));
            Fënster.add(button);
            Fënster.setSize(720, 200);
            Fënster.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            Fënster.setLocationRelativeTo(null);
            Fënster.setVisible(true);
        });
    }
}
