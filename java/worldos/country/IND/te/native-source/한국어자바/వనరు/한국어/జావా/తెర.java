// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.జావా;

import javax.swing.*;

public final class తెర {
    private తెర() {}
    public static void 나중에(Runnable చర్య) { SwingUtilities.invokeLater(చర్య); }
    /** Swing 이벤트 విధానం_మూల్యం_ప్రవేశం 가닥에서 호출한다. */
    public static JFrame విండో(String గవాక్షం_శీర్షిక, JComponent విషయం_మూల్యం, int వెడల్పు, int ఎత్తు) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("తెర.나중에 안에서 창을 만드세요");
        JFrame విండో = new JFrame(గవాక్షం_శీర్షిక);
        విండో.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        విండో.setContentPane(విషయం_మూల్యం);
        విండో.setSize(వెడల్పు, ఎత్తు);
        విండో.setLocationByPlatform(true);
        విండో.setVisible(true);
        return విండో;
    }
}
