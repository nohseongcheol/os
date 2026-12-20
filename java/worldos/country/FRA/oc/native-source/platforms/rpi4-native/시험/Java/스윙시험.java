// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame Fenèstra;
    JLabel 안내;
    JTextField Entrada;
    public void run() {
        Fenèstra = new JFrame("자체 커널 Swing");
        Fenèstra.setSize(400, 280);
        Fenèstra.setLocationRelativeTo(null);
        Fenèstra.setLayout(null);
        Fenèstra.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        안내 = new JLabel("한글로 Java 코딩");
        안내.setBounds(20, 20, 340, 30);
        Entrada = new JTextField("Nom");
        Entrada.setBounds(20, 65, 340, 30);
        JButton Boton = new JButton("인사하기");
        Boton.setBounds(20, 110, 180, 32);
        Boton.addActionListener(this);
        Fenèstra.add(안내); Fenèstra.add(Entrada); Fenèstra.add(Boton);
        Fenèstra.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent Eveniment) {
        안내.setText("안녕하세요 " + Entrada.getText());
        System.out.println("SWING CLICK " + Entrada.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
