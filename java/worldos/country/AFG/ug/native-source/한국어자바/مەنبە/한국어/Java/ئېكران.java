// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class ئېكران {
    private ئېكران() {}
    public static void 나중에(Runnable مەشغۇلات) { SwingUtilities.invokeLater(مەشغۇلات); }
    /** Swing 이벤트 جەريان_قىممىتى_كىرگۈزۈش 가닥에서 호출한다. */
    public static JFrame كۆزنەك(String كۆزنەك_تېما, JComponent مەزمۇن_قىممىتى, int كەڭلىك, int ئېگىزلىك) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("ئېكران.나중에 안에서 창을 만드세요");
        JFrame كۆزنەك = new JFrame(كۆزنەك_تېما);
        كۆزنەك.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        كۆزنەك.setContentPane(مەزمۇن_قىممىتى);
        كۆزنەك.setSize(كەڭلىك, ئېگىزلىك);
        كۆزنەك.setLocationByPlatform(true);
        كۆزنەك.setVisible(true);
        return كۆزنەك;
    }
}
