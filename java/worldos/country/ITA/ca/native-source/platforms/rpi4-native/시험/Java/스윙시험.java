// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class 스윙시험 implements Runnable, ActionListener {
    JFrame Finestra;
    JLabel LLEGIU_ME_eb81d7d9;
    JTextField Entrada;
    public void run() {
        Finestra = new JFrame("propi nucli_VALOR Swing");
        Finestra.setSize(400, 280);
        Finestra.setLocationRelativeTo(null);
        Finestra.setLayout(null);
        Finestra.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        LLEGIU_ME_eb81d7d9 = new JLabel("한글로 Java 코딩");
        LLEGIU_ME_eb81d7d9.setBounds(20, 20, 340, 30);
        Entrada = new JTextField("Nom");
        Entrada.setBounds(20, 65, 340, 30);
        JButton Botó = new JButton("인사하기");
        Botó.setBounds(20, 110, 180, 32);
        Botó.addActionListener(this);
        Finestra.add(LLEGIU_ME_eb81d7d9); Finestra.add(Entrada); Finestra.add(Botó);
        Finestra.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent Esdeveniment) {
        LLEGIU_ME_eb81d7d9.setText("안녕하세요 " + Entrada.getText());
        System.out.println("SWING CLICK " + Entrada.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new 스윙시험());
    }
}
