// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package hrvatski.Java;

import javax.swing.*;

public final class Zaslon {
    private Zaslon() {}
    public static void Kasnije(Runnable Aktivnost) { SwingUtilities.invokeLater(Aktivnost); }
    /** Swing 이벤트 Proces_VALUE_unos 가닥에서 호출한다. */
    public static JFrame Prozor(String prozor_Naslov, JComponent Sadržaj_VALUE, int širina, int visina) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Zaslon.Kasnije 안에서 창을 만드세요");
        JFrame Prozor = new JFrame(prozor_Naslov);
        Prozor.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Prozor.setContentPane(Sadržaj_VALUE);
        Prozor.setSize(širina, visina);
        Prozor.setLocationByPlatform(true);
        Prozor.setVisible(true);
        return Prozor;
    }
}
