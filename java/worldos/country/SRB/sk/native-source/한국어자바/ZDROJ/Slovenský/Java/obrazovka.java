// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Slovenský.Java;

import javax.swing.*;

public final class obrazovka {
    private obrazovka() {}
    public static void Neskôr(Runnable Akcia) { SwingUtilities.invokeLater(Akcia); }
    /** Swing 이벤트 Proces_VALUE_položka 가닥에서 호출한다. */
    public static JFrame Okno(String okno_Názov, JComponent obsah_VALUE, int šírka, int výška_VALUE) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("obrazovka.Neskôr 안에서 창을 만드세요");
        JFrame Okno = new JFrame(okno_Názov);
        Okno.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Okno.setContentPane(obsah_VALUE);
        Okno.setSize(šírka, výška_VALUE);
        Okno.setLocationByPlatform(true);
        Okno.setVisible(true);
        return Okno;
    }
}
