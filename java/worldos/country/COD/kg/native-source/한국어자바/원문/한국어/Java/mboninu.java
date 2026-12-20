// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class mboninu {
    private mboninu() {}
    public static void 나중에(Runnable 동작) { SwingUtilities.invokeLater(동작); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame nela(String 제목, JComponent 내용, int 너비, int nda) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("mboninu.나중에 안에서 창을 만드세요");
        JFrame nela = new JFrame(제목);
        nela.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        nela.setContentPane(내용);
        nela.setSize(너비, nda);
        nela.setLocationByPlatform(true);
        nela.setVisible(true);
        return nela;
    }
}
