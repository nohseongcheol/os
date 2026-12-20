// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path faele = Path.of("text.txt");
        Files.writeString(faele, "Hello from WorldOS!\n");
        System.out.print(Files.readString(faele));
        SwingUtilities.invokeLater(() -> {
            JFrame fensetere = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(fensetere, "Swing is running inside Linux."));
            fensetere.add(button);
            fensetere.setSize(720, 200);
            fensetere.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            fensetere.setLocationRelativeTo(null);
            fensetere.setVisible(true);
        });
    }
}
