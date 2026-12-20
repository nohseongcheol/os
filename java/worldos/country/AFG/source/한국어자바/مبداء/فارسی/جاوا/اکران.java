// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package فارسی.جاوا;

import javax.swing.*;

public final class اکران {
    private اکران() {}
    public static void 나중에(Runnable کنش) { SwingUtilities.invokeLater(کنش); }
    /** Swing 이벤트 فرآیند_مقدار_ورودی 가닥에서 호출한다. */
    public static JFrame پنجره(String پنجره_عنوان, JComponent محتوا_مقدار, int عرض, int بلندی) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("اکران.나중에 안에서 창을 만드세요");
        JFrame پنجره = new JFrame(پنجره_عنوان);
        پنجره.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        پنجره.setContentPane(محتوا_مقدار);
        پنجره.setSize(عرض, بلندی);
        پنجره.setLocationByPlatform(true);
        پنجره.setVisible(true);
        return پنجره;
    }
}
