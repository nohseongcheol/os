// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.Java;

import javax.swing.*;

public final class schermata {
    private schermata() {}
    public static void valoreSuccessivo(Runnable Azione) { SwingUtilities.invokeLater(Azione); }
    /** Swing 이벤트 Processi_VALORE_voce 가닥에서 호출한다. */
    public static JFrame Finestra(String finestra_titolo, JComponent Contenuto_VALORE, int larghezza, int altezza_VALORE) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("schermata.valoreSuccessivo 안에서 창을 만드세요");
        JFrame Finestra = new JFrame(finestra_titolo);
        Finestra.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Finestra.setContentPane(Contenuto_VALORE);
        Finestra.setSize(larghezza, altezza_VALORE);
        Finestra.setLocationByPlatform(true);
        Finestra.setVisible(true);
        return Finestra;
    }
}
