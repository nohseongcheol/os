// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class Ecran {
    private Ecran() {}
    public static void 나중에(Runnable Action) { SwingUtilities.invokeLater(Action); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Fenestre(String 제목, JComponent 내용, int Largore, int 높이) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Ecran.나중에 안에서 창을 만드세요");
        JFrame Fenestre = new JFrame(제목);
        Fenestre.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Fenestre.setContentPane(내용);
        Fenestre.setSize(Largore, 높이);
        Fenestre.setLocationByPlatform(true);
        Fenestre.setVisible(true);
        return Fenestre;
    }
}
