// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ikinyarwanda.Java;

import javax.swing.*;

public final class Ikirahuri {
    private Ikirahuri() {}
    public static void 나중에(Runnable Igikorwa) { SwingUtilities.invokeLater(Igikorwa); }
    /** Swing 이벤트 Inzira_agaciro_icyinjizwa 가닥에서 호출한다. */
    public static JFrame idirishya(String idirishya_Umutwe, JComponent Ibirimo_agaciro, int Akarambararo, int uburebure) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("Ikirahuri.나중에 안에서 창을 만드세요");
        JFrame idirishya = new JFrame(idirishya_Umutwe);
        idirishya.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        idirishya.setContentPane(Ibirimo_agaciro);
        idirishya.setSize(Akarambararo, uburebure);
        idirishya.setLocationByPlatform(true);
        idirishya.setVisible(true);
        return idirishya;
    }
}
