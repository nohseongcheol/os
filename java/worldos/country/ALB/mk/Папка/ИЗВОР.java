// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class ИЗВОР {
    public static void main(String[] Аргументи) throws Exception {
        Path Датотека = Path.of("Текст.txt");
        Files.writeString(Датотека, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Датотека));
        SwingUtilities.invokeLater(() -> {
            JFrame прозорец = new JFrame("WorldOS · OpenJDK · Swing");
            JButton командноКопче = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            командноКопче.setFont(new Font("Dialog", Font.PLAIN, 24));
            командноКопче.addActionListener(настан -> JOptionPane.showMessageDialog(прозорец, "Swing is running inside Linux."));
            прозорец.add(командноКопче);
            прозорец.setSize(720, 200);
            прозорец.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            прозорец.setLocationRelativeTo(null);
            прозорец.setVisible(true);
        });
    }
}
