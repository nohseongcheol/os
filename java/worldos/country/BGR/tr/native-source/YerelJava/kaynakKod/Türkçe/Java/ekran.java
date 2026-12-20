// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Türkçe.Java;

import javax.swing.*;

public final class ekran {
    private ekran() {}
    public static void sonrakiDeğer(Runnable Eylem) { SwingUtilities.invokeLater(Eylem); }
    /** Swing 이벤트 işlem_değer_girdi 가닥에서 호출한다. */
    public static JFrame Pencere(String pencere_Başlık, JComponent içerik_değer, int genişliği, int boyu) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("ekran.sonrakiDeğer 안에서 창을 만드세요");
        JFrame Pencere = new JFrame(pencere_Başlık);
        Pencere.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Pencere.setContentPane(içerik_değer);
        Pencere.setSize(genişliği, boyu);
        Pencere.setLocationByPlatform(true);
        Pencere.setVisible(true);
        return Pencere;
    }
}
