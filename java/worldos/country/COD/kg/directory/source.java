// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path Fisyé = Path.of("text.txt");
        Files.writeString(Fisyé, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Fisyé));
        SwingUtilities.invokeLater(() -> {
            JFrame nela = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(nela, "Swing is running inside Linux."));
            nela.add(button);
            nela.setSize(720, 200);
            nela.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            nela.setLocationRelativeTo(null);
            nela.setVisible(true);
        });
    }
}
