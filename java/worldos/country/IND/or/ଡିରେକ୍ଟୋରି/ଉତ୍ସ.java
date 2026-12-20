// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class ଉତ୍ସ {
    public static void main(String[] arguments) throws Exception {
        Path ଫାଇଲ = Path.of("ପାଠ୍ଯ.txt");
        Files.writeString(ଫାଇଲ, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ଫାଇଲ));
        SwingUtilities.invokeLater(() -> {
            JFrame ଓ୍ୱିଣ୍ଡୋ = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(ଓ୍ୱିଣ୍ଡୋ, "Swing is running inside Linux."));
            ଓ୍ୱିଣ୍ଡୋ.add(button);
            ଓ୍ୱିଣ୍ଡୋ.setSize(720, 200);
            ଓ୍ୱିଣ୍ଡୋ.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ଓ୍ୱିଣ୍ଡୋ.setLocationRelativeTo(null);
            ଓ୍ୱିଣ୍ଡୋ.setVisible(true);
        });
    }
}
