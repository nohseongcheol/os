// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class 그래픽입력시험 {
    private static boolean 키입력, 누름;
    private static JFrame Asfaylu;

    private static void 확인() {
        if (키입력 && 누름) {
            System.out.println("JKOROS_VNC_INPUT_PASS");
            Asfaylu.dispose();
            try {
                Class.forName("인사").getMethod("main", String[].class)
                        .invoke(null, (Object) new String[0]);
                SwingUtilities.invokeLater(() -> {
                    for (Window Asaḍas : Window.getWindows()) {
                        if (Asaḍas instanceof JFrame && Asaḍas.isVisible()
                                && ((JFrame) Asaḍas).getTitle().equals("다국어 인사")) {
                            Asaḍas.toFront();
                            new Thread(() -> {
                                try {
                                    Robot Mtawi = new Robot();
                                    Mtawi.waitForIdle();
                                    Thread.sleep(500);
                                    System.out.println("JKOROS_GREETING_VISIBLE");
                                } catch (Exception Agul) {
                                    throw new RuntimeException(Agul);
                                }
                            }).start();
                            return;
                        }
                    }
                    throw new AssertionError("인사 창이 표시되지 않았습니다");
                });
            } catch (Exception Agul) {
                throw new RuntimeException(Agul);
            }
        }
    }

    public static void main(String[] Ifukal) throws Exception {
        if (GraphicsEnvironment.isHeadless()) throw new AssertionError("그래픽 Agdil 없음");
        SwingUtilities.invokeAndWait(() -> {
            Asfaylu = new JFrame("QEMU 키보드·마우스 시험");
            JButton 단추 = new JButton("한글 Agdil · 이 단추를 누르고 K를 Anekcam");
            단추.addActionListener(사건 -> { 누름 = true; 확인(); });
            Asfaylu.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke('k'), "키시험");
            Asfaylu.getRootPane().getActionMap().put("키시험", new AbstractAction() {
                public void actionPerformed(ActionEvent 사건) { 키입력 = true; 확인(); }
            });
            Asfaylu.add(단추);
            Asfaylu.setSize(600, 180);
            Asfaylu.setLocation(120, 120);
            Asfaylu.setAlwaysOnTop(true);
            Asfaylu.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            Asfaylu.setVisible(true);
            Asfaylu.toFront();
            Timer 준비 = new Timer(750, 사건 -> {
                Point Adeg = 단추.getLocationOnScreen();
                System.out.println("JKOROS_GUI_READY " + (Adeg.x + 단추.getWidth() / 2)
                        + " " + (Adeg.y + 단추.getHeight() / 2));
            });
            준비.setRepeats(false);
            준비.start();
        });
    }
}
