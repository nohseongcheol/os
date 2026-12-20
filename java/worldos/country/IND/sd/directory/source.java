// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path فائل = Path.of("متن.txt");
        Files.writeString(فائل, "Hello from WorldOS!\n");
        System.out.print(Files.readString(فائل));
        SwingUtilities.invokeLater(() -> {
            JFrame دري = new JFrame("WorldOS · OpenJDK · Swing");
            JButton بٽن = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            بٽن.setFont(new Font("Dialog", Font.PLAIN, 24));
            بٽن.addActionListener(واقعو -> JOptionPane.showMessageDialog(دري, "Swing is running inside Linux."));
            دري.add(بٽن);
            دري.setSize(720, 200);
            دري.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            دري.setLocationRelativeTo(null);
            دري.setVisible(true);
        });
    }
}
