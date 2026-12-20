// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class ລະຫັດຕົ້ນສະບັບ {
    public static void main(String[] ຄ່າປະກອບຄຳສັ່ງ) throws Exception {
        Path ໄຟລ໌ = Path.of("ຂໍ້ຄວາມ.txt");
        Files.writeString(ໄຟລ໌, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ໄຟລ໌));
        SwingUtilities.invokeLater(() -> {
            JFrame ປ່ອງຢ້ຽມ = new JFrame("WorldOS · OpenJDK · Swing");
            JButton ປຸ່ມ = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            ປຸ່ມ.setFont(new Font("Dialog", Font.PLAIN, 24));
            ປຸ່ມ.addActionListener(ເຫດການ -> JOptionPane.showMessageDialog(ປ່ອງຢ້ຽມ, "Swing is running inside Linux."));
            ປ່ອງຢ້ຽມ.add(ປຸ່ມ);
            ປ່ອງຢ້ຽມ.setSize(720, 200);
            ປ່ອງຢ້ຽມ.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ປ່ອງຢ້ຽມ.setLocationRelativeTo(null);
            ປ່ອງຢ້ຽມ.setVisible(true);
        });
    }
}
