// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame विंडो;
    JLabel README_eb81d7d9;
    JTextField आदान;
    public void run() {
        विंडो = new JFrame("자체 कर्नेल_मोल Swing");
        विंडो.setSize(400, 280);
        विंडो.setLocationRelativeTo(null);
        विंडो.setLayout(null);
        विंडो.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        README_eb81d7d9 = new JLabel("한글로 Java 코딩");
        README_eb81d7d9.setBounds(20, 20, 340, 30);
        आदान = new JTextField("नांव");
        आदान.setBounds(20, 65, 340, 30);
        JButton बटन = new JButton("인사하기");
        बटन.setBounds(20, 110, 180, 32);
        बटन.addActionListener(this);
        विंडो.add(README_eb81d7d9); विंडो.add(आदान); विंडो.add(बटन);
        विंडो.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent प्रसंग) {
        README_eb81d7d9.setText("안녕하세요 " + आदान.getText());
        System.out.println("SWING CLICK " + आदान.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
