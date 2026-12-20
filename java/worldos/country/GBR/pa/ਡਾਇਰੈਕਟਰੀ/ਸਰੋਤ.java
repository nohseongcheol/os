// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class ਸਰੋਤ {
    public static void main(String[] ਆਰਗੂਮੈਂਟ) throws Exception {
        Path ਫਾਇਲ = Path.of("ਟੈਕਸਟ.txt");
        Files.writeString(ਫਾਇਲ, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ਫਾਇਲ));
        SwingUtilities.invokeLater(() -> {
            JFrame ਵਿੰਡੋ = new JFrame("WorldOS · OpenJDK · Swing");
            JButton ਬਟਨ = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            ਬਟਨ.setFont(new Font("Dialog", Font.PLAIN, 24));
            ਬਟਨ.addActionListener(ਇੰਟਰਫੇਸ_ਘਟਨਾ -> JOptionPane.showMessageDialog(ਵਿੰਡੋ, "Swing is running inside Linux."));
            ਵਿੰਡੋ.add(ਬਟਨ);
            ਵਿੰਡੋ.setSize(720, 200);
            ਵਿੰਡੋ.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ਵਿੰਡੋ.setLocationRelativeTo(null);
            ਵਿੰਡੋ.setVisible(true);
        });
    }
}
