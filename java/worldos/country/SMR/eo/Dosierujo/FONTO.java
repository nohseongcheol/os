// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class FONTO {
    public static void main(String[] Argumentoj) throws Exception {
        Path Dosiero = Path.of("Teksto.txt");
        Files.writeString(Dosiero, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Dosiero));
        SwingUtilities.invokeLater(() -> {
            JFrame fenestro = new JFrame("WorldOS · OpenJDK · Swing");
            JButton butono = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            butono.setFont(new Font("Dialog", Font.PLAIN, 24));
            butono.addActionListener(evento -> JOptionPane.showMessageDialog(fenestro, "Swing is running inside Linux."));
            fenestro.add(butono);
            fenestro.setSize(720, 200);
            fenestro.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            fenestro.setLocationRelativeTo(null);
            fenestro.setVisible(true);
        });
    }
}
