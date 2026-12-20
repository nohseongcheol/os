// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class Swing_test implements Runnable, ActionListener {
    JFrame Pencere;
    JLabel BeniOku;
    JTextField artış_değer;
    public void run() {
        Pencere = new JFrame("Öz çekirdek_değer Swing");
        Pencere.setSize(400, 280);
        Pencere.setLocationRelativeTo(null);
        Pencere.setLayout(null);
        Pencere.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        BeniOku = new JLabel("한글로 Java 코딩");
        BeniOku.setBounds(20, 20, 340, 30);
        artış_değer = new JTextField("İsim");
        artış_değer.setBounds(20, 65, 340, 30);
        JButton düğme = new JButton("selamla");
        düğme.setBounds(20, 110, 180, 32);
        düğme.addActionListener(this);
        Pencere.add(BeniOku); Pencere.add(artış_değer); Pencere.add(düğme);
        Pencere.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent Olay) {
        BeniOku.setText("안녕하세요 " + artış_değer.getText());
        System.out.println("SWING CLICK " + artış_değer.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Swing_test());
    }
}
