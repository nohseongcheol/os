// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class سرچينه {
    public static void main(String[] د_پروګرام_ارګومېنټونه) throws Exception {
        Path دوتنه = Path.of("ليکنه.txt");
        Files.writeString(دوتنه, "Hello from WorldOS!\n");
        System.out.print(Files.readString(دوتنه));
        SwingUtilities.invokeLater(() -> {
            JFrame کړکۍ = new JFrame("WorldOS · OpenJDK · Swing");
            JButton د_امر_تڼۍ = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            د_امر_تڼۍ.setFont(new Font("Dialog", Font.PLAIN, 24));
            د_امر_تڼۍ.addActionListener(پېښه -> JOptionPane.showMessageDialog(کړکۍ, "Swing is running inside Linux."));
            کړکۍ.add(د_امر_تڼۍ);
            کړکۍ.setSize(720, 200);
            کړکۍ.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            کړکۍ.setLocationRelativeTo(null);
            کړکۍ.setVisible(true);
        });
    }
}
