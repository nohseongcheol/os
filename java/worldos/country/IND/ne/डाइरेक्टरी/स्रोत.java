// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class स्रोत {
    public static void main(String[] तर्क) throws Exception {
        Path फाइल = Path.of("पाठ.txt");
        Files.writeString(फाइल, "Hello from WorldOS!\n");
        System.out.print(Files.readString(फाइल));
        SwingUtilities.invokeLater(() -> {
            JFrame सन्झ्याल = new JFrame("WorldOS · OpenJDK · Swing");
            JButton बटन = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            बटन.setFont(new Font("Dialog", Font.PLAIN, 24));
            बटन.addActionListener(घटना -> JOptionPane.showMessageDialog(सन्झ्याल, "Swing is running inside Linux."));
            सन्झ्याल.add(बटन);
            सन्झ्याल.setSize(720, 200);
            सन्झ्याल.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            सन्झ्याल.setLocationRelativeTo(null);
            सन्झ्याल.setVisible(true);
        });
    }
}
