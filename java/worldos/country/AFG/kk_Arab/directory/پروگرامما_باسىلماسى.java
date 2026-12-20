// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class پروگرامما_باسىلماسى {
    public static void main(String[] arguments) throws Exception {
        Path فايل_بەتى = Path.of("text.txt");
        Files.writeString(فايل_بەتى, "Hello from WorldOS!\n");
        System.out.print(Files.readString(فايل_بەتى));
        SwingUtilities.invokeLater(() -> {
            JFrame تەرەزە = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(تەرەزە, "Swing is running inside Linux."));
            تەرەزە.add(button);
            تەرەزە.setSize(720, 200);
            تەرەزە.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            تەرەزە.setLocationRelativeTo(null);
            تەرەزە.setVisible(true);
        });
    }
}
