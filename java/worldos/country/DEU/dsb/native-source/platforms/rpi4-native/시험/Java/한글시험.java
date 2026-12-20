// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Dataja;
import 한국어.자체.Lisćina;
import 한국어.자체.Słownik;
import 한국어.자체.Wudaśe;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        Wudaśe.줄쓰기(문자.복호화(문자.부호화(인사))); Wudaśe.수쓰기(문자.코드포인트수("한글😀"));
        Dataja.쓰기("한글자료.txt", 인사); Wudaśe.줄쓰기(Dataja.읽기("한글자료.txt"));
        Lisćina 이름들 = new Lisćina(); 이름들.znamuško_plus("가람"); 이름들.znamuško_plus("누리"); Wudaśe.줄쓰기(이름들.읽기(1));
        Słownik wóznam = new Słownik(); wóznam.넣기("가람", "강"); System.gc(); Wudaśe.줄쓰기(wóznam.Pytaś("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { Wudaśe.줄쓰기("UTF-8 Zmólka Wótpokazaś"); }
        Wudaśe.줄쓰기("한국어 Biblioteka 완료");
    }
}
