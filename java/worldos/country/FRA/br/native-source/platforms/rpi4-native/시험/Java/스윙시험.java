// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame Prenestr;
    JLabel 안내;
    JTextField Enankañ;
    public void run() {
        Prenestr = new JFrame("자체 커널 Swing");
        Prenestr.setSize(400, 280);
        Prenestr.setLocationRelativeTo(null);
        Prenestr.setLayout(null);
        Prenestr.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        안내 = new JLabel("한글로 Java 코딩");
        안내.setBounds(20, 20, 340, 30);
        Enankañ = new JTextField("Anv");
        Enankañ.setBounds(20, 65, 340, 30);
        JButton 단추 = new JButton("인사하기");
        단추.setBounds(20, 110, 180, 32);
        단추.addActionListener(this);
        Prenestr.add(안내); Prenestr.add(Enankañ); Prenestr.add(단추);
        Prenestr.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent 사건) {
        안내.setText("안녕하세요 " + Enankañ.getText());
        System.out.println("SWING CLICK " + Enankañ.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
