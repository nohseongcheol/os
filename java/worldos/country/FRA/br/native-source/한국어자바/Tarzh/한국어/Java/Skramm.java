// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class Skramm {
    private Skramm() {}
    public static void 나중에(Runnable Gwezhiad) { SwingUtilities.invokeLater(Gwezhiad); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Prenestr(String 제목, JComponent Endalc_had, int led, int uhelded) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Skramm.나중에 안에서 창을 만드세요");
        JFrame Prenestr = new JFrame(제목);
        Prenestr.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Prenestr.setContentPane(Endalc_had);
        Prenestr.setSize(led, uhelded);
        Prenestr.setLocationByPlatform(true);
        Prenestr.setVisible(true);
        return Prenestr;
    }
}
