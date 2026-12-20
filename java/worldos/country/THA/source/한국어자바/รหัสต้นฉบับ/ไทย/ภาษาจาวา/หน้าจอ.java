// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ไทย.ภาษาจาวา;

import javax.swing.*;

public final class หน้าจอ {
    private หน้าจอ() {}
    public static void ไว้ทีหลัง(Runnable การกระทํา) { SwingUtilities.invokeLater(การกระทํา); }
    /** Swing 이벤트 กระบวนการ_ค่า_รายการ 가닥에서 호출한다. */
    public static JFrame หน้าต่าง(String หน้าต่าง_กรรมสิทธิ์, JComponent เนื้อหา_ค่า, int ความกว้าง, int ความสูง) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("หน้าจอ.ไว้ทีหลัง 안에서 창을 만드세요");
        JFrame หน้าต่าง = new JFrame(หน้าต่าง_กรรมสิทธิ์);
        หน้าต่าง.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        หน้าต่าง.setContentPane(เนื้อหา_ค่า);
        หน้าต่าง.setSize(ความกว้าง, ความสูง);
        หน้าต่าง.setLocationByPlatform(true);
        หน้าต่าง.setVisible(true);
        return หน้าต่าง;
    }
}
