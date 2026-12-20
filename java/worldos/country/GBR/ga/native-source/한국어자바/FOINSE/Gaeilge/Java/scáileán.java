// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Gaeilge.Java;

import javax.swing.*;

public final class scáileán {
    private scáileán() {}
    public static void Ar_Ball(Runnable Gníomh) { SwingUtilities.invokeLater(Gníomh); }
    /** Swing 이벤트 Próiseas_VALUE_iontráil 가닥에서 호출한다. */
    public static JFrame fuinneog(String fuinneog_Teideal, JComponent Inneachar_VALUE, int leithead, int airde) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("scáileán.Ar_Ball 안에서 창을 만드세요");
        JFrame fuinneog = new JFrame(fuinneog_Teideal);
        fuinneog.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        fuinneog.setContentPane(Inneachar_VALUE);
        fuinneog.setSize(leithead, airde);
        fuinneog.setLocationByPlatform(true);
        fuinneog.setVisible(true);
        return fuinneog;
    }
}
