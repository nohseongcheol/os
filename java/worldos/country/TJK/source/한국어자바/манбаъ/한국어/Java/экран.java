// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class экран {
    private экран() {}
    public static void 나중에(Runnable Амал) { SwingUtilities.invokeLater(Амал); }
    /** Swing 이벤트 Раванд_қимат_ворида 가닥에서 호출한다. */
    public static JFrame равзана(String равзана_Унвон, JComponent Мӯҳтаво_қимат, int бар, int баландӣ) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("экран.나중에 안에서 창을 만드세요");
        JFrame равзана = new JFrame(равзана_Унвон);
        равзана.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        равзана.setContentPane(Мӯҳтаво_қимат);
        равзана.setSize(бар, баландӣ);
        равзана.setLocationByPlatform(true);
        равзана.setVisible(true);
        return равзана;
    }
}
