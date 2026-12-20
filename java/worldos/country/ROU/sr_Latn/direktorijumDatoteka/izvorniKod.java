// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class izvorniKod {
    public static void main(String[] argumentiPrograma) throws Exception {
        Path Datoteka = Path.of("Tekst.txt");
        Files.writeString(Datoteka, "Hello from WorldOS!\n");
        System.out.print(Files.readString(Datoteka));
        SwingUtilities.invokeLater(() -> {
            JFrame prozor = new JFrame("WorldOS · OpenJDK · Swing");
            JButton taster = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            taster.setFont(new Font("Dialog", Font.PLAIN, 24));
            taster.addActionListener(događajSučelja -> JOptionPane.showMessageDialog(prozor, "Swing is running inside Linux."));
            prozor.add(taster);
            prozor.setSize(720, 200);
            prozor.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            prozor.setLocationRelativeTo(null);
            prozor.setVisible(true);
        });
    }
}
