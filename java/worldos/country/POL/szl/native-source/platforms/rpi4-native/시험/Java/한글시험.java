// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Zbiōr;
import 한국어.자체.Wykoz;
import 한국어.자체.Słownik;
import 한국어.자체.Wychōd;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        Wychōd.줄쓰기(문자.복호화(문자.부호화(인사))); Wychōd.수쓰기(문자.코드포인트수("한글😀"));
        Zbiōr.쓰기("한글자료.txt", 인사); Wychōd.줄쓰기(Zbiōr.읽기("한글자료.txt"));
        Wykoz 이름들 = new Wykoz(); 이름들.더하기("가람"); 이름들.더하기("누리"); Wychōd.줄쓰기(이름들.읽기(1));
        Słownik 뜻 = new Słownik(); 뜻.넣기("가람", "강"); System.gc(); Wychōd.줄쓰기(뜻.찾기("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { Wychōd.줄쓰기("UTF-8 Feler 거부"); }
        Wychōd.줄쓰기("한국어 Bibliotyka 완료");
    }
}
