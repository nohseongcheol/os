// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class ԱՂԲՅՈՒՐ {
    public static void main(String[] հրամանի_փաստարկներ) throws Exception {
        Path Ֆայլ = Path.of("Տեքստ.txt");
        Files.writeString(Ֆայլ, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Ֆայլ));
        SwingUtilities.invokeLater(() -> {
            JFrame պատուհան = new JFrame("WorldOS · OpenJDK · Swing");
            JButton կոճակ = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            կոճակ.setFont(new Font("Dialog", Font.PLAIN, 24));
            կոճակ.addActionListener(միջերեսի_իրադարձություն -> JOptionPane.showMessageDialog(պատուհան, "Swing is running inside Linux."));
            պատուհան.add(կոճակ);
            պատուհան.setSize(720, 200);
            պատուհան.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            պատուհան.setLocationRelativeTo(null);
            պատուհան.setVisible(true);
        });
    }
}
