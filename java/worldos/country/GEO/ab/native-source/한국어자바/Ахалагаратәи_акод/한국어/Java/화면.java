// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Ушьҭан(Runnable Аҟаҵара) { SwingUtilities.invokeLater(Аҟаҵара); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Аԥенџьыр(String 제목, JComponent Иаҵанакуа, int аҭбаара, int Аҳаракыра) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Ушьҭан 안에서 창을 만드세요");
        JFrame Аԥенџьыр = new JFrame(제목);
        Аԥенџьыр.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Аԥенџьыр.setContentPane(Иаҵанакуа);
        Аԥенџьыр.setSize(аҭбаара, Аҳаракыра);
        Аԥенџьыр.setLocationByPlatform(true);
        Аԥенџьыр.setVisible(true);
        return Аԥенџьыр;
    }
}
