// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path bara_denc = Path.of("Tekst.txt");
        Files.writeString(bara_denc, "Hello from WorldOS!\n");
        System.out.print(Files.readString(bara_denc));
        SwingUtilities.invokeLater(() -> {
            JFrame palanteer = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(palanteer, "Swing is running inside Linux."));
            palanteer.add(button);
            palanteer.setSize(720, 200);
            palanteer.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            palanteer.setLocationRelativeTo(null);
            palanteer.setVisible(true);
        });
    }
}
