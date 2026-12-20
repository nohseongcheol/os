// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Pozdźišo(Runnable Akcija) { SwingUtilities.invokeLater(Akcija); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Wokno(String 제목, JComponent Wobsah, int šěrokosć, int wysokosć) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Pozdźišo 안에서 창을 만드세요");
        JFrame Wokno = new JFrame(제목);
        Wokno.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Wokno.setContentPane(Wobsah);
        Wokno.setSize(šěrokosć, wysokosć);
        Wokno.setLocationByPlatform(true);
        Wokno.setVisible(true);
        return Wokno;
    }
}
