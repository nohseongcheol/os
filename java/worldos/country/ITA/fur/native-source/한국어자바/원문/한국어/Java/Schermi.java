// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class Schermi {
    private Schermi() {}
    public static void 나중에(Runnable Azion) { SwingUtilities.invokeLater(Azion); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Barcon(String 제목, JComponent 내용, int Largjece, int altece) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Schermi.나중에 안에서 창을 만드세요");
        JFrame Barcon = new JFrame(제목);
        Barcon.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Barcon.setContentPane(내용);
        Barcon.setSize(Largjece, altece);
        Barcon.setLocationByPlatform(true);
        Barcon.setVisible(true);
        return Barcon;
    }
}
