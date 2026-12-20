// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Latviešu.Java;

import javax.swing.*;

public final class ekrāns {
    private ekrāns() {}
    public static void Vēlāk(Runnable Darbība) { SwingUtilities.invokeLater(Darbība); }
    /** Swing 이벤트 Process_VALUE_ievade 가닥에서 호출한다. */
    public static JFrame Logs(String logs_nosaukums, JComponent Saturs_VALUE, int platums, int augstums) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("ekrāns.Vēlāk 안에서 창을 만드세요");
        JFrame Logs = new JFrame(logs_nosaukums);
        Logs.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        Logs.setContentPane(Saturs_VALUE);
        Logs.setSize(platums, augstums);
        Logs.setLocationByPlatform(true);
        Logs.setVisible(true);
        return Logs;
    }
}
