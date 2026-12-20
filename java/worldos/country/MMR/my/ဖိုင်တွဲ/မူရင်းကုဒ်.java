// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.awt.*;
import javax.swing.*;
import java.nio.file.*;

public class မူရင်းကုဒ် {
    public static void main(String[] အမိန့်အတွက်တန်ဖိုးများ) throws Exception {
        Path ဖိုင် = Path.of("စာသား.txt");
        Files.writeString(ဖိုင်, "Hello from WorldOS!\n");
        System.out.print(Files.readString(ဖိုင်));
        SwingUtilities.invokeLater(() -> {
            JFrame ဝင်းဒိုး = new JFrame("WorldOS · OpenJDK · Swing");
            JButton ခလုတ် = new JButton("Hello / 안녕하세요 / こんにちは / مرحباً");
            ခလုတ်.setFont(new Font("Dialog", Font.PLAIN, 24));
            ခလုတ်.addActionListener(ဖြစ်ရပ် -> JOptionPane.showMessageDialog(ဝင်းဒိုး, "Swing is running inside Linux."));
            ဝင်းဒိုး.add(ခလုတ်);
            ဝင်းဒိုး.setSize(720, 200);
            ဝင်းဒိုး.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            ဝင်းဒိုး.setLocationRelativeTo(null);
            ဝင်းဒိုး.setVisible(true);
        });
    }
}
