// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame прозорец;
    JLabel информации_пред_употреба_eb81d7d9;
    JTextField внос;
    public void run() {
        прозорец = new JFrame("자체 јадро_VALUE Swing");
        прозорец.setSize(400, 280);
        прозорец.setLocationRelativeTo(null);
        прозорец.setLayout(null);
        прозорец.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        информации_пред_употреба_eb81d7d9 = new JLabel("한글로 Java 코딩");
        информации_пред_употреба_eb81d7d9.setBounds(20, 20, 340, 30);
        внос = new JTextField("Име");
        внос.setBounds(20, 65, 340, 30);
        JButton копче = new JButton("인사하기");
        копче.setBounds(20, 110, 180, 32);
        копче.addActionListener(this);
        прозорец.add(информации_пред_употреба_eb81d7d9); прозорец.add(внос); прозорец.add(копче);
        прозорец.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent настан) {
        информации_пред_употреба_eb81d7d9.setText("안녕하세요 " + внос.getText());
        System.out.println("SWING CLICK " + внос.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
