// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path Faịlụ = Path.of("Mkpurụ_edemede.txt");
        Files.writeString(Faịlụ, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Faịlụ));
        SwingUtilities.invokeLater(() -> {
            JFrame windò = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(mmèrème -> JOptionPane.showMessageDialog(windò, "Swing is running inside Linux."));
            windò.add(button);
            windò.setSize(720, 200);
            windò.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            windò.setLocationRelativeTo(null);
            windò.setVisible(true);
        });
    }
}
