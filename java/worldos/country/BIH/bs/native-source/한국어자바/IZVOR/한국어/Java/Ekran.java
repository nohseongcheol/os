// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class Ekran {
    private Ekran() {}
    public static void 나중에(Runnable radnja) { SwingUtilities.invokeLater(radnja); }
    /** Swing 이벤트 proces_VALUE_unos 가닥에서 호출한다. */
    public static JFrame prozor(String prozor_Naslov, JComponent Sadržaj_VALUE, int širina, int visina) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Ekran.나중에 안에서 창을 만드세요");
        JFrame prozor = new JFrame(prozor_Naslov);
        prozor.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        prozor.setContentPane(Sadržaj_VALUE);
        prozor.setSize(širina, visina);
        prozor.setLocationByPlatform(true);
        prozor.setVisible(true);
        return prozor;
    }
}
