// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class 그래픽입력시험 {
    private static boolean 키입력, 누름;
    private static JFrame Fenestre;

    private static void 확인() {
        if (키입력 && 누름) {
            System.out.println("JKOROS_VNC_INPUT_PASS");
            Fenestre.dispose();
            try {
                Class.forName("인사").getMethod("main", String[].class)
                        .invoke(null, (Object) new String[0]);
                SwingUtilities.invokeLater(() -> {
                    for (Window 대상 : Window.getWindows()) {
                        if (대상 instanceof JFrame && 대상.isVisible()
                                && ((JFrame) 대상).getTitle().equals("다국어 인사")) {
                            대상.toFront();
                            new Thread(() -> {
                                try {
                                    Robot 동기화 = new Robot();
                                    동기화.waitForIdle();
                                    Thread.sleep(500);
                                    System.out.println("JKOROS_GREETING_VISIBLE");
                                } catch (Exception Erra) {
                                    throw new RuntimeException(Erra);
                                }
                            }).start();
                            return;
                        }
                    }
                    throw new AssertionError("인사 창이 표시되지 않았습니다");
                });
            } catch (Exception Erra) {
                throw new RuntimeException(Erra);
            }
        }
    }

    public static void main(String[] 인수) throws Exception {
        if (GraphicsEnvironment.isHeadless()) throw new AssertionError("그래픽 Ecran 없음");
        SwingUtilities.invokeAndWait(() -> {
            Fenestre = new JFrame("QEMU 키보드·마우스 시험");
            JButton 단추 = new JButton("한글 Ecran · 이 단추를 누르고 K를 입력");
            단추.addActionListener(사건 -> { 누름 = true; 확인(); });
            Fenestre.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke('k'), "키시험");
            Fenestre.getRootPane().getActionMap().put("키시험", new AbstractAction() {
                public void actionPerformed(ActionEvent 사건) { 키입력 = true; 확인(); }
            });
            Fenestre.add(단추);
            Fenestre.setSize(600, 180);
            Fenestre.setLocation(120, 120);
            Fenestre.setAlwaysOnTop(true);
            Fenestre.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            Fenestre.setVisible(true);
            Fenestre.toFront();
            Timer 준비 = new Timer(750, 사건 -> {
                Point Position = 단추.getLocationOnScreen();
                System.out.println("JKOROS_GUI_READY " + (Position.x + 단추.getWidth() / 2)
                        + " " + (Position.y + 단추.getHeight() / 2));
            });
            준비.setRepeats(false);
            준비.start();
        });
    }
}
