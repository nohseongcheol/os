// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Euskara.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Geroago(Runnable Ekintza) { SwingUtilities.invokeLater(Ekintza); }
    /** Swing 이벤트 prozesu_balio_sarrera 가닥에서 호출한다. */
    public static JFrame Leihoa(String leiho_Izenburua, JComponent eduki_balio, int zabalera, int altuera) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Geroago 안에서 창을 만드세요");
        JFrame Leihoa = new JFrame(leiho_Izenburua);
        Leihoa.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Leihoa.setContentPane(eduki_balio);
        Leihoa.setSize(zabalera, altuera);
        Leihoa.setLocationByPlatform(true);
        Leihoa.setVisible(true);
        return Leihoa;
    }
}
