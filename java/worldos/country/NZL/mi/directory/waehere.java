// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class waehere {
    public static void main(String[] arguments) throws Exception {
        Path Kōnae = Path.of("Ngā_kupu.txt");
        Files.writeString(Kōnae, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Kōnae));
        SwingUtilities.invokeLater(() -> {
            JFrame matapihi = new JFrame("WorldOS · OpenJDK · Swing");
            JButton button = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            button.setFont(new Font("Dialog", Font.PLAIN, 24));
            button.addActionListener(event -> JOptionPane.showMessageDialog(matapihi, "Swing is running inside Linux."));
            matapihi.add(button);
            matapihi.setSize(720, 200);
            matapihi.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            matapihi.setLocationRelativeTo(null);
            matapihi.setVisible(true);
        });
    }
}
