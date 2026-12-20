// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Ջավա;

import javax.swing.*;

public final class էկրան {
    private էկրան() {}
    public static void Ավելի_ուշ(Runnable Գործողություն) { SwingUtilities.invokeLater(Գործողություն); }
    /** Swing 이벤트 Ընթացք_արժեք_մուտքագրում 가닥에서 호출한다. */
    public static JFrame պատուհան(String պատուհան_Անվանում, JComponent Բովանդակություն_արժեք, int լայնություն, int բարձրություն) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("էկրան.Ավելի_ուշ 안에서 창을 만드세요");
        JFrame պատուհան = new JFrame(պատուհան_Անվանում);
        պատուհան.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        պատուհան.setContentPane(Բովանդակություն_արժեք);
        պատուհան.setSize(լայնություն, բարձրություն);
        պատուհան.setLocationByPlatform(true);
        պատուհան.setVisible(true);
        return պատուհան;
    }
}
