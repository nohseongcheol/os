// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Luengache_de_programación_Java;

import javax.swing.*;

public final class Pantalla {
    private Pantalla() {}
    public static void 나중에(Runnable Acción) { SwingUtilities.invokeLater(Acción); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame 창(String 제목, JComponent 내용, int Amplaria, int Altura) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Pantalla.나중에 안에서 창을 만드세요");
        JFrame 창 = new JFrame(제목);
        창.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        창.setContentPane(내용);
        창.setSize(Amplaria, Altura);
        창.setLocationByPlatform(true);
        창.setVisible(true);
        return 창;
    }
}
