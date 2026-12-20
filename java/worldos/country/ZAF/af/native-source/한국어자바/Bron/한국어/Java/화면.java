// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Later(Runnable Aksie) { SwingUtilities.invokeLater(Aksie); }
    /** Swing 이벤트 Proses_VALUE_inskrywing 가닥에서 호출한다. */
    public static JFrame venster(String venster_Titel, JComponent Inhoud_VALUE, int breedte, int hoogte) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Later 안에서 창을 만드세요");
        JFrame venster = new JFrame(venster_Titel);
        venster.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        venster.setContentPane(Inhoud_VALUE);
        venster.setSize(breedte, hoogte);
        venster.setLocationByPlatform(true);
        venster.setVisible(true);
        return venster;
    }
}
