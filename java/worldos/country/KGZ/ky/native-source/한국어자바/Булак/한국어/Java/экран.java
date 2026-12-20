// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class экран {
    private экран() {}
    public static void 나중에(Runnable Аракети) { SwingUtilities.invokeLater(Аракети); }
    /** Swing 이벤트 Процесс_маани_киргизме_жазуу 가닥에서 호출한다. */
    public static JFrame терезе(String терезе_Наам, JComponent Мазмун_маани, int эн, int бийиктик) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("экран.나중에 안에서 창을 만드세요");
        JFrame терезе = new JFrame(терезе_Наам);
        терезе.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        терезе.setContentPane(Мазмун_маани);
        терезе.setSize(эн, бийиктик);
        терезе.setLocationByPlatform(true);
        терезе.setVisible(true);
        return терезе;
    }
}
