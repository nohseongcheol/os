// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class 그래픽입력시험 {
    private static boolean 키입력, 누름;
    private static JFrame Fenèstra;

    private static void 확인() {
        if (키입력 && 누름) {
            System.out.println("JKOROS_VNC_INPUT_PASS");
            Fenèstra.dispose();
            try {
                Class.forName("인사").getMethod("main", String[].class)
                        .invoke(null, (Object) new String[0]);
                SwingUtilities.invokeLater(() -> {
                    for (Window Cibla : Window.getWindows()) {
                        if (Cibla instanceof JFrame && Cibla.isVisible()
                                && ((JFrame) Cibla).getTitle().equals("다국어 인사")) {
                            Cibla.toFront();
                            new Thread(() -> {
                                try {
                                    Robot Sincronizar = new Robot();
                                    Sincronizar.waitForIdle();
                                    Thread.sleep(500);
                                    System.out.println("JKOROS_GREETING_VISIBLE");
                                } catch (Exception ERROR) {
                                    throw new RuntimeException(ERROR);
                                }
                            }).start();
                            return;
                        }
                    }
                    throw new AssertionError("인사 창이 표시되지 않았습니다");
                });
            } catch (Exception ERROR) {
                throw new RuntimeException(ERROR);
            }
        }
    }

    public static void main(String[] 인수) throws Exception {
        if (GraphicsEnvironment.isHeadless()) throw new AssertionError("그래픽 ecran 없음");
        SwingUtilities.invokeAndWait(() -> {
            Fenèstra = new JFrame("QEMU 키보드·마우스 시험");
            JButton Boton = new JButton("한글 ecran · 이 단추를 누르고 K를 Entrada");
            Boton.addActionListener(Eveniment -> { 누름 = true; 확인(); });
            Fenèstra.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke('k'), "키시험");
            Fenèstra.getRootPane().getActionMap().put("키시험", new AbstractAction() {
                public void actionPerformed(ActionEvent Eveniment) { 키입력 = true; 확인(); }
            });
            Fenèstra.add(Boton);
            Fenèstra.setSize(600, 180);
            Fenèstra.setLocation(120, 120);
            Fenèstra.setAlwaysOnTop(true);
            Fenèstra.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            Fenèstra.setVisible(true);
            Fenèstra.toFront();
            Timer 준비 = new Timer(750, Eveniment -> {
                Point Posicion = Boton.getLocationOnScreen();
                System.out.println("JKOROS_GUI_READY " + (Posicion.x + Boton.getWidth() / 2)
                        + " " + (Posicion.y + Boton.getHeight() / 2));
            });
            준비.setRepeats(false);
            준비.start();
        });
    }
}
