// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class 그래픽입력시험 {
    private static boolean 키입력, 누름;
    private static JFrame Finster;

    private static void 확인() {
        if (키입력 && 누름) {
            System.out.println("JKOROS_VNC_INPUT_PASS");
            Finster.dispose();
            try {
                Class.forName("인사").getMethod("main", String[].class)
                        .invoke(null, (Object) new String[0]);
                SwingUtilities.invokeLater(() -> {
                    for (Window Doel : Window.getWindows()) {
                        if (Doel instanceof JFrame && Doel.isVisible()
                                && ((JFrame) Doel).getTitle().equals("다국어 인사")) {
                            Doel.toFront();
                            new Thread(() -> {
                                try {
                                    Robot Syngronisearje = new Robot();
                                    Syngronisearje.waitForIdle();
                                    Thread.sleep(500);
                                    System.out.println("JKOROS_GREETING_VISIBLE");
                                } catch (Exception Flater) {
                                    throw new RuntimeException(Flater);
                                }
                            }).start();
                            return;
                        }
                    }
                    throw new AssertionError("인사 창이 표시되지 않았습니다");
                });
            } catch (Exception Flater) {
                throw new RuntimeException(Flater);
            }
        }
    }

    public static void main(String[] Arguminten) throws Exception {
        if (GraphicsEnvironment.isHeadless()) throw new AssertionError("그래픽 화면 없음");
        SwingUtilities.invokeAndWait(() -> {
            Finster = new JFrame("QEMU 키보드·마우스 시험");
            JButton 단추 = new JButton("한글 화면 · 이 단추를 누르고 K를 Ynfier");
            단추.addActionListener(사건 -> { 누름 = true; 확인(); });
            Finster.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke('k'), "키시험");
            Finster.getRootPane().getActionMap().put("키시험", new AbstractAction() {
                public void actionPerformed(ActionEvent 사건) { 키입력 = true; 확인(); }
            });
            Finster.add(단추);
            Finster.setSize(600, 180);
            Finster.setLocation(120, 120);
            Finster.setAlwaysOnTop(true);
            Finster.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            Finster.setVisible(true);
            Finster.toFront();
            Timer 준비 = new Timer(750, 사건 -> {
                Point plak = 단추.getLocationOnScreen();
                System.out.println("JKOROS_GUI_READY " + (plak.x + 단추.getWidth() / 2)
                        + " " + (plak.y + 단추.getHeight() / 2));
            });
            준비.setRepeats(false);
            준비.start();
        });
    }
}
