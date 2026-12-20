// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path Fayil = Path.of("Rubutu.txt");
        Files.writeString(Fayil, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Fayil));
        SwingUtilities.invokeLater(() -> {
            JFrame taga = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(taga, "Swing is running inside Linux."));
            taga.add(button);
            taga.setSize(720, 200);
            taga.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            taga.setLocationRelativeTo(null);
            taga.setVisible(true);
        });
    }
}
