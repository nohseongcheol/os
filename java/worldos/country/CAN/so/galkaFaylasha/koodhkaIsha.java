// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class koodhkaIsha {
    public static void main(String[] doodahaAmarka) throws Exception {
        Path Fayl = Path.of("qoraal.txt");
        Files.writeString(Fayl, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Fayl));
        SwingUtilities.invokeLater(() -> {
            JFrame daaqad = new JFrame("WorldOS · OpenJDK · Swing");
            JButton badhan = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            badhan.setFont(new Font("Dialog", Font.PLAIN, 24));
            badhan.addActionListener(dhacdo -> JOptionPane.showMessageDialog(daaqad, "Swing is running inside Linux."));
            daaqad.add(badhan);
            daaqad.setSize(720, 200);
            daaqad.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            daaqad.setLocationRelativeTo(null);
            daaqad.setVisible(true);
        });
    }
}
