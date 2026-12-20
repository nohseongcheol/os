// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void 나중에(Runnable āctiō) { SwingUtilities.invokeLater(āctiō); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame fenestra(String 제목, JComponent 내용, int latitudo, int altitudo) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.나중에 안에서 창을 만드세요");
        JFrame fenestra = new JFrame(제목);
        fenestra.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        fenestra.setContentPane(내용);
        fenestra.setSize(latitudo, altitudo);
        fenestra.setLocationByPlatform(true);
        fenestra.setVisible(true);
        return fenestra;
    }
}
