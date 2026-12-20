// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package polski.Java;

import javax.swing.*;

public final class ekran {
    private ekran() {}
    public static void Później(Runnable Akcja) { SwingUtilities.invokeLater(Akcja); }
    /** Swing 이벤트 Proces_WARTOŚĆ_wpis 가닥에서 호출한다. */
    public static JFrame Okno(String okno_Tytuł, JComponent treść_WARTOŚĆ_cb0f2404, int szerokość, int wysokość_WARTOŚĆ) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("ekran.Później 안에서 창을 만드세요");
        JFrame Okno = new JFrame(okno_Tytuł);
        Okno.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Okno.setContentPane(treść_WARTOŚĆ_cb0f2404);
        Okno.setSize(szerokość, wysokość_WARTOŚĆ);
        Okno.setLocationByPlatform(true);
        Okno.setVisible(true);
        return Okno;
    }
}
