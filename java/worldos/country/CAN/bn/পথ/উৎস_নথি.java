// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class উৎস_নথি {
    public static void main(String[] আর্গুমেন্ট_তালিকা) throws Exception {
        Path নথির_নাম = Path.of("পাঠ.txt");
        Files.writeString(নথির_নাম, "Hello from WorldOS!\n");
        System.out.print(Files.readString(নথির_নাম));
        SwingUtilities.invokeLater(() -> {
            JFrame উইন্ডো = new JFrame("WorldOS · OpenJDK · Swing");
            JButton বোতাম = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            বোতাম.setFont(new Font("Dialog", Font.PLAIN, 24));
            বোতাম.addActionListener(ঘটনা -> JOptionPane.showMessageDialog(উইন্ডো, "Swing is running inside Linux."));
            উইন্ডো.add(বোতাম);
            উইন্ডো.setSize(720, 200);
            উইন্ডো.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            উইন্ডো.setLocationRelativeTo(null);
            উইন্ডো.setVisible(true);
        });
    }
}
