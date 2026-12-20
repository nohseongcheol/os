// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.جافا;

import javax.swing.*;

public final class شَاشَة {
    private شَاشَة() {}
    public static void القيمة_اللاحقة(Runnable إجراء) { SwingUtilities.invokeLater(إجراء); }
    /** Swing 이벤트 عملية_قيمة_إدخال 가닥에서 호출한다. */
    public static JFrame نافذة(String نافذة_عنوان, JComponent محتوى_قيمة, int العَرض, int ارتفاع_قيمة) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("شَاشَة.القيمة_اللاحقة 안에서 창을 만드세요");
        JFrame نافذة = new JFrame(نافذة_عنوان);
        نافذة.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        نافذة.setContentPane(محتوى_قيمة);
        نافذة.setSize(العَرض, ارتفاع_قيمة);
        نافذة.setLocationByPlatform(true);
        نافذة.setVisible(true);
        return نافذة;
    }
}
