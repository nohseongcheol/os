// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path fajl = Path.of("text.txt");
        Files.writeString(fajl, "Hello from WorldOS!\n");
        System.out.print(Files.readString(fajl));
        SwingUtilities.invokeLater(() -> {
            JFrame tieqa = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(avveniment -> JOptionPane.showMessageDialog(tieqa, "Swing is running inside Linux."));
            tieqa.add(button);
            tieqa.setSize(720, 200);
            tieqa.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            tieqa.setLocationRelativeTo(null);
            tieqa.setVisible(true);
        });
    }
}
