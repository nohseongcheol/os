// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

public class 한글입력시험 {
    public static void main(String[] Аргументы) throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            JFrame акно = new JFrame("한글 Увод · шрыфт_значэнне праверыць");
            JPanel версія_значэнне = new JPanel(new BorderLayout(10, 15));
            версія_значэнне.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            JLabel файл_звестак_eb81d7d9 = new JLabel("Ctrl+Space → 한글 Увод → Ctrl+Space → Enter");
            JTextField Увод = new JTextField();
            Font шрыфт_значэнне = new Font("Dialog", Font.PLAIN, 20);
            файл_звестак_eb81d7d9.setFont(шрыфт_значэнне.deriveFont(16f)); Увод.setFont(шрыфт_значэнне);
            Увод.enableInputMethods(true);
            Увод.addActionListener(Падзея -> {
                String рэзультат = Увод.getText().trim();
                try {
                    Files.writeString(Path.of(System.getProperty("user.home"), "한글입력검증.txt"), рэзультат, StandardCharsets.UTF_8);
                } catch (Exception ПАМЫЛКА) { throw new RuntimeException(ПАМЫЛКА); }
                System.out.println("JKOROS_HANGUL_RESULT " + Base64.getEncoder().encodeToString(рэзультат.getBytes(StandardCharsets.UTF_8)));
            });
            версія_значэнне.add(файл_звестак_eb81d7d9, BorderLayout.NORTH); версія_значэнне.add(Увод, BorderLayout.CENTER);
            акно.add(версія_значэнне); акно.setSize(850, 230); акно.setLocation(100, 100);
            акно.setAlwaysOnTop(true); акно.setVisible(true); Увод.requestFocusInWindow();
            Timer Падрыхтаваць = new Timer(1000, Падзея -> {
                Point Пазіцыя = Увод.getLocationOnScreen();
                System.out.println("JKOROS_HANGUL_READY " + (Пазіцыя.x + 100) + " " + (Пазіцыя.y + 30));
            });
            Падрыхтаваць.setRepeats(false); Падрыхтаваць.start();
        });
    }
}
