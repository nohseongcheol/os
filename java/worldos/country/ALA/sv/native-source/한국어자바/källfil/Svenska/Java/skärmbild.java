// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Svenska.Java;

import javax.swing.*;

public final class skärmbild {
    private skärmbild() {}
    public static void Senare(Runnable Åtgärd) { SwingUtilities.invokeLater(Åtgärd); }
    /** Swing 이벤트 Process_värde_post 가닥에서 호출한다. */
    public static JFrame Fönster(String fönster_titel, JComponent Innehåll_värde, int bredd, int höjd) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("skärmbild.Senare 안에서 창을 만드세요");
        JFrame Fönster = new JFrame(fönster_titel);
        Fönster.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Fönster.setContentPane(Innehåll_värde);
        Fönster.setSize(bredd, höjd);
        Fönster.setLocationByPlatform(true);
        Fönster.setVisible(true);
        return Fönster;
    }
}
