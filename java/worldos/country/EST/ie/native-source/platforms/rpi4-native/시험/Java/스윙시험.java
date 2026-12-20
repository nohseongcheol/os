// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame Fenestre;
    JLabel 안내;
    JTextField 입력;
    public void run() {
        Fenestre = new JFrame("자체 커널 Swing");
        Fenestre.setSize(400, 280);
        Fenestre.setLocationRelativeTo(null);
        Fenestre.setLayout(null);
        Fenestre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        안내 = new JLabel("한글로 Java 코딩");
        안내.setBounds(20, 20, 340, 30);
        입력 = new JTextField("Nómine");
        입력.setBounds(20, 65, 340, 30);
        JButton 단추 = new JButton("인사하기");
        단추.setBounds(20, 110, 180, 32);
        단추.addActionListener(this);
        Fenestre.add(안내); Fenestre.add(입력); Fenestre.add(단추);
        Fenestre.setVisible(true);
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
