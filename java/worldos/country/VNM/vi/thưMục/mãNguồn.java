// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class mãNguồn {
    public static void main(String[] đối_số) throws Exception {
        Path tậpTin = Path.of("văn_bản.txt");
        Files.writeString(tậpTin, "Hello from WorldOS!\n");
        System.out.print(Files.readString(tậpTin));
        SwingUtilities.invokeLater(() -> {
            JFrame cửaSổChính = new JFrame("WorldOS · OpenJDK · Swing");
            JButton nút = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            nút.setFont(new Font("Dialog", Font.PLAIN, 24));
            nút.addActionListener(Sự_kiện -> JOptionPane.showMessageDialog(cửaSổChính, "Swing is running inside Linux."));
            cửaSổChính.add(nút);
            cửaSổChính.setSize(720, 200);
            cửaSổChính.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            cửaSổChính.setLocationRelativeTo(null);
            cửaSổChính.setVisible(true);
        });
    }
}
