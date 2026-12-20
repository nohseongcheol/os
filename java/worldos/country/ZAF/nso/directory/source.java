// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path Faele = Path.of("Sengwalwa.txt");
        Files.writeString(Faele, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Faele));
        SwingUtilities.invokeLater(() -> {
            JFrame lefastere = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(lefastere, "Swing is running inside Linux."));
            lefastere.add(button);
            lefastere.setSize(720, 200);
            lefastere.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            lefastere.setLocationRelativeTo(null);
            lefastere.setVisible(true);
        });
    }
}
