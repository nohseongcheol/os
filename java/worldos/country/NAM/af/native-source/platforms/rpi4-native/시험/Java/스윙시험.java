// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame venster;
    JLabel README_eb81d7d9;
    JTextField toevoer;
    public void run() {
        venster = new JFrame("자체 kern_VALUE Swing");
        venster.setSize(400, 280);
        venster.setLocationRelativeTo(null);
        venster.setLayout(null);
        venster.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        README_eb81d7d9 = new JLabel("한글로 Java 코딩");
        README_eb81d7d9.setBounds(20, 20, 340, 30);
        toevoer = new JTextField("Naam");
        toevoer.setBounds(20, 65, 340, 30);
        JButton knoppie = new JButton("인사하기");
        knoppie.setBounds(20, 110, 180, 32);
        knoppie.addActionListener(this);
        venster.add(README_eb81d7d9); venster.add(toevoer); venster.add(knoppie);
        venster.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent gebeurtenis) {
        README_eb81d7d9.setText("안녕하세요 " + toevoer.getText());
        System.out.println("SWING CLICK " + toevoer.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
