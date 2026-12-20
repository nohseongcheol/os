// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class Bron {
    public static void main(String[] opdragargumente) throws Exception {
        Path Lêer = Path.of("Teks.txt");
        Files.writeString(Lêer, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Lêer));
        SwingUtilities.invokeLater(() -> {
            JFrame venster = new JFrame("WorldOS · OpenJDK · Swing");
            JButton knoppie = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            knoppie.setFont(new Font("Dialog", Font.PLAIN, 24));
            knoppie.addActionListener(gebeurtenis -> JOptionPane.showMessageDialog(venster, "Swing is running inside Linux."));
            venster.add(knoppie);
            venster.setSize(720, 200);
            venster.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            venster.setLocationRelativeTo(null);
            venster.setVisible(true);
        });
    }
}
