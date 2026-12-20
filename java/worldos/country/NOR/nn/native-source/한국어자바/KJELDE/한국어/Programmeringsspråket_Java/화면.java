// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Programmeringsspråket_Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Seinare(Runnable Handling) { SwingUtilities.invokeLater(Handling); }
    /** Swing 이벤트 Prosess_VALUE_oppføring 가닥에서 호출한다. */
    public static JFrame vindauge(String vindauge_Tittel, JComponent Innhald_VALUE, int breidd, int høgd) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Seinare 안에서 창을 만드세요");
        JFrame vindauge = new JFrame(vindauge_Tittel);
        vindauge.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        vindauge.setContentPane(Innhald_VALUE);
        vindauge.setSize(breidd, høgd);
        vindauge.setLocationByPlatform(true);
        vindauge.setVisible(true);
        return vindauge;
    }
}
