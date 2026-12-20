// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.prozor;
import 한국어.자체.vidžet;
import 한국어.자체.*;

public class 한글창시험 implements 실행할일, 동작받이 {
    prozor Ekran;
    oznaka 안내;
    tekstualno_polje 입력;
    public void Izvrši_obaveza() {
        검사.참인지(događaj_red.사건처리중인가(), "한국어 Ekran 작업 큐");
        Ekran = new prozor("한국어 biblioteka prozor", 400, 280);
        안내 = vidžet.oznaka_VALUE("한글로 Java 코딩", 20, 20, 340, 30);
        입력 = vidžet.tekstualno_polje("ime", 20, 65, 340, 30);
        Ekran.Dodaj_element(안내);
        Ekran.Dodaj_element(입력);
        Ekran.Dodaj_element(vidžet.taster("인사하기", 20, 110, 180, 32, this));
        Ekran.emisija_prozor();
        izlaz.줄쓰기("KOREAN SWING READY");
    }
    public void primiti_radnja(radnja_obaveštavanje događaj) {
        검사.참인지(događaj_red.사건처리중인가(), "한국어 radnja 되부름");
        검사.참인지(događaj.INDEX() == 1001 && događaj.izvor_događaja() instanceof taster, "한국어 događaj 객체와 출처");
        검사.참인지(!((Object)događaj.izvor_događaja() instanceof javax.swing.JButton), "표준 단추와 독립된 format_VALUE");
        검사.참인지(!((Object)događaj instanceof java.awt.event.ActionEvent), "표준 사건과 독립된 format_VALUE");
        안내.글쓰기("안녕하세요 " + 입력.글읽기());
        izlaz.줄쓰기("KOREAN SWING CLICK " + 입력.글읽기());
    }
    public static void main(String[] Argumenti) {
        događaj_red.나중에실행(new 한글창시험());
    }
}
