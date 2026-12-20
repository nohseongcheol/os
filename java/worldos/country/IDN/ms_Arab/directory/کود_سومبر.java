// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class کود_سومبر {
    public static void main(String[] arguments) throws Exception {
        Path فاءيل = Path.of("text.txt");
        Files.writeString(فاءيل, "Hello from WorldOS!\n");
        System.out.print(Files.readString(فاءيل));
        SwingUtilities.invokeLater(() -> {
            JFrame تتيڠکڤ = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(تتيڠکڤ, "Swing is running inside Linux."));
            تتيڠکڤ.add(button);
            تتيڠکڤ.setSize(720, 200);
            تتيڠکڤ.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            تتيڠکڤ.setLocationRelativeTo(null);
            تتيڠکڤ.setVisible(true);
        });
    }
}
