// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class წყარო {
    public static void main(String[] ბრძანებისარგუმენტები) throws Exception {
        Path ფაილი = Path.of("ტექსტი.txt");
        Files.writeString(ფაილი, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ფაილი));
        SwingUtilities.invokeLater(() -> {
            JFrame ფანჯარა = new JFrame("WorldOS · OpenJDK · Swing");
            JButton ღილაკი = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            ღილაკი.setFont(new Font("Dialog", Font.PLAIN, 24));
            ღილაკი.addActionListener(მოვლენა -> JOptionPane.showMessageDialog(ფანჯარა, "Swing is running inside Linux."));
            ფანჯარა.add(ღილაკი);
            ფანჯარა.setSize(720, 200);
            ფანჯარა.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ფანჯარა.setLocationRelativeTo(null);
            ფანჯარა.setVisible(true);
        });
    }
}
