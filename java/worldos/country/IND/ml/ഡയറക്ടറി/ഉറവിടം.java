// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class ഉറവിടം {
    public static void main(String[] നിർദേശത്തിന്റെ_ആർഗ്യുമെന്റുകൾ) throws Exception {
        Path ഫയല് = Path.of("പദാവലി.txt");
        Files.writeString(ഫയല്, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ഫയല്));
        SwingUtilities.invokeLater(() -> {
            JFrame ജാലകം = new JFrame("WorldOS · OpenJDK · Swing");
            JButton ബട്ടൺ = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            ബട്ടൺ.setFont(new Font("Dialog", Font.PLAIN, 24));
            ബട്ടൺ.addActionListener(ഇടപെടൽ_സംഭവം -> JOptionPane.showMessageDialog(ജാലകം, "Swing is running inside Linux."));
            ജാലകം.add(ബട്ടൺ);
            ജാലകം.setSize(720, 200);
            ജാലകം.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ജാലകം.setLocationRelativeTo(null);
            ജാലകം.setVisible(true);
        });
    }
}
