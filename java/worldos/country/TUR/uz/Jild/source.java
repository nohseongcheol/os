// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path Fayl = Path.of("Matn.txt");
        Files.writeString(Fayl, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Fayl));
        SwingUtilities.invokeLater(() -> {
            JFrame oyna = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(hodisa -> JOptionPane.showMessageDialog(oyna, "Swing is running inside Linux."));
            oyna.add(button);
            oyna.setSize(720, 200);
            oyna.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            oyna.setLocationRelativeTo(null);
            oyna.setVisible(true);
        });
    }
}
