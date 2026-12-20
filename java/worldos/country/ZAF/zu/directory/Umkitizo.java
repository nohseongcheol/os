// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class Umkitizo {
    public static void main(String[] arguments) throws Exception {
        Path Ihele = Path.of("Itekisi.txt");
        Files.writeString(Ihele, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Ihele));
        SwingUtilities.invokeLater(() -> {
            JFrame ifasitela = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(ifasitela, "Swing is running inside Linux."));
            ifasitela.add(button);
            ifasitela.setSize(720, 200);
            ifasitela.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ifasitela.setLocationRelativeTo(null);
            ifasitela.setVisible(true);
        });
    }
}
