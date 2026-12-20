// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package magyar.Java;

import javax.swing.*;

public final class képernyő {
    private képernyő() {}
    public static void Később(Runnable Művelet) { SwingUtilities.invokeLater(Művelet); }
    /** Swing 이벤트 folyamat_ÉRTÉK_bejegyzés 가닥에서 호출한다. */
    public static JFrame Ablak(String ablak_Cím, JComponent Tartalom_ÉRTÉK, int szélesség, int magasság) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("képernyő.Később 안에서 창을 만드세요");
        JFrame Ablak = new JFrame(ablak_Cím);
        Ablak.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Ablak.setContentPane(Tartalom_ÉRTÉK);
        Ablak.setSize(szélesség, magasság);
        Ablak.setLocationByPlatform(true);
        Ablak.setVisible(true);
        return Ablak;
    }
}
