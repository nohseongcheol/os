// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path Fasciculus = Path.of("text.txt");
        Files.writeString(Fasciculus, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Fasciculus));
        SwingUtilities.invokeLater(() -> {
            JFrame fenestra = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(fenestra, "Swing is running inside Linux."));
            fenestra.add(button);
            fenestra.setSize(720, 200);
            fenestra.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            fenestra.setLocationRelativeTo(null);
            fenestra.setVisible(true);
        });
    }
}
