// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package українська.Java;

import javax.swing.*;

public final class екран {
    private екран() {}
    public static void Пізніше(Runnable Дія) { SwingUtilities.invokeLater(Дія); }
    /** Swing 이벤트 процес_значення_запис 가닥에서 호출한다. */
    public static JFrame Вікно(String вікно_Назва, JComponent Вміст_значення, int ширина, int висота) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("екран.Пізніше 안에서 창을 만드세요");
        JFrame Вікно = new JFrame(вікно_Назва);
        Вікно.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Вікно.setContentPane(Вміст_значення);
        Вікно.setSize(ширина, висота);
        Вікно.setLocationByPlatform(true);
        Вікно.setVisible(true);
        return Вікно;
    }
}
