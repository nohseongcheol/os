// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package اردو.جاوا;

import javax.swing.*;

public final class سْکْرِین {
    private سْکْرِین() {}
    public static void 나중에(Runnable عمل) { SwingUtilities.invokeLater(عمل); }
    /** Swing 이벤트 عمل_قدر_اندراج 가닥에서 호출한다. */
    public static JFrame ونڈو(String دریچہ_عنوان, JComponent مشمول_قدر, int اونچائی, int قد) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("سْکْرِین.나중에 안에서 창을 만드세요");
        JFrame ونڈو = new JFrame(دریچہ_عنوان);
        ونڈو.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ونڈو.setContentPane(مشمول_قدر);
        ونڈو.setSize(اونچائی, قد);
        ونڈو.setLocationByPlatform(true);
        ونڈو.setVisible(true);
        return ونڈو;
    }
}
