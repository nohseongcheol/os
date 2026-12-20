// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class উৎস {
    public static void main(String[] arguments) throws Exception {
        Path নথিপত্ৰ = Path.of("টেক্সট.txt");
        Files.writeString(নথিপত্ৰ, "Hello from WorldOS!\n");
        System.out.print(Files.readString(নথিপত্ৰ));
        SwingUtilities.invokeLater(() -> {
            JFrame উইণ্ড = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(উইণ্ড, "Swing is running inside Linux."));
            উইণ্ড.add(button);
            উইণ্ড.setSize(720, 200);
            উইণ্ড.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            উইণ্ড.setLocationRelativeTo(null);
            উইণ্ড.setVisible(true);
        });
    }
}
