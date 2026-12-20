// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.event.*;
public class สวิง_การทดสอบ implements Runnable, ActionListener {
    JFrame หน้าต่าง;
    JLabel 안내;
    JTextField ป้อนค่า;
    public void run() {
        หน้าต่าง = new JFrame("เอง เคอร์เนล_ค่า Swing");
        หน้าต่าง.setSize(400, 280);
        หน้าต่าง.setLocationRelativeTo(null);
        หน้าต่าง.setLayout(null);
        หน้าต่าง.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        안내 = new JLabel("한글로 Java 코딩");
        안내.setBounds(20, 20, 340, 30);
        ป้อนค่า = new JTextField("ชื่อ");
        ป้อนค่า.setBounds(20, 65, 340, 30);
        JButton ปุ่ม = new JButton("인사하기");
        ปุ่ม.setBounds(20, 110, 180, 32);
        ปุ่ม.addActionListener(this);
        หน้าต่าง.add(안내); หน้าต่าง.add(ป้อนค่า); หน้าต่าง.add(ปุ่ม);
        หน้าต่าง.setVisible(true);
        System.out.println("SWING READY");
    }
    public void actionPerformed(ActionEvent เหตุการณ์) {
        안내.setText("안녕하세요 " + ป้อนค่า.getText());
        System.out.println("SWING CLICK " + ป้อนค่า.getText());
        System.out.println(SwingUtilities.isEventDispatchThread());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new สวิง_การทดสอบ());
    }
}
