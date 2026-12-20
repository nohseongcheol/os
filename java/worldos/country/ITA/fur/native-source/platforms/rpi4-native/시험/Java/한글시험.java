// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Figure;
import 한국어.자체.목록;
import 한국어.자체.사전;
import 한국어.자체.Jessude;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        Jessude.줄쓰기(문자.복호화(문자.부호화(인사))); Jessude.수쓰기(문자.코드포인트수("한글😀"));
        Figure.Scrivi("한글자료.txt", 인사); Jessude.줄쓰기(Figure.Lei("한글자료.txt"));
        목록 이름들 = new 목록(); 이름들.더하기("가람"); 이름들.더하기("누리"); Jessude.줄쓰기(이름들.Lei(1));
        사전 significât = new 사전(); significât.넣기("가람", "강"); System.gc(); Jessude.줄쓰기(significât.찾기("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { Jessude.줄쓰기("UTF-8 Erôr 거부"); }
        Jessude.줄쓰기("한국어 Librarie 완료");
    }
}
