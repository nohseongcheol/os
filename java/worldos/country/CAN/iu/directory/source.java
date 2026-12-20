// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path ini = Path.of("text.txt");
        Files.writeString(ini, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ini));
        SwingUtilities.invokeLater(() -> {
            JFrame igalaangujaq = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(piniku -> JOptionPane.showMessageDialog(igalaangujaq, "Swing is running inside Linux."));
            igalaangujaq.add(button);
            igalaangujaq.setSize(720, 200);
            igalaangujaq.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            igalaangujaq.setLocationRelativeTo(null);
            igalaangujaq.setVisible(true);
        });
    }
}
