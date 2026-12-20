// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import javax.swing.*;

public final class អេក្រង់ {
    private អេក្រង់() {}
    public static void 나중에(Runnable អំពើ) { SwingUtilities.invokeLater(អំពើ); }
    /** Swing 이벤트 ដំណើរការ_តំលៃ_ការបញ្ចូល 가닥에서 호출한다. */
    public static JFrame វីនដូ(String វីនដូ_ចំណងជើង, JComponent មាតិកា_តំលៃ, int ទទីង, int កំពស់) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("អេក្រង់.나중에 안에서 창을 만드세요");
        JFrame វីនដូ = new JFrame(វីនដូ_ចំណងជើង);
        វីនដូ.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        វីនដូ.setContentPane(មាតិកា_តំលៃ);
        វីនដូ.setSize(ទទីង, កំពស់);
        វីនដូ.setLocationByPlatform(true);
        វីនដូ.setVisible(true);
        return វីនដូ;
    }
}
