// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.asekkil;
import 한국어.자체.Afaylu;
import 한국어.자체.Tabdart;
import 한국어.자체.Amawal;
import 한국어.자체.tuffɣa;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        tuffɣa.줄쓰기(asekkil.복호화(asekkil.부호화(인사))); tuffɣa.수쓰기(asekkil.코드포인트수("한글😀"));
        Afaylu.쓰기("한글자료.txt", 인사); tuffɣa.줄쓰기(Afaylu.읽기("한글자료.txt"));
        Tabdart 이름들 = new Tabdart(); 이름들.timerna("가람"); 이름들.timerna("누리"); tuffɣa.줄쓰기(이름들.읽기(1));
        Amawal 뜻 = new Amawal(); 뜻.넣기("가람", "강"); System.gc(); tuffɣa.줄쓰기(뜻.Nadi("가람"));
        try { asekkil.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { tuffɣa.줄쓰기("UTF-8 Agul Agi"); }
        tuffɣa.줄쓰기("한국어 Tamkarḍit 완료");
    }
}
