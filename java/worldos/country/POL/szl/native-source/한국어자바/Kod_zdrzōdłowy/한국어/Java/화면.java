// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Niyskorzij(Runnable akcyjŏ) { SwingUtilities.invokeLater(akcyjŏ); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Ôkno(String 제목, JComponent Zawartość, int Szyrokość, int wysokość) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Niyskorzij 안에서 창을 만드세요");
        JFrame Ôkno = new JFrame(제목);
        Ôkno.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Ôkno.setContentPane(Zawartość);
        Ôkno.setSize(Szyrokość, wysokość);
        Ôkno.setLocationByPlatform(true);
        Ôkno.setVisible(true);
        return Ôkno;
    }
}
