// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class FOINSE {
    public static void main(String[] Argóintí) throws Exception {
        Path Comhad = Path.of("Téacs.txt");
        Files.writeString(Comhad, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Comhad));
        SwingUtilities.invokeLater(() -> {
            JFrame fuinneog = new JFrame("WorldOS · OpenJDK · Swing");
            JButton cnaipe = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            cnaipe.setFont(new Font("Dialog", Font.PLAIN, 24));
            cnaipe.addActionListener(teagmhas -> JOptionPane.showMessageDialog(fuinneog, "Swing is running inside Linux."));
            fuinneog.add(cnaipe);
            fuinneog.setSize(720, 200);
            fuinneog.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            fuinneog.setLocationRelativeTo(null);
            fuinneog.setVisible(true);
        });
    }
}
