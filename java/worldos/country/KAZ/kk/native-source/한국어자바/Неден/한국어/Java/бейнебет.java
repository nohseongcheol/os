// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class бейнебет {
    private бейнебет() {}
    public static void Кейін(Runnable Әрекет) { SwingUtilities.invokeLater(Әрекет); }
    /** Swing 이벤트 Процесс_мән_енгізу 가닥에서 호출한다. */
    public static JFrame Терезе(String терезе_Тақырып, JComponent мазмұн_мән, int ені, int биіктік) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("бейнебет.Кейін 안에서 창을 만드세요");
        JFrame Терезе = new JFrame(терезе_Тақырып);
        Терезе.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Терезе.setContentPane(мазмұн_мән);
        Терезе.setSize(ені, биіктік);
        Терезе.setLocationByPlatform(true);
        Терезе.setVisible(true);
        return Терезе;
    }
}
