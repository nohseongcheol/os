// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Berkas;
import 한국어.자체.Daftar;
import 한국어.자체.사전;
import 한국어.자체.출력;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        출력.줄쓰기(문자.복호화(문자.부호화(인사))); 출력.수쓰기(문자.코드포인트수("한글😀"));
        Berkas.쓰기("한글자료.txt", 인사); 출력.줄쓰기(Berkas.읽기("한글자료.txt"));
        Daftar 이름들 = new Daftar(); 이름들.tambah("가람"); 이름들.tambah("누리"); 출력.줄쓰기(이름들.읽기(1));
        사전 뜻 = new 사전(); 뜻.넣기("가람", "강"); System.gc(); 출력.줄쓰기(뜻.Nggoleki("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { 출력.줄쓰기("UTF-8 Masalah 거부"); }
        출력.줄쓰기("한국어 Pustaka 완료");
    }
}
