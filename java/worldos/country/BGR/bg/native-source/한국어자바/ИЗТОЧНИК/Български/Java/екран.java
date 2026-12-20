// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Български.Java;

import javax.swing.*;

public final class екран {
    private екран() {}
    public static void По_късно(Runnable Операция) { SwingUtilities.invokeLater(Операция); }
    /** Swing 이벤트 Процес_стойност_запис 가닥에서 호출한다. */
    public static JFrame Прозорец(String прозорец_Заглавие, JComponent Съдържание_стойност, int ширина, int височина) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("екран.По_късно 안에서 창을 만드세요");
        JFrame Прозорец = new JFrame(прозорец_Заглавие);
        Прозорец.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Прозорец.setContentPane(Съдържание_стойност);
        Прозорец.setSize(ширина, височина);
        Прозорец.setLocationByPlatform(true);
        Прозорец.setVisible(true);
        return Прозорец;
    }
}
