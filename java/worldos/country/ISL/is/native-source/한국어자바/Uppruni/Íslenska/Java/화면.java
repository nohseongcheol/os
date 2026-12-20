// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Íslenska.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Síðar(Runnable Aðgerð) { SwingUtilities.invokeLater(Aðgerð); }
    /** Swing 이벤트 Ferli_VALUE_færsla 가닥에서 호출한다. */
    public static JFrame Gluggi(String gluggi_Titill, JComponent Efni_VALUE, int breidd, int hæð) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Síðar 안에서 창을 만드세요");
        JFrame Gluggi = new JFrame(gluggi_Titill);
        Gluggi.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Gluggi.setContentPane(Efni_VALUE);
        Gluggi.setSize(breidd, hæð);
        Gluggi.setLocationByPlatform(true);
        Gluggi.setVisible(true);
        return Gluggi;
    }
}
