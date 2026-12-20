// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void 나중에(Runnable Kitendo) { SwingUtilities.invokeLater(Kitendo); }
    /** Swing 이벤트 Mchakato_thamani_ingizo 가닥에서 호출한다. */
    public static JFrame dirisha(String dirisha_Kichwa, JComponent maudhui_thamani, int upana, int Urefu) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.나중에 안에서 창을 만드세요");
        JFrame dirisha = new JFrame(dirisha_Kichwa);
        dirisha.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        dirisha.setContentPane(maudhui_thamani);
        dirisha.setSize(upana, Urefu);
        dirisha.setLocationByPlatform(true);
        dirisha.setVisible(true);
        return dirisha;
    }
}
