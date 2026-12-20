// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class श्रोोत {
    public static void main(String[] आर्गुमेंट्स) throws Exception {
        Path फाइल = Path.of("पाठ.txt");
        Files.writeString(फाइल, "Hello from WorldOS!\n");
        System.out.print(Files.readString(फाइल));
        SwingUtilities.invokeLater(() -> {
            JFrame विंडो = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(विंडो, "Swing is running inside Linux."));
            विंडो.add(button);
            विंडो.setSize(720, 200);
            विंडो.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            विंडो.setLocationRelativeTo(null);
            विंडो.setVisible(true);
        });
    }
}
