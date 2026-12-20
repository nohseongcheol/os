// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class Billschirm {
    private Billschirm() {}
    public static void 나중에(Runnable Akschoon) { SwingUtilities.invokeLater(Akschoon); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Finster(String 제목, JComponent 내용, int Brede, int Höögd) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Billschirm.나중에 안에서 창을 만드세요");
        JFrame Finster = new JFrame(제목);
        Finster.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Finster.setContentPane(내용);
        Finster.setSize(Brede, Höögd);
        Finster.setLocationByPlatform(true);
        Finster.setVisible(true);
        return Finster;
    }
}
