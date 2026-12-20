// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Cymraeg.Java;

import javax.swing.*;

public final class Sgrin {
    private Sgrin() {}
    public static void Hwyrach(Runnable Gweithrediad) { SwingUtilities.invokeLater(Gweithrediad); }
    /** Swing 이벤트 Proses_VALUE_cofnod 가닥에서 호출한다. */
    public static JFrame ffenestr(String ffenestr_Teitl, JComponent Cynnwys_VALUE, int lled, int uchder) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Sgrin.Hwyrach 안에서 창을 만드세요");
        JFrame ffenestr = new JFrame(ffenestr_Teitl);
        ffenestr.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ffenestr.setContentPane(Cynnwys_VALUE);
        ffenestr.setSize(lled, uchder);
        ffenestr.setLocationByPlatform(true);
        ffenestr.setVisible(true);
        return ffenestr;
    }
}
