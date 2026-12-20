// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class skreno {
    private skreno() {}
    public static void 나중에(Runnable ago) { SwingUtilities.invokeLater(ago); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame fenestro(String 제목, JComponent kontenajo, int larjeso, int 높이) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("skreno.나중에 안에서 창을 만드세요");
        JFrame fenestro = new JFrame(제목);
        fenestro.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        fenestro.setContentPane(kontenajo);
        fenestro.setSize(larjeso, 높이);
        fenestro.setLocationByPlatform(true);
        fenestro.setVisible(true);
        return fenestro;
    }
}
