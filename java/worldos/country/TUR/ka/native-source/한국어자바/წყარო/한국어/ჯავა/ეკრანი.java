// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.ჯავა;

import javax.swing.*;

public final class ეკრანი {
    private ეკრანი() {}
    public static void მოგვიანებით(Runnable ქმედება) { SwingUtilities.invokeLater(ქმედება); }
    /** Swing 이벤트 პროცესი_მნიშვნელობა_შენატანი 가닥에서 호출한다. */
    public static JFrame ფანჯარა(String ფანჯარა_დასახელება, JComponent შიგთავსი_მნიშვნელობა, int სიგანე, int სიმაღლე) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("ეკრანი.მოგვიანებით 안에서 창을 만드세요");
        JFrame ფანჯარა = new JFrame(ფანჯარა_დასახელება);
        ფანჯარა.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ფანჯარა.setContentPane(შიგთავსი_მნიშვნელობა);
        ფანჯარა.setSize(სიგანე, სიმაღლე);
        ფანჯარა.setLocationByPlatform(true);
        ფანჯარა.setVisible(true);
        return ფანჯარა;
    }
}
