// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class sgàilean {
    private sgàilean() {}
    public static void Às_a_dhèidh_seo(Runnable Gnìomh) { SwingUtilities.invokeLater(Gnìomh); }
    /** Swing 이벤트 Pròiseas_VALUE_cur_a_steach 가닥에서 호출한다. */
    public static JFrame uinneag(String uinneag_tiotal, JComponent susbaint_VALUE, int leud, int àirde) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("sgàilean.Às_a_dhèidh_seo 안에서 창을 만드세요");
        JFrame uinneag = new JFrame(uinneag_tiotal);
        uinneag.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        uinneag.setContentPane(susbaint_VALUE);
        uinneag.setSize(leud, àirde);
        uinneag.setLocationByPlatform(true);
        uinneag.setVisible(true);
        return uinneag;
    }
}
