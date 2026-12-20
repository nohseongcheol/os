// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Fayl;
import 한국어.자체.kiritish_Ro_yxat;
import 한국어.자체.lug_at;
import 한국어.자체.출력;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        출력.yozmoq_satr(문자.shifrsizlantirish_ma_lumotlar(문자.부호화(인사))); 출력.수쓰기(문자.belgi_kodi_COUNT("한글😀"));
        Fayl.Yozish("한글자료.txt", 인사); 출력.yozmoq_satr(Fayl.Oʻqish("한글자료.txt"));
        kiritish_Ro_yxat 이름들 = new kiritish_Ro_yxat(); 이름들.qoʻshuv("가람"); 이름들.qoʻshuv("누리"); 출력.yozmoq_satr(이름들.Oʻqish(1));
        lug_at maʼno = new lug_at(); maʼno.넣기("가람", "강"); System.gc(); 출력.yozmoq_satr(maʼno.FIND_kiritish("가람"));
        try { 문자.shifrsizlantirish_ma_lumotlar(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { 출력.yozmoq_satr("UTF-8 Xato 거부"); }
        출력.yozmoq_satr("한국어 kutubxona 완료");
    }
}
