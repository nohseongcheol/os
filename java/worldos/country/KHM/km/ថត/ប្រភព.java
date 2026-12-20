// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class ប្រភព {
    public static void main(String[] អាគុយម៉ង់) throws Exception {
        Path ឯកសារ = Path.of("អត្ថបទ.txt");
        Files.writeString(ឯកសារ, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ឯកសារ));
        SwingUtilities.invokeLater(() -> {
            JFrame វីនដូ = new JFrame("WorldOS · OpenJDK · Swing");
            JButton ប៊ូតុង = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            ប៊ូតុង.setFont(new Font("Dialog", Font.PLAIN, 24));
            ប៊ូតុង.addActionListener(ព្រឹត្តិការណ៍ -> JOptionPane.showMessageDialog(វីនដូ, "Swing is running inside Linux."));
            វីនដូ.add(ប៊ូតុង);
            វីនដូ.setSize(720, 200);
            វីនដូ.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            វីនដូ.setLocationRelativeTo(null);
            វីនដូ.setVisible(true);
        });
    }
}
