// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class 그래픽입력시험 {
    private static boolean 키입력, 누름;
    private static JFrame Fenestro;

    private static void 확인() {
        if (키입력 && 누름) {
            System.out.println("JKOROS_VNC_INPUT_PASS");
            Fenestro.dispose();
            try {
                Class.forName("인사").getMethod("main", String[].class)
                        .invoke(null, (Object) new String[0]);
                SwingUtilities.invokeLater(() -> {
                    for (Window Celo : Window.getWindows()) {
                        if (Celo instanceof JFrame && Celo.isVisible()
                                && ((JFrame) Celo).getTitle().equals("다국어 인사")) {
                            Celo.toFront();
                            new Thread(() -> {
                                try {
                                    Robot Sinkronigi = new Robot();
                                    Sinkronigi.waitForIdle();
                                    Thread.sleep(500);
                                    System.out.println("JKOROS_GREETING_VISIBLE");
                                } catch (Exception eraro) {
                                    throw new RuntimeException(eraro);
                                }
                            }).start();
                            return;
                        }
                    }
                    throw new AssertionError("인사 창이 표시되지 않았습니다");
                });
            } catch (Exception eraro) {
                throw new RuntimeException(eraro);
            }
        }
    }

    public static void main(String[] Argumentoj) throws Exception {
        if (GraphicsEnvironment.isHeadless()) throw new AssertionError("그래픽 ekrano 없음");
        SwingUtilities.invokeAndWait(() -> {
            Fenestro = new JFrame("QEMU 키보드·마우스 시험");
            JButton butono = new JButton("한글 ekrano · 이 단추를 누르고 K를 Enigo");
            butono.addActionListener(사건 -> { 누름 = true; 확인(); });
            Fenestro.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke('k'), "키시험");
            Fenestro.getRootPane().getActionMap().put("키시험", new AbstractAction() {
                public void actionPerformed(ActionEvent 사건) { 키입력 = true; 확인(); }
            });
            Fenestro.add(butono);
            Fenestro.setSize(600, 180);
            Fenestro.setLocation(120, 120);
            Fenestro.setAlwaysOnTop(true);
            Fenestro.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            Fenestro.setVisible(true);
            Fenestro.toFront();
            Timer 준비 = new Timer(750, 사건 -> {
                Point pozicio = butono.getLocationOnScreen();
                System.out.println("JKOROS_GUI_READY " + (pozicio.x + butono.getWidth() / 2)
                        + " " + (pozicio.y + butono.getHeight() / 2));
            });
            준비.setRepeats(false);
            준비.start();
        });
    }
}
