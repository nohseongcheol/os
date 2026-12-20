// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Dosiero;
import 한국어.자체.listo;
import 한국어.자체.Vortaro;
import 한국어.자체.Eligo;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        Eligo.줄쓰기(문자.복호화(문자.부호화(인사))); Eligo.수쓰기(문자.코드포인트수("한글😀"));
        Dosiero.Skribo("한글자료.txt", 인사); Eligo.줄쓰기(Dosiero.Lego("한글자료.txt"));
        listo 이름들 = new listo(); 이름들.더하기("가람"); 이름들.더하기("누리"); Eligo.줄쓰기(이름들.Lego(1));
        Vortaro signifo = new Vortaro(); signifo.넣기("가람", "강"); System.gc(); Eligo.줄쓰기(signifo.찾기("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { Eligo.줄쓰기("UTF-8 eraro Malakcepti"); }
        Eligo.줄쓰기("한국어 Biblioteko 완료");
    }
}
