// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Română.Java;

import javax.swing.*;

public final class ecran {
    private ecran() {}
    public static void 나중에(Runnable Acțiuni) { SwingUtilities.invokeLater(Acțiuni); }
    /** Swing 이벤트 Proces_VALUE_intrare 가닥에서 호출한다. */
    public static JFrame Fereastră(String fereastră_Titlu, JComponent Conținut_VALUE, int lățime, int înălțime) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("ecran.나중에 안에서 창을 만드세요");
        JFrame Fereastră = new JFrame(fereastră_Titlu);
        Fereastră.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Fereastră.setContentPane(Conținut_VALUE);
        Fereastră.setSize(lățime, înălțime);
        Fereastră.setLocationByPlatform(true);
        Fereastră.setVisible(true);
        return Fereastră;
    }
}
