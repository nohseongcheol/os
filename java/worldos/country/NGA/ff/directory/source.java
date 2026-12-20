// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path fiilde = Path.of("text.txt");
        Files.writeString(fiilde, "Hello from WorldOS!\n");
        System.out.print(Files.readString(fiilde));
        SwingUtilities.invokeLater(() -> {
            JFrame falanteere = new JFrame("WorldOS · OpenJDK · Swing");
            JButton feɗoode = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            feɗoode.setFont(new Font("Dialog", Font.PLAIN, 24));
            feɗoode.addActionListener(saɗteende -> JOptionPane.showMessageDialog(falanteere, "Swing is running inside Linux."));
            falanteere.add(feɗoode);
            falanteere.setSize(720, 200);
            falanteere.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            falanteere.setLocationRelativeTo(null);
            falanteere.setVisible(true);
        });
    }
}
