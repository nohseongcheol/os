// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Latviešu.savs.paziņa;
import Latviešu.savs.실행인수;
import Latviešu.savs.datogramma_Kanāls;
import Latviešu.savs.문자;
import Latviešu.savs.Izvade;
import Latviešu.savs.검사;
import Latviešu.savs.ievades_straume;
import Latviešu.savs.ievadizvade_izņēmums;

public class TīklaPiemērs {
    public static void Palaist() throws ievadizvade_izņēmums {
        // viesot: python3 Rīki/예제되돌림.py --tcp-port 9000 --udp-port 9001
        paziņa Savienoties = paziņa.Atvērt("10.0.2.2", 문자.parsēt_vesels_skaitlis(실행인수.Teksts(0)));
        try {
            Savienoties.NOILGUMS(700);
            byte[] ziņa = 문자.kodēt("JAVA TCP Latviešu\n");
            Savienoties.Izvade().Rakstīt(ziņa);
            ievades_straume Ievade = Savienoties.Ievade();
            for (int numurs = 0; numurs < 문자.byte_COUNT(ziņa); numurs++) {
                검사.참인지(Ievade.Lasīt() == (ziņa[numurs] & 255), "TCP atbilde 불일치");
            }
        } finally { Savienoties.Aizvērt(); }
        datogramma_Kanāls dalībnieks = datogramma_Kanāls.Atvērt(0);
        try {
            dalībnieks.NOILGUMS(700);
            dalībnieks.sūtīt("10.0.2.2", 문자.parsēt_vesels_skaitlis(실행인수.Teksts(1)), "JAVA UDP Latviešu");
            검사.참인지(문자.같음(dalībnieks.saņemt(), "JAVA UDP Latviešu"), "UDP atbilde 불일치");
        } finally { dalībnieks.Aizvērt(); }
        Izvade.rakstīšana_līnija("JAVA datortīkls verificēt: TCP UDP Latviešu");
    }
}
