// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class FFYNHONNELL {
    public static void main(String[] dadleuonGorchymyn) throws Exception {
        Path Ffeil = Path.of("Testun.txt");
        Files.writeString(Ffeil, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Ffeil));
        SwingUtilities.invokeLater(() -> {
            JFrame ffenestr = new JFrame("WorldOS · OpenJDK · Swing");
            JButton botwm = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            botwm.setFont(new Font("Dialog", Font.PLAIN, 24));
            botwm.addActionListener(digwyddiad -> JOptionPane.showMessageDialog(ffenestr, "Swing is running inside Linux."));
            ffenestr.add(botwm);
            ffenestr.setSize(720, 200);
            ffenestr.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ffenestr.setLocationRelativeTo(null);
            ffenestr.setVisible(true);
        });
    }
}
