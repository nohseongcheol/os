// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.čálamearka;
import 한국어.자체.Fiila;
import 한국어.자체.목록;
import 한국어.자체.사전;
import 한국어.자체.출력;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        출력.줄쓰기(čálamearka.복호화(čálamearka.부호화(인사))); 출력.수쓰기(čálamearka.코드포인트수("한글😀"));
        Fiila.Čále("한글자료.txt", 인사); 출력.줄쓰기(Fiila.Loga("한글자료.txt"));
        목록 이름들 = new 목록(); 이름들.더하기("가람"); 이름들.더하기("누리"); 출력.줄쓰기(이름들.Loga(1));
        사전 뜻 = new 사전(); 뜻.넣기("가람", "강"); System.gc(); 출력.줄쓰기(뜻.찾기("가람"));
        try { čálamearka.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { 출력.줄쓰기("UTF-8 Meattáhus 거부"); }
        출력.줄쓰기("한국어 라이브러리 완료");
    }
}
