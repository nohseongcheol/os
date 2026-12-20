// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class 그래픽입력시험 {
    private static boolean 키입력, 누름;
    private static JFrame Prenestr;

    private static void 확인() {
        if (키입력 && 누름) {
            System.out.println("JKOROS_VNC_INPUT_PASS");
            Prenestr.dispose();
            try {
                Class.forName("인사").getMethod("main", String[].class)
                        .invoke(null, (Object) new String[0]);
                SwingUtilities.invokeLater(() -> {
                    for (Window Bukenn : Window.getWindows()) {
                        if (Bukenn instanceof JFrame && Bukenn.isVisible()
                                && ((JFrame) Bukenn).getTitle().equals("다국어 인사")) {
                            Bukenn.toFront();
                            new Thread(() -> {
                                try {
                                    Robot Goubredañ = new Robot();
                                    Goubredañ.waitForIdle();
                                    Thread.sleep(500);
                                    System.out.println("JKOROS_GREETING_VISIBLE");
                                } catch (Exception Fazi) {
                                    throw new RuntimeException(Fazi);
                                }
                            }).start();
                            return;
                        }
                    }
                    throw new AssertionError("인사 창이 표시되지 않았습니다");
                });
            } catch (Exception Fazi) {
                throw new RuntimeException(Fazi);
            }
        }
    }

    public static void main(String[] Arventennoù) throws Exception {
        if (GraphicsEnvironment.isHeadless()) throw new AssertionError("그래픽 Skramm 없음");
        SwingUtilities.invokeAndWait(() -> {
            Prenestr = new JFrame("QEMU 키보드·마우스 시험");
            JButton 단추 = new JButton("한글 Skramm · 이 단추를 누르고 K를 Enankañ");
            단추.addActionListener(사건 -> { 누름 = true; 확인(); });
            Prenestr.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke('k'), "키시험");
            Prenestr.getRootPane().getActionMap().put("키시험", new AbstractAction() {
                public void actionPerformed(ActionEvent 사건) { 키입력 = true; 확인(); }
            });
            Prenestr.add(단추);
            Prenestr.setSize(600, 180);
            Prenestr.setLocation(120, 120);
            Prenestr.setAlwaysOnTop(true);
            Prenestr.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            Prenestr.setVisible(true);
            Prenestr.toFront();
            Timer 준비 = new Timer(750, 사건 -> {
                Point Lec_hiadur = 단추.getLocationOnScreen();
                System.out.println("JKOROS_GUI_READY " + (Lec_hiadur.x + 단추.getWidth() / 2)
                        + " " + (Lec_hiadur.y + 단추.getHeight() / 2));
            });
            준비.setRepeats(false);
            준비.start();
        });
    }
}
