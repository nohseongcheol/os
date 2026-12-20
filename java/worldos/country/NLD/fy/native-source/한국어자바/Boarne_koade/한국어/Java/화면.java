// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Letter(Runnable Aksje) { SwingUtilities.invokeLater(Aksje); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Finster(String 제목, JComponent Ynhâld, int Breedte, int hichte) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Letter 안에서 창을 만드세요");
        JFrame Finster = new JFrame(제목);
        Finster.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Finster.setContentPane(Ynhâld);
        Finster.setSize(Breedte, hichte);
        Finster.setLocationByPlatform(true);
        Finster.setVisible(true);
        return Finster;
    }
}
