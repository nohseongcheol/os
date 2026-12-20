// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 한국어 Ekran 구성요소를 만드는 편의 FUNCTION_VALUE. */
public final class vidžet {
    private vidžet() {}
    public static void 나중에실행(실행할일 obaveza_radnja) { događaj_red.나중에실행(obaveza_radnja); }
    public static oznaka oznaka_VALUE(String SMS, int 가로, int vertikala_pozicija, int 폭, int Visina) {
        return new oznaka(SMS, 가로, vertikala_pozicija, 폭, Visina);
    }
    public static taster taster(String SMS, int 가로, int vertikala_pozicija, int 폭, int Visina, 동작받이 받이) {
        return new taster(SMS, 가로, vertikala_pozicija, 폭, Visina, 받이);
    }
    public static tekstualno_polje tekstualno_polje(String SMS, int 가로, int vertikala_pozicija, int 폭, int Visina) {
        return new tekstualno_polje(SMS, 가로, vertikala_pozicija, 폭, Visina);
    }
}
