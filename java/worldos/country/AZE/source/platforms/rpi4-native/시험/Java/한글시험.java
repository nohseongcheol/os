// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.FAYL;
import 한국어.자체.daxiletmə_Siyahı;
import 한국어.자체.lüğət;
import 한국어.자체.çıxış;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        çıxış.yazmaq_xətt(문자.şifr_açmaq_verilənlər(문자.부호화(인사))); çıxış.수쓰기(문자.simvol_kodu_COUNT("한글😀"));
        FAYL.Yazma("한글자료.txt", 인사); çıxış.yazmaq_xətt(FAYL.Oxuma("한글자료.txt"));
        daxiletmə_Siyahı 이름들 = new daxiletmə_Siyahı(); 이름들.qalın_üstəgəl_işarəsi("가람"); 이름들.qalın_üstəgəl_işarəsi("누리"); çıxış.yazmaq_xətt(이름들.Oxuma(1));
        lüğət anlam = new lüğət(); anlam.넣기("가람", "강"); System.gc(); çıxış.yazmaq_xətt(anlam.FIND_daxiletmə("가람"));
        try { 문자.şifr_açmaq_verilənlər(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { çıxış.yazmaq_xətt("UTF-8 XƏTA 거부"); }
        çıxış.yazmaq_xətt("한국어 kitabxana 완료");
    }
}
