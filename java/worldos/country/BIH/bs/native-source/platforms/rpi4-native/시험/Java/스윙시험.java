// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame prozor;
    JLabel Pročitaj_me_eb81d7d9;
    JTextField Ulaz;
    public void run() {
        prozor = new JFrame("자체 jezgro_VALUE Swing");
        prozor.setSize(400, 280);
        prozor.setLocationRelativeTo(null);
        prozor.setLayout(null);
        prozor.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Pročitaj_me_eb81d7d9 = new JLabel("한글로 Java 코딩");
        Pročitaj_me_eb81d7d9.setBounds(20, 20, 340, 30);
        Ulaz = new JTextField("Naziv");
        Ulaz.setBounds(20, 65, 340, 30);
        JButton dugme = new JButton("인사하기");
        dugme.setBounds(20, 110, 180, 32);
        dugme.addActionListener(this);
        prozor.add(Pročitaj_me_eb81d7d9); prozor.add(Ulaz); prozor.add(dugme);
        prozor.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent događaj) {
        Pročitaj_me_eb81d7d9.setText("안녕하세요 " + Ulaz.getText());
        System.out.println("SWING CLICK " + Ulaz.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
