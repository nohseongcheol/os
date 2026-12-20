// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class ಮೂಲ {
    public static void main(String[] ಆದೇಶದ_ಆರ್ಗ್ಯುಮೆಂಟುಗಳು) throws Exception {
        Path ಕಡತ = Path.of("ಪಠ್ಯ.txt");
        Files.writeString(ಕಡತ, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ಕಡತ));
        SwingUtilities.invokeLater(() -> {
            JFrame ವಿಂಡೋ = new JFrame("WorldOS · OpenJDK · Swing");
            JButton ಗುಂಡಿ = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            ಗುಂಡಿ.setFont(new Font("Dialog", Font.PLAIN, 24));
            ಗುಂಡಿ.addActionListener(ಘಟನೆ -> JOptionPane.showMessageDialog(ವಿಂಡೋ, "Swing is running inside Linux."));
            ವಿಂಡೋ.add(ಗುಂಡಿ);
            ವಿಂಡೋ.setSize(720, 200);
            ವಿಂಡೋ.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ವಿಂಡೋ.setLocationRelativeTo(null);
            ವಿಂಡೋ.setVisible(true);
        });
    }
}
