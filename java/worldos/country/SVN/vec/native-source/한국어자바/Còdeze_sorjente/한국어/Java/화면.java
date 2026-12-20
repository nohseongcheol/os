// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Pì_tardi(Runnable Asion) { SwingUtilities.invokeLater(Asion); }
    /** Swing 이벤트 처리 가닥에서 호출한다. */
    public static JFrame Fenestra(String 제목, JComponent Contenjùo, int larghesa, int altura) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Pì_tardi 안에서 창을 만드세요");
        JFrame Fenestra = new JFrame(제목);
        Fenestra.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Fenestra.setContentPane(Contenjùo);
        Fenestra.setSize(larghesa, altura);
        Fenestra.setLocationByPlatform(true);
        Fenestra.setVisible(true);
        return Fenestra;
    }
}
