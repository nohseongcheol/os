// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Датотека;
import 한국어.자체.목록;
import 한국어.자체.Речник;
import 한국어.자체.Излаз;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        Излаз.줄쓰기(문자.복호화(문자.부호화(인사))); Излаз.수쓰기(문자.코드포인트수("한글😀"));
        Датотека.Пише("한글자료.txt", 인사); Излаз.줄쓰기(Датотека.Чита("한글자료.txt"));
        목록 이름들 = new 목록(); 이름들.црни_знак_плус("가람"); 이름들.црни_знак_плус("누리"); Излаз.줄쓰기(이름들.Чита(1));
        Речник 뜻 = new Речник(); 뜻.넣기("가람", "강"); System.gc(); Излаз.줄쓰기(뜻.Претрага("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { Излаз.줄쓰기("UTF-8 ГРЕШКА 거부"); }
        Излаз.줄쓰기("한국어 Библиотека 완료");
    }
}
