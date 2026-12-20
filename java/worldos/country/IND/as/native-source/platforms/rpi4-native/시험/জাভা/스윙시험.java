// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame উইণ্ড;
    JLabel ৰিডমি_ফাইল_eb81d7d9;
    JTextField ইনপুট;
    public void run() {
        উইণ্ড = new JFrame("자체 কাৰ্ণেল_মান Swing");
        উইণ্ড.setSize(400, 280);
        উইণ্ড.setLocationRelativeTo(null);
        উইণ্ড.setLayout(null);
        উইণ্ড.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ৰিডমি_ফাইল_eb81d7d9 = new JLabel("한글로 Java 코딩");
        ৰিডমি_ফাইল_eb81d7d9.setBounds(20, 20, 340, 30);
        ইনপুট = new JTextField("নাম");
        ইনপুট.setBounds(20, 65, 340, 30);
        JButton বুটাম = new JButton("인사하기");
        বুটাম.setBounds(20, 110, 180, 32);
        বুটাম.addActionListener(this);
        উইণ্ড.add(ৰিডমি_ফাইল_eb81d7d9); উইণ্ড.add(ইনপুট); উইণ্ড.add(বুটাম);
        উইণ্ড.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent ইভেণ্ট) {
        ৰিডমি_ফাইল_eb81d7d9.setText("안녕하세요 " + ইনপুট.getText());
        System.out.println("SWING CLICK " + ইনপুট.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
