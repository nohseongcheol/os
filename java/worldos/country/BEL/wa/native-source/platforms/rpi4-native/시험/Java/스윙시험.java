// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame Purnea;
    JLabel 안내;
    JTextField 입력;
    public void run() {
        Purnea = new JFrame("자체 커널 Swing");
        Purnea.setSize(400, 280);
        Purnea.setLocationRelativeTo(null);
        Purnea.setLayout(null);
        Purnea.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        안내 = new JLabel("한글로 Java 코딩");
        안내.setBounds(20, 20, 340, 30);
        입력 = new JTextField("No");
        입력.setBounds(20, 65, 340, 30);
        JButton 단추 = new JButton("인사하기");
        단추.setBounds(20, 110, 180, 32);
        단추.addActionListener(this);
        Purnea.add(안내); Purnea.add(입력); Purnea.add(단추);
        Purnea.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent 사건) {
        안내.setText("안녕하세요 " + 입력.getText());
        System.out.println("SWING CLICK " + 입력.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
