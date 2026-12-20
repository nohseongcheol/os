// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Datoteka;
import 한국어.자체.stavka_Lista;
import 한국어.자체.rečnik;
import 한국어.자체.izlaz;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        izlaz.줄쓰기(문자.dešifrovati_podaci(문자.kodirati(인사))); izlaz.수쓰기(문자.kôd_znaka_COUNT("한글😀"));
        Datoteka.쓰기("한글자료.txt", 인사); izlaz.줄쓰기(Datoteka.읽기("한글자료.txt"));
        stavka_Lista 이름들 = new stavka_Lista(); 이름들.crni_znak_plus("가람"); 이름들.crni_znak_plus("누리"); izlaz.줄쓰기(이름들.읽기(1));
        rečnik 뜻 = new rečnik(); 뜻.넣기("가람", "강"); System.gc(); izlaz.줄쓰기(뜻.FIND_stavka("가람"));
        try { 문자.dešifrovati_podaci(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { izlaz.줄쓰기("UTF-8 greška odbaciti_VALUE_e3ecc00b"); }
        izlaz.줄쓰기("한국어 biblioteka 완료");
    }
}
