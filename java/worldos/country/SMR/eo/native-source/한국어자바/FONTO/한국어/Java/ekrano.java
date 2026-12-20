// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class ekrano {
    private ekrano() {}
    public static void Poste(Runnable Ago) { SwingUtilities.invokeLater(Ago); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Fenestro(String 제목, JComponent enhavo, int larĝeco, int alteco) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("ekrano.Poste 안에서 창을 만드세요");
        JFrame Fenestro = new JFrame(제목);
        Fenestro.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Fenestro.setContentPane(enhavo);
        Fenestro.setSize(larĝeco, alteco);
        Fenestro.setLocationByPlatform(true);
        Fenestro.setVisible(true);
        return Fenestro;
    }
}
