// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class Коди_манбаъ {
    public static void main(String[] arguments) throws Exception {
        Path Файл = Path.of("Матн.txt");
        Files.writeString(Файл, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Файл));
        SwingUtilities.invokeLater(() -> {
            JFrame равзана = new JFrame("WorldOS · OpenJDK · Swing");
            JButton тугма = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            тугма.setFont(new Font("Dialog", Font.PLAIN, 24));
            тугма.addActionListener(рӯйдод -> JOptionPane.showMessageDialog(равзана, "Swing is running inside Linux."));
            равзана.add(тугма);
            равзана.setSize(720, 200);
            равзана.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            равзана.setLocationRelativeTo(null);
            равзана.setVisible(true);
        });
    }
}
