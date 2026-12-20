// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class 그래픽입력시험 {
    private static boolean 키입력, 누름;
    private static JFrame Wokno;

    private static void 확인() {
        if (키입력 && 누름) {
            System.out.println("JKOROS_VNC_INPUT_PASS");
            Wokno.dispose();
            try {
                Class.forName("인사").getMethod("main", String[].class)
                        .invoke(null, (Object) new String[0]);
                SwingUtilities.invokeLater(() -> {
                    for (Window Cil : Window.getWindows()) {
                        if (Cil instanceof JFrame && Cil.isVisible()
                                && ((JFrame) Cil).getTitle().equals("다국어 인사")) {
                            Cil.toFront();
                            new Thread(() -> {
                                try {
                                    Robot Synchronizować = new Robot();
                                    Synchronizować.waitForIdle();
                                    Thread.sleep(500);
                                    System.out.println("JKOROS_GREETING_VISIBLE");
                                } catch (Exception Zmylk) {
                                    throw new RuntimeException(Zmylk);
                                }
                            }).start();
                            return;
                        }
                    }
                    throw new AssertionError("인사 창이 표시되지 않았습니다");
                });
            } catch (Exception Zmylk) {
                throw new RuntimeException(Zmylk);
            }
        }
    }

    public static void main(String[] 인수) throws Exception {
        if (GraphicsEnvironment.isHeadless()) throw new AssertionError("그래픽 화면 없음");
        SwingUtilities.invokeAndWait(() -> {
            Wokno = new JFrame("QEMU 키보드·마우스 시험");
            JButton 단추 = new JButton("한글 화면 · 이 단추를 누르고 K를 Zapodaće");
            단추.addActionListener(사건 -> { 누름 = true; 확인(); });
            Wokno.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke('k'), "키시험");
            Wokno.getRootPane().getActionMap().put("키시험", new AbstractAction() {
                public void actionPerformed(ActionEvent 사건) { 키입력 = true; 확인(); }
            });
            Wokno.add(단추);
            Wokno.setSize(600, 180);
            Wokno.setLocation(120, 120);
            Wokno.setAlwaysOnTop(true);
            Wokno.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            Wokno.setVisible(true);
            Wokno.toFront();
            Timer 준비 = new Timer(750, 사건 -> {
                Point Pozicija = 단추.getLocationOnScreen();
                System.out.println("JKOROS_GUI_READY " + (Pozicija.x + 단추.getWidth() / 2)
                        + " " + (Pozicija.y + 단추.getHeight() / 2));
            });
            준비.setRepeats(false);
            준비.start();
        });
    }
}
