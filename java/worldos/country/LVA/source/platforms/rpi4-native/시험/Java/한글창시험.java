// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Latviešu.savs.Logs;
import Latviešu.savs.logrīks;
import Latviešu.savs.*;

public class 한글창시험 implements 실행할일, 동작받이 {
    Logs ekrāns;
    Etiķete fails_Lasi_mani_eb81d7d9;
    teksta_lauks Ievade;
    public void Izpildīt() {
        검사.참인지(notikums_rinda.사건처리중인가(), "Latviešu ekrāns 작업 큐");
        ekrāns = new Logs("Latviešu bibliotēka Logs", 400, 280);
        fails_Lasi_mani_eb81d7d9 = logrīks.tags_VALUE("한글로 Java 코딩", 20, 20, 340, 30);
        Ievade = logrīks.teksta_lauks("Nosaukums", 20, 65, 340, 30);
        ekrāns.Pievienot_elements(fails_Lasi_mani_eb81d7d9);
        ekrāns.Pievienot_elements(Ievade);
        ekrāns.Pievienot_elements(logrīks.Pogas("인사하기", 20, 110, 180, 32, this));
        ekrāns.rādīt_logs();
        Izvade.rakstīšana_līnija("KOREAN SWING READY");
    }
    public void saņemt_darbība(darbība_informēšana Notikums) {
        검사.참인지(notikums_rinda.사건처리중인가(), "Latviešu Darbība 되부름");
        검사.참인지(Notikums.INDEX() == 1001 && Notikums.notikuma_avots() instanceof Pogas, "Latviešu Notikums 객체와 출처");
        검사.참인지(!((Object)Notikums.notikuma_avots() instanceof javax.swing.JButton), "표준 단추와 독립된 formāts_VALUE");
        검사.참인지(!((Object)Notikums instanceof java.awt.event.ActionEvent), "표준 사건과 독립된 formāts_VALUE");
        fails_Lasi_mani_eb81d7d9.rakstīšana_SMS("안녕하세요 " + Ievade.글읽기());
        Izvade.rakstīšana_līnija("KOREAN SWING CLICK " + Ievade.글읽기());
    }
    public static void main(String[] Parametri) {
        notikums_rinda.나중에실행(new 한글창시험());
    }
}
