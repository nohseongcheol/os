// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class மூலக்_கோப்பு {
    public static void main(String[] செயலுருபுகள்) throws Exception {
        Path கோப்பின்_பெயர் = Path.of("உரை.txt");
        Files.writeString(கோப்பின்_பெயர், "Hello from WorldOS!\n");
        System.out.print(Files.readString(கோப்பின்_பெயர்));
        SwingUtilities.invokeLater(() -> {
            JFrame சாளரம் = new JFrame("WorldOS · OpenJDK · Swing");
            JButton பொத்தான் = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            பொத்தான்.setFont(new Font("Dialog", Font.PLAIN, 24));
            பொத்தான்.addActionListener(இடைமுகநிகழ்வு -> JOptionPane.showMessageDialog(சாளரம், "Swing is running inside Linux."));
            சாளரம்.add(பொத்தான்);
            சாளரம்.setSize(720, 200);
            சாளரம்.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            சாளரம்.setLocationRelativeTo(null);
            சாளரம்.setVisible(true);
        });
    }
}
