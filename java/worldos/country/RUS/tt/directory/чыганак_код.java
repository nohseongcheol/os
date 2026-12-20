// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class чыганак_код {
    public static void main(String[] arguments) throws Exception {
        Path Birem = Path.of("Mäten.txt");
        Files.writeString(Birem, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Birem));
        SwingUtilities.invokeLater(() -> {
            JFrame тәрәз = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(вакыйга -> JOptionPane.showMessageDialog(тәрәз, "Swing is running inside Linux."));
            тәрәз.add(button);
            тәрәз.setSize(720, 200);
            тәрәз.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            тәрәз.setLocationRelativeTo(null);
            тәрәз.setVisible(true);
        });
    }
}
