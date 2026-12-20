// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class QAYNAQ {
    public static void main(String[] proqramArqumentləri) throws Exception {
        Path FAYL = Path.of("Mətn.txt");
        Files.writeString(FAYL, "Hello from WorldOS!\n");
        System.out.print(Files.readString(FAYL));
        SwingUtilities.invokeLater(() -> {
            JFrame pəncərə = new JFrame("WorldOS · OpenJDK · Swing");
            JButton idarəetməDüyməsi = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            idarəetməDüyməsi.setFont(new Font("Dialog", Font.PLAIN, 24));
            idarəetməDüyməsi.addActionListener(interfeysHadisəsi -> JOptionPane.showMessageDialog(pəncərə, "Swing is running inside Linux."));
            pəncərə.add(idarəetməDüyməsi);
            pəncərə.setSize(720, 200);
            pəncərə.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            pəncərə.setLocationRelativeTo(null);
            pəncərə.setVisible(true);
        });
    }
}
