// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class 그래픽입력시험 {
    private static boolean 키입력, 누름;
    private static JFrame विंडो;

    private static void 확인() {
        if (키입력 && 누름) {
            System.out.println("JKOROS_VNC_INPUT_PASS");
            विंडो.dispose();
            try {
                Class.forName("인사").getMethod("main", String[].class)
                        .invoke(null, (Object) new String[0]);
                SwingUtilities.invokeLater(() -> {
                    for (Window लक्ष्य : Window.getWindows()) {
                        if (लक्ष्य instanceof JFrame && लक्ष्य.isVisible()
                                && ((JFrame) लक्ष्य).getTitle().equals("다국어 인사")) {
                            लक्ष्य.toFront();
                            new Thread(() -> {
                                try {
                                    Robot 동기화 = new Robot();
                                    동기화.waitForIdle();
                                    Thread.sleep(500);
                                    System.out.println("JKOROS_GREETING_VISIBLE");
                                } catch (Exception त्रुटि) {
                                    throw new RuntimeException(त्रुटि);
                                }
                            }).start();
                            return;
                        }
                    }
                    throw new AssertionError("인사 창이 표시되지 않았습니다");
                });
            } catch (Exception त्रुटि) {
                throw new RuntimeException(त्रुटि);
            }
        }
    }

    public static void main(String[] आर्गुमेंट्स) throws Exception {
        if (GraphicsEnvironment.isHeadless()) throw new AssertionError("그래픽 स्क्रीन 없음");
        SwingUtilities.invokeAndWait(() -> {
            विंडो = new JFrame("QEMU 키보드·마우스 시험");
            JButton 단추 = new JButton("한글 स्क्रीन · 이 단추를 누르고 K를 इनपुट");
            단추.addActionListener(사건 -> { 누름 = true; 확인(); });
            विंडो.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke('k'), "키시험");
            विंडो.getRootPane().getActionMap().put("키시험", new AbstractAction() {
                public void actionPerformed(ActionEvent 사건) { 키입력 = true; 확인(); }
            });
            विंडो.add(단추);
            विंडो.setSize(600, 180);
            विंडो.setLocation(120, 120);
            विंडो.setAlwaysOnTop(true);
            विंडो.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            विंडो.setVisible(true);
            विंडो.toFront();
            Timer 준비 = new Timer(750, 사건 -> {
                Point स्थिति = 단추.getLocationOnScreen();
                System.out.println("JKOROS_GUI_READY " + (स्थिति.x + 단추.getWidth() / 2)
                        + " " + (स्थिति.y + 단추.getHeight() / 2));
            });
            준비.setRepeats(false);
            준비.start();
        });
    }
}
