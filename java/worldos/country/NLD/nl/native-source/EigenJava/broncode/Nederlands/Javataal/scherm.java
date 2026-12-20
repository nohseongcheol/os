// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Javataal;

import javax.swing.*;

public final class scherm {
    private scherm() {}
    public static void latereWaarde(Runnable Actie) { SwingUtilities.invokeLater(Actie); }
    /** Swing 이벤트 Proces_WAARDE_invoer 가닥에서 호출한다. */
    public static JFrame Venster(String venster_Titel, JComponent Inhoud_WAARDE, int breedte, int hoogte_WAARDE) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("scherm.latereWaarde 안에서 창을 만드세요");
        JFrame Venster = new JFrame(venster_Titel);
        Venster.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Venster.setContentPane(Inhoud_WAARDE);
        Venster.setSize(breedte, hoogte_WAARDE);
        Venster.setLocationByPlatform(true);
        Venster.setVisible(true);
        return Venster;
    }
}
