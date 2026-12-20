// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class स्क्रीन {
    private स्क्रीन() {}
    public static void 나중에(Runnable क्रिया) { SwingUtilities.invokeLater(क्रिया); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame विंडो(String 제목, JComponent विषय, int चओड़ाइ, int उचाई) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("स्क्रीन.나중에 안에서 창을 만드세요");
        JFrame विंडो = new JFrame(제목);
        विंडो.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        विंडो.setContentPane(विषय);
        विंडो.setSize(चओड़ाइ, उचाई);
        विंडो.setLocationByPlatform(true);
        विंडो.setVisible(true);
        return विंडो;
    }
}
