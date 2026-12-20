// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Македонски.Java;

import javax.swing.*;

public final class екра́н {
    private екра́н() {}
    public static void 나중에(Runnable Дејство) { SwingUtilities.invokeLater(Дејство); }
    /** Swing 이벤트 Процес_VALUE_внес 가닥에서 호출한다. */
    public static JFrame прозорец(String прозорец_Наслов, JComponent Содржина_VALUE, int ширина, int висина) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("екра́н.나중에 안에서 창을 만드세요");
        JFrame прозорец = new JFrame(прозорец_Наслов);
        прозорец.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        прозорец.setContentPane(Содржина_VALUE);
        прозорец.setSize(ширина, висина);
        прозорец.setLocationByPlatform(true);
        прозорец.setVisible(true);
        return прозорец;
    }
}
