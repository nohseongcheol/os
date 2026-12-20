// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Pózdźej(Runnable Akcija) { SwingUtilities.invokeLater(Akcija); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Wokno(String 제목, JComponent Wopśimjeśe, int Šyrokosć, int Wusokosć) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Pózdźej 안에서 창을 만드세요");
        JFrame Wokno = new JFrame(제목);
        Wokno.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Wokno.setContentPane(Wopśimjeśe);
        Wokno.setSize(Šyrokosć, Wusokosć);
        Wokno.setLocationByPlatform(true);
        Wokno.setVisible(true);
        return Wokno;
    }
}
