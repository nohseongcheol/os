// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class msimboChanzo {
    public static void main(String[] hojaZaAmri) throws Exception {
        Path faili = Path.of("matini.txt");
        Files.writeString(faili, "Hello from WorldOS!\n");
        System.out.print(Files.readString(faili));
        SwingUtilities.invokeLater(() -> {
            JFrame dirisha = new JFrame("WorldOS · OpenJDK · Swing");
            JButton kitufe = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            kitufe.setFont(new Font("Dialog", Font.PLAIN, 24));
            kitufe.addActionListener(tukio -> JOptionPane.showMessageDialog(dirisha, "Swing is running inside Linux."));
            dirisha.add(kitufe);
            dirisha.setSize(720, 200);
            dirisha.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            dirisha.setLocationRelativeTo(null);
            dirisha.setVisible(true);
        });
    }
}
