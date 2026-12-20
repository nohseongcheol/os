// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class Agdil {
    private Agdil() {}
    public static void Tcki(Runnable Tigawt) { SwingUtilities.invokeLater(Tigawt); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Asfaylu(String 제목, JComponent Agbur, int Tehri, int 높이) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Agdil.Tcki 안에서 창을 만드세요");
        JFrame Asfaylu = new JFrame(제목);
        Asfaylu.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Asfaylu.setContentPane(Agbur);
        Asfaylu.setSize(Tehri, 높이);
        Asfaylu.setLocationByPlatform(true);
        Asfaylu.setVisible(true);
        return Asfaylu;
    }
}
