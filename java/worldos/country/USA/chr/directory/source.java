// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class source {
    public static void main(String[] arguments) throws Exception {
        Path ᎠᏍᏆᏂᎪᏙᏗ = Path.of("text.txt");
        Files.writeString(ᎠᏍᏆᏂᎪᏙᏗ, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ᎠᏍᏆᏂᎪᏙᏗ));
        SwingUtilities.invokeLater(() -> {
            JFrame ᏦᎳᏂ = new JFrame("WorldOS · OpenJDK · Swing");
            JButton ᎠᏐᏅᏍᏙᏗ = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            ᎠᏐᏅᏍᏙᏗ.setFont(new Font("Dialog", Font.PLAIN, 24));
            ᎠᏐᏅᏍᏙᏗ.addActionListener(ᎢᏳᎵᏍᏔᏂᏓᏍᏗᎢ -> JOptionPane.showMessageDialog(ᏦᎳᏂ, "Swing is running inside Linux."));
            ᏦᎳᏂ.add(ᎠᏐᏅᏍᏙᏗ);
            ᏦᎳᏂ.setSize(720, 200);
            ᏦᎳᏂ.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ᏦᎳᏂ.setLocationRelativeTo(null);
            ᏦᎳᏂ.setVisible(true);
        });
    }
}
