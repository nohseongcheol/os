// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class UMTHOMBO {
    public static void main(String[] arguments) throws Exception {
        Path iFayili = Path.of("Umbhalo.txt");
        Files.writeString(iFayili, "Hello from WorldOS!\n");
        System.out.print(Files.readString(iFayili));
        SwingUtilities.invokeLater(() -> {
            JFrame i_window = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(umcimbi -> JOptionPane.showMessageDialog(i_window, "Swing is running inside Linux."));
            i_window.add(button);
            i_window.setSize(720, 200);
            i_window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            i_window.setLocationRelativeTo(null);
            i_window.setVisible(true);
        });
    }
}
