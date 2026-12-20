// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class ምንጭ {
    public static void main(String[] የፕሮግራም_ግቤቶች) throws Exception {
        Path ፋይል = Path.of("ጽሁፍ.txt");
        Files.writeString(ፋይል, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ፋይል));
        SwingUtilities.invokeLater(() -> {
            JFrame መስኮት = new JFrame("WorldOS · OpenJDK · Swing");
            JButton የትእዛዝ_አዝራር = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            የትእዛዝ_አዝራር.setFont(new Font("Dialog", Font.PLAIN, 24));
            የትእዛዝ_አዝራር.addActionListener(የበይነገጽ_ክስተት -> JOptionPane.showMessageDialog(መስኮት, "Swing is running inside Linux."));
            መስኮት.add(የትእዛዝ_አዝራር);
            መስኮት.setSize(720, 200);
            መስኮት.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            መስኮት.setLocationRelativeTo(null);
            መስኮት.setVisible(true);
        });
    }
}
