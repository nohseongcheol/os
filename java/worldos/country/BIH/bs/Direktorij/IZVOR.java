// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class IZVOR {
    public static void main(String[] Argumenti) throws Exception {
        Path Fajl = Path.of("Tekst.txt");
        Files.writeString(Fajl, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Fajl));
        SwingUtilities.invokeLater(() -> {
            JFrame prozor = new JFrame("WorldOS · OpenJDK · Swing");
            JButton dugme = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            dugme.setFont(new Font("Dialog", Font.PLAIN, 24));
            dugme.addActionListener(događaj -> JOptionPane.showMessageDialog(prozor, "Swing is running inside Linux."));
            prozor.add(dugme);
            prozor.setSize(720, 200);
            prozor.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            prozor.setLocationRelativeTo(null);
            prozor.setVisible(true);
        });
    }
}
