// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package አማርኛ.ጃቫ;

import javax.swing.*;

public final class እስክሪን {
    private እስክሪን() {}
    public static void በኋላ(Runnable ተግባር) { SwingUtilities.invokeLater(ተግባር); }
    /** Swing 이벤트 ሂደት_እሴት_ምዝግብ 가닥에서 호출한다. */
    public static JFrame መስኮት(String መስኮት_ርዕስ, JComponent ይዘት_እሴት, int ስፋት, int ቁመት) {
        if (!SwingUtilities.isEventDispatchThread())
            throw new IllegalStateException("እስክሪን.በኋላ 안에서 창을 만드세요");
        JFrame መስኮት = new JFrame(መስኮት_ርዕስ);
        መስኮት.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        መስኮት.setContentPane(ይዘት_እሴት);
        መስኮት.setSize(ስፋት, ቁመት);
        መስኮት.setLocationByPlatform(true);
        መስኮት.setVisible(true);
        return መስኮት;
    }
}
