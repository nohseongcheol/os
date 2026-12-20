// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.ພາສາຈາວາ;

import javax.swing.*;

public final class ຫນ້າຈໍ {
    private ຫນ້າຈໍ() {}
    public static void 나중에(Runnable ຄໍາສັ່ງ) { SwingUtilities.invokeLater(ຄໍາສັ່ງ); }
    /** Swing 이벤트 ຂະ_ບວນ_ການ_ຄ່າ_ເຂົ້າໃນ 가닥에서 호출한다. */
    public static JFrame ວິນໂດ(String ວິນໂດ_ຊື່, JComponent ເນື້ອໃນ_ຄ່າ_cb0f2404, int ຄວາມກວ້າງ, int ຄວາມສຸງ) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("ຫນ້າຈໍ.나중에 안에서 창을 만드세요");
        JFrame ວິນໂດ = new JFrame(ວິນໂດ_ຊື່);
        ວິນໂດ.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        ວິນໂດ.setContentPane(ເນື້ອໃນ_ຄ່າ_cb0f2404);
        ວິນໂດ.setSize(ຄວາມກວ້າງ, ຄວາມສຸງ);
        ວິນໂດ.setLocationByPlatform(true);
        ວິນໂດ.setVisible(true);
        return ວິນໂດ;
    }
}
