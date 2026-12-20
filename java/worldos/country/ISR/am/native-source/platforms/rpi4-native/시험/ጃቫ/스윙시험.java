// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame መስኮት;
    JLabel አንበኝ_eb81d7d9;
    JTextField ማስገቢያ;
    public void run() {
        መስኮት = new JFrame("자체 ዓንኳር_እሴት Swing");
        መስኮት.setSize(400, 280);
        መስኮት.setLocationRelativeTo(null);
        መስኮት.setLayout(null);
        መስኮት.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        አንበኝ_eb81d7d9 = new JLabel("한글로 Java 코딩");
        አንበኝ_eb81d7d9.setBounds(20, 20, 340, 30);
        ማስገቢያ = new JTextField("ስም");
        ማስገቢያ.setBounds(20, 65, 340, 30);
        JButton አዝራር = new JButton("인사하기");
        አዝራር.setBounds(20, 110, 180, 32);
        አዝራር.addActionListener(this);
        መስኮት.add(አንበኝ_eb81d7d9); መስኮት.add(ማስገቢያ); መስኮት.add(አዝራር);
        መስኮት.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent ፍጻሜ) {
        አንበኝ_eb81d7d9.setText("안녕하세요 " + ማስገቢያ.getText());
        System.out.println("SWING CLICK " + ማስገቢያ.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
