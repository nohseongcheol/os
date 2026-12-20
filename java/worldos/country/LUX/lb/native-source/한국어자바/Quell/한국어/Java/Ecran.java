// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class Ecran {
    private Ecran() {}
    public static void 나중에(Runnable Aktioun) { SwingUtilities.invokeLater(Aktioun); }
    /** Swing 이벤트 Prozess_VALUE_Agab 가닥에서 호출한다. */
    public static JFrame Fënster(String Fënster_Titel, JComponent Inhalt_VALUE, int Breet, int Héicht) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Ecran.나중에 안에서 창을 만드세요");
        JFrame Fënster = new JFrame(Fënster_Titel);
        Fënster.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Fënster.setContentPane(Inhalt_VALUE);
        Fënster.setSize(Breet, Héicht);
        Fënster.setLocationByPlatform(true);
        Fënster.setVisible(true);
        return Fënster;
    }
}
