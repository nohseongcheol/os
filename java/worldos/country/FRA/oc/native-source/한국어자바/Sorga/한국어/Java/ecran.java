// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class ecran {
    private ecran() {}
    public static void Pus_tard(Runnable Accion) { SwingUtilities.invokeLater(Accion); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Fenèstra(String 제목, JComponent Contengut, int Largor, int auçada) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("ecran.Pus_tard 안에서 창을 만드세요");
        JFrame Fenèstra = new JFrame(제목);
        Fenèstra.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Fenèstra.setContentPane(Contengut);
        Fenèstra.setSize(Largor, auçada);
        Fenèstra.setLocationByPlatform(true);
        Fenèstra.setVisible(true);
        return Fenèstra;
    }
}
