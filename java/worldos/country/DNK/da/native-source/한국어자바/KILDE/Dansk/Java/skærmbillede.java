// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Dansk.Java;

import javax.swing.*;

public final class skærmbillede {
    private skærmbillede() {}
    public static void Senere(Runnable Handling) { SwingUtilities.invokeLater(Handling); }
    /** Swing 이벤트 Proces_VÆRDI_post 가닥에서 호출한다. */
    public static JFrame Vindue(String vindue_Titel, JComponent Indhold_VÆRDI, int bredde, int højde) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("skærmbillede.Senere 안에서 창을 만드세요");
        JFrame Vindue = new JFrame(vindue_Titel);
        Vindue.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Vindue.setContentPane(Indhold_VÆRDI);
        Vindue.setSize(bredde, højde);
        Vindue.setLocationByPlatform(true);
        Vindue.setVisible(true);
        return Vindue;
    }
}
