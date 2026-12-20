// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class tangalt_taɣbalut {
    public static void main(String[] arguments) throws Exception {
        Path Afaylu = Path.of("Aḍris.txt");
        Files.writeString(Afaylu, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Afaylu));
        SwingUtilities.invokeLater(() -> {
            JFrame Asfaylu = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(Asfaylu, "Swing is running inside Linux."));
            Asfaylu.add(button);
            Asfaylu.setSize(720, 200);
            Asfaylu.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            Asfaylu.setLocationRelativeTo(null);
            Asfaylu.setVisible(true);
        });
    }
}
