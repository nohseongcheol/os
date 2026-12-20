// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame Finster;
    JLabel 안내;
    JTextField Ynfier;
    public void run() {
        Finster = new JFrame("자체 커널 Swing");
        Finster.setSize(400, 280);
        Finster.setLocationRelativeTo(null);
        Finster.setLayout(null);
        Finster.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        안내 = new JLabel("한글로 Java 코딩");
        안내.setBounds(20, 20, 340, 30);
        Ynfier = new JTextField("Namme");
        Ynfier.setBounds(20, 65, 340, 30);
        JButton 단추 = new JButton("인사하기");
        단추.setBounds(20, 110, 180, 32);
        단추.addActionListener(this);
        Finster.add(안내); Finster.add(Ynfier); Finster.add(단추);
        Finster.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent 사건) {
        안내.setText("안녕하세요 " + Ynfier.getText());
        System.out.println("SWING CLICK " + Ynfier.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
