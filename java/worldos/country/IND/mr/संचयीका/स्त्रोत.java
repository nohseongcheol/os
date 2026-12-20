// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class स्त्रोत {
    public static void main(String[] बाबी) throws Exception {
        Path फाइल = Path.of("पाठ्य.txt");
        Files.writeString(फाइल, "Hello from WorldOS!\n");
        System.out.print(Files.readString(फाइल));
        SwingUtilities.invokeLater(() -> {
            JFrame विंडो = new JFrame("WorldOS · OpenJDK · Swing");
            JButton कळ_बटण = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            कळ_बटण.setFont(new Font("Dialog", Font.PLAIN, 24));
            कळ_बटण.addActionListener(घटना -> JOptionPane.showMessageDialog(विंडो, "Swing is running inside Linux."));
            विंडो.add(कळ_बटण);
            विंडो.setSize(720, 200);
            विंडो.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            विंडो.setLocationRelativeTo(null);
            विंडो.setVisible(true);
        });
    }
}
