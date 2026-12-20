// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path faidhle = Path.of("Teacsa.txt");
        Files.writeString(faidhle, "Hello from WorldOS!\n");
        System.out.print(Files.readString(faidhle));
        SwingUtilities.invokeLater(() -> {
            JFrame uinneag = new JFrame("WorldOS · OpenJDK · Swing");
            JButton putan = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            putan.setFont(new Font("Dialog", Font.PLAIN, 24));
            putan.addActionListener(tachartas -> JOptionPane.showMessageDialog(uinneag, "Swing is running inside Linux."));
            uinneag.add(putan);
            uinneag.setSize(720, 200);
            uinneag.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            uinneag.setLocationRelativeTo(null);
            uinneag.setVisible(true);
        });
    }
}
