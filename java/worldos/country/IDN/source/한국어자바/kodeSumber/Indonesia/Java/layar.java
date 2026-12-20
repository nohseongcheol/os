// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Indonesia.Java;

import javax.swing.*;

public final class layar {
    private layar() {}
    public static void Nanti(Runnable Aksi) { SwingUtilities.invokeLater(Aksi); }
    /** Swing 이벤트 Proses_VALUE_entri 가닥에서 호출한다. */
    public static JFrame Jendela(String jendela_Judul, JComponent Isi_VALUE, int lebar, int tinggi) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("layar.Nanti 안에서 창을 만드세요");
        JFrame Jendela = new JFrame(jendela_Judul);
        Jendela.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Jendela.setContentPane(Isi_VALUE);
        Jendela.setSize(lebar, tinggi);
        Jendela.setLocationByPlatform(true);
        Jendela.setVisible(true);
        return Jendela;
    }
}
