// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame Langas;
    JLabel 안내;
    JTextField Įvesti;
    public void run() {
        Langas = new JFrame("savas branduolys_VALUE Swing");
        Langas.setSize(400, 280);
        Langas.setLocationRelativeTo(null);
        Langas.setLayout(null);
        Langas.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        안내 = new JLabel("한글로 Java 코딩");
        안내.setBounds(20, 20, 340, 30);
        Įvesti = new JTextField("Pavadinimas_2");
        Įvesti.setBounds(20, 65, 340, 30);
        JButton mygtukas = new JButton("인사하기");
        mygtukas.setBounds(20, 110, 180, 32);
        mygtukas.addActionListener(this);
        Langas.add(안내); Langas.add(Įvesti); Langas.add(mygtukas);
        Langas.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent Įvykis) {
        안내.setText("안녕하세요 " + Įvesti.getText());
        System.out.println("SWING CLICK " + Įvesti.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
