// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path Афаил = Path.of("Атекст.txt");
        Files.writeString(Афаил, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Афаил));
        SwingUtilities.invokeLater(() -> {
            JFrame Аԥенџьыр = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(Аԥенџьыр, "Swing is running inside Linux."));
            Аԥенџьыр.add(button);
            Аԥенџьыр.setSize(720, 200);
            Аԥенџьыр.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            Аԥенџьыр.setLocationRelativeTo(null);
            Аԥенџьыр.setVisible(true);
        });
    }
}
