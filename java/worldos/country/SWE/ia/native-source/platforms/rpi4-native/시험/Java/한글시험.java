// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.File;
import 한국어.자체.목록;
import 한국어.자체.사전;
import 한국어.자체.Exito;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        Exito.줄쓰기(문자.복호화(문자.부호화(인사))); Exito.수쓰기(문자.코드포인트수("한글😀"));
        File.Scribe("한글자료.txt", 인사); Exito.줄쓰기(File.Lege("한글자료.txt"));
        목록 이름들 = new 목록(); 이름들.plus("가람"); 이름들.plus("누리"); Exito.줄쓰기(이름들.Lege(1));
        사전 뜻 = new 사전(); 뜻.넣기("가람", "강"); System.gc(); Exito.줄쓰기(뜻.Cercar("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { Exito.줄쓰기("UTF-8 오류 거부"); }
        Exito.줄쓰기("한국어 라이브러리 완료");
    }
}
