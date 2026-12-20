// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class waitroûle {
    private waitroûle() {}
    public static void 나중에(Runnable Accion) { SwingUtilities.invokeLater(Accion); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Purnea(String 제목, JComponent 내용, int Lårdjeur, int Hôteur) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("waitroûle.나중에 안에서 창을 만드세요");
        JFrame Purnea = new JFrame(제목);
        Purnea.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Purnea.setContentPane(내용);
        Purnea.setSize(Lårdjeur, Hôteur);
        Purnea.setLocationByPlatform(true);
        Purnea.setVisible(true);
        return Purnea;
    }
}
