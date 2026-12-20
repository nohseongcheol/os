// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class kodigongPinagmulan {
    public static void main(String[] mgaArgumento) throws Exception {
        Path talaksan = Path.of("teksto.txt");
        Files.writeString(talaksan, "Hello from WorldOS!\n");
        System.out.print(Files.readString(talaksan));
        SwingUtilities.invokeLater(() -> {
            JFrame bintana = new JFrame("WorldOS · OpenJDK · Swing");
            JButton pindutan = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            pindutan.setFont(new Font("Dialog", Font.PLAIN, 24));
            pindutan.addActionListener(pangyayari -> JOptionPane.showMessageDialog(bintana, "Swing is running inside Linux."));
            bintana.add(pindutan);
            bintana.setSize(720, 200);
            bintana.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            bintana.setLocationRelativeTo(null);
            bintana.setVisible(true);
        });
    }
}
