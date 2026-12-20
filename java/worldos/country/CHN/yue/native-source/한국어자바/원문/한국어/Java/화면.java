// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void 나중에(Runnable 동작) { SwingUtilities.invokeLater(동작); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame 視窗(String 제목, JComponent 내용, int 闊度, int 高度) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.나중에 안에서 창을 만드세요");
        JFrame 視窗 = new JFrame(제목);
        視窗.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        視窗.setContentPane(내용);
        視窗.setSize(闊度, 高度);
        視窗.setLocationByPlatform(true);
        視窗.setVisible(true);
        return 視窗;
    }
}
