// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class Pantalla {
    private Pantalla() {}
    public static void Sero(Runnable Aición) { SwingUtilities.invokeLater(Aición); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Ventana(String 제목, JComponent Conteníu, int anchor, int altor) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Pantalla.Sero 안에서 창을 만드세요");
        JFrame Ventana = new JFrame(제목);
        Ventana.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Ventana.setContentPane(Conteníu);
        Ventana.setSize(anchor, altor);
        Ventana.setLocationByPlatform(true);
        Ventana.setVisible(true);
        return Ventana;
    }
}
