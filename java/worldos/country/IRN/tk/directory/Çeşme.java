// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class Çeşme {
    public static void main(String[] arguments) throws Exception {
        Path Faýl = Path.of("Metin.txt");
        Files.writeString(Faýl, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Faýl));
        SwingUtilities.invokeLater(() -> {
            JFrame penjire = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(penjire, "Swing is running inside Linux."));
            penjire.add(button);
            penjire.setSize(720, 200);
            penjire.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            penjire.setLocationRelativeTo(null);
            penjire.setVisible(true);
        });
    }
}
