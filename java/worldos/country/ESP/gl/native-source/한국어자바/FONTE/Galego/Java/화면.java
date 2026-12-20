// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Galego.Java;

import javax.swing.*;

public final class 화면 {
    private 화면() {}
    public static void Máis_tarde(Runnable Acción) { SwingUtilities.invokeLater(Acción); }
    /** Swing 이벤트 Proceso_VALOR_introdución 가닥에서 호출한다. */
    public static JFrame Xanela(String ventá_Título, JComponent Contido_VALOR, int ancho, int altura) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("화면.Máis_tarde 안에서 창을 만드세요");
        JFrame Xanela = new JFrame(ventá_Título);
        Xanela.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Xanela.setContentPane(Contido_VALOR);
        Xanela.setSize(ancho, altura);
        Xanela.setLocationByPlatform(true);
        Xanela.setVisible(true);
        return Xanela;
    }
}
