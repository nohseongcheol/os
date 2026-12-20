// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame دري;
    JLabel پڙهو_فائل_eb81d7d9;
    JTextField اِن_پُٽ;
    public void run() {
        دري = new JFrame("자체 ڪرنل_قدر Swing");
        دري.setSize(400, 280);
        دري.setLocationRelativeTo(null);
        دري.setLayout(null);
        دري.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        پڙهو_فائل_eb81d7d9 = new JLabel("한글로 Java 코딩");
        پڙهو_فائل_eb81d7d9.setBounds(20, 20, 340, 30);
        اِن_پُٽ = new JTextField("نالو");
        اِن_پُٽ.setBounds(20, 65, 340, 30);
        JButton بٽن = new JButton("인사하기");
        بٽن.setBounds(20, 110, 180, 32);
        بٽن.addActionListener(this);
        دري.add(پڙهو_فائل_eb81d7d9); دري.add(اِن_پُٽ); دري.add(بٽن);
        دري.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent واقعو) {
        پڙهو_فائل_eb81d7d9.setText("안녕하세요 " + اِن_پُٽ.getText());
        System.out.println("SWING CLICK " + اِن_پُٽ.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
