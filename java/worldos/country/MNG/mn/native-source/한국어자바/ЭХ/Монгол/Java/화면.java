// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Монгол.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Хожим_нь(Runnable Үйлдэл) { SwingUtilities.invokeLater(Үйлдэл); }
    /** Swing 이벤트 үйл_явц_утга_оролт 가닥에서 호출한다. */
    public static JFrame цонх(String цонх_Гарчиг, JComponent Агуулга_утга, int Өргөн, int өндөр) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Хожим_нь 안에서 창을 만드세요");
        JFrame цонх = new JFrame(цонх_Гарчиг);
        цонх.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        цонх.setContentPane(Агуулга_утга);
        цонх.setSize(Өргөн, өндөр);
        цонх.setLocationByPlatform(true);
        цонх.setVisible(true);
        return цонх;
    }
}
