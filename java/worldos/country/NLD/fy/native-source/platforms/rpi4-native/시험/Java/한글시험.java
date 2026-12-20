// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Bestân;
import 한국어.자체.List;
import 한국어.자체.Wurdboek;
import 한국어.자체.Utkomst;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        Utkomst.줄쓰기(문자.복호화(문자.부호화(인사))); Utkomst.수쓰기(문자.코드포인트수("한글😀"));
        Bestân.Skriuwe("한글자료.txt", 인사); Utkomst.줄쓰기(Bestân.Lêze("한글자료.txt"));
        List 이름들 = new List(); 이름들.더하기("가람"); 이름들.더하기("누리"); Utkomst.줄쓰기(이름들.Lêze(1));
        Wurdboek betsjutting = new Wurdboek(); betsjutting.넣기("가람", "강"); System.gc(); Utkomst.줄쓰기(betsjutting.찾기("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { Utkomst.줄쓰기("UTF-8 Flater Ofkarre"); }
        Utkomst.줄쓰기("한국어 Biblioteek 완료");
    }
}
