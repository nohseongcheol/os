// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package suomi.Java;

import javax.swing.*;

public final class kuvaruutu {
    private kuvaruutu() {}
    public static void Myöhemmin(Runnable Toiminto) { SwingUtilities.invokeLater(Toiminto); }
    /** Swing 이벤트 prosessi_ARVO_merkintä 가닥에서 호출한다. */
    public static JFrame Ikkuna(String ikkuna_nimi, JComponent Sisältö_ARVO, int leveys, int korkeus) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("kuvaruutu.Myöhemmin 안에서 창을 만드세요");
        JFrame Ikkuna = new JFrame(ikkuna_nimi);
        Ikkuna.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Ikkuna.setContentPane(Sisältö_ARVO);
        Ikkuna.setSize(leveys, korkeus);
        Ikkuna.setLocationByPlatform(true);
        Ikkuna.setVisible(true);
        return Ikkuna;
    }
}
