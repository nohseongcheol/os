// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package slovenščina.Java;

import javax.swing.*;

public final class ekran {
    private ekran() {}
    public static void Kasneje(Runnable Dejanje) { SwingUtilities.invokeLater(Dejanje); }
    /** Swing 이벤트 Proces_VALUE_vnos 가닥에서 호출한다. */
    public static JFrame okno(String okno_naslov, JComponent vsebina_VALUE, int širina, int višina_VALUE) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("ekran.Kasneje 안에서 창을 만드세요");
        JFrame okno = new JFrame(okno_naslov);
        okno.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        okno.setContentPane(vsebina_VALUE);
        okno.setSize(širina, višina_VALUE);
        okno.setLocationByPlatform(true);
        okno.setVisible(true);
        return okno;
    }
}
