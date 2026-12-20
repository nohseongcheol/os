// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class экран {
    private экран() {}
    public static void 나중에(Runnable Дзеянне) { SwingUtilities.invokeLater(Дзеянне); }
    /** Swing 이벤트 Працэс_значэнне_увядзенне 가닥에서 호출한다. */
    public static JFrame акно(String акно_Загаловак, JComponent кантэнт_значэнне, int шырыня, int вышыня) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("экран.나중에 안에서 창을 만드세요");
        JFrame акно = new JFrame(акно_Загаловак);
        акно.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        акно.setContentPane(кантэнт_значэнне);
        акно.setSize(шырыня, вышыня);
        акно.setLocationByPlatform(true);
        акно.setVisible(true);
        return акно;
    }
}
