// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class 그래픽입력시험 {
    private static boolean 키입력, 누름;
    private static JFrame Barcon;

    private static void 확인() {
        if (키입력 && 누름) {
            System.out.println("JKOROS_VNC_INPUT_PASS");
            Barcon.dispose();
            try {
                Class.forName("인사").getMethod("main", String[].class)
                        .invoke(null, (Object) new String[0]);
                SwingUtilities.invokeLater(() -> {
                    for (Window Obietîf : Window.getWindows()) {
                        if (Obietîf instanceof JFrame && Obietîf.isVisible()
                                && ((JFrame) Obietîf).getTitle().equals("다국어 인사")) {
                            Obietîf.toFront();
                            new Thread(() -> {
                                try {
                                    Robot Sincronize = new Robot();
                                    Sincronize.waitForIdle();
                                    Thread.sleep(500);
                                    System.out.println("JKOROS_GREETING_VISIBLE");
                                } catch (Exception Erôr) {
                                    throw new RuntimeException(Erôr);
                                }
                            }).start();
                            return;
                        }
                    }
                    throw new AssertionError("인사 창이 표시되지 않았습니다");
                });
            } catch (Exception Erôr) {
                throw new RuntimeException(Erôr);
            }
        }
    }

    public static void main(String[] Argoments) throws Exception {
        if (GraphicsEnvironment.isHeadless()) throw new AssertionError("그래픽 Schermi 없음");
        SwingUtilities.invokeAndWait(() -> {
            Barcon = new JFrame("QEMU 키보드·마우스 시험");
            JButton 단추 = new JButton("한글 Schermi · 이 단추를 누르고 K를 입력");
            단추.addActionListener(사건 -> { 누름 = true; 확인(); });
            Barcon.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke('k'), "키시험");
            Barcon.getRootPane().getActionMap().put("키시험", new AbstractAction() {
                public void actionPerformed(ActionEvent 사건) { 키입력 = true; 확인(); }
            });
            Barcon.add(단추);
            Barcon.setSize(600, 180);
            Barcon.setLocation(120, 120);
            Barcon.setAlwaysOnTop(true);
            Barcon.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            Barcon.setVisible(true);
            Barcon.toFront();
            Timer 준비 = new Timer(750, 사건 -> {
                Point Posizion = 단추.getLocationOnScreen();
                System.out.println("JKOROS_GUI_READY " + (Posizion.x + 단추.getWidth() / 2)
                        + " " + (Posizion.y + 단추.getHeight() / 2));
            });
            준비.setRepeats(false);
            준비.start();
        });
    }
}
