// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame oyna;
    JLabel ma_lumot_fayli_eb81d7d9;
    JTextField Kiritish;
    public void run() {
        oyna = new JFrame("자체 o_zak_VALUE Swing");
        oyna.setSize(400, 280);
        oyna.setLocationRelativeTo(null);
        oyna.setLayout(null);
        oyna.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ma_lumot_fayli_eb81d7d9 = new JLabel("한글로 Java 코딩");
        ma_lumot_fayli_eb81d7d9.setBounds(20, 20, 340, 30);
        Kiritish = new JTextField("Nomi");
        Kiritish.setBounds(20, 65, 340, 30);
        JButton tugma = new JButton("인사하기");
        tugma.setBounds(20, 110, 180, 32);
        tugma.addActionListener(this);
        oyna.add(ma_lumot_fayli_eb81d7d9); oyna.add(Kiritish); oyna.add(tugma);
        oyna.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent hodisa) {
        ma_lumot_fayli_eb81d7d9.setText("안녕하세요 " + Kiritish.getText());
        System.out.println("SWING CLICK " + Kiritish.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
