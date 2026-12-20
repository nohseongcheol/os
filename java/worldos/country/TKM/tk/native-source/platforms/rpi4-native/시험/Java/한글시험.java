// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Faýl;
import 한국어.자체.girizmeklik_Sanaw;
import 한국어.자체.sözlük;
import 한국어.자체.출력;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        출력.ýaz_setir(문자.koddan_aç_maglumat(문자.부호화(인사))); 출력.수쓰기(문자.코드포인트수("한글😀"));
        Faýl.Ýaz("한글자료.txt", 인사); 출력.ýaz_setir(Faýl.Oka("한글자료.txt"));
        girizmeklik_Sanaw 이름들 = new girizmeklik_Sanaw(); 이름들.goşmak("가람"); 이름들.goşmak("누리"); 출력.ýaz_setir(이름들.Oka(1));
        sözlük 뜻 = new sözlük(); 뜻.넣기("가람", "강"); System.gc(); 출력.ýaz_setir(뜻.tap_girizmeklik("가람"));
        try { 문자.koddan_aç_maglumat(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { 출력.ýaz_setir("UTF-8 Hata 거부"); }
        출력.ýaz_setir("한국어 Kitaphana 완료");
    }
}
