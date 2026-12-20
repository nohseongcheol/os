// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Fichièr;
import 한국어.자체.Lista;
import 한국어.자체.Diccionari;
import 한국어.자체.Sortida;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        Sortida.줄쓰기(문자.복호화(문자.부호화(인사))); Sortida.수쓰기(문자.코드포인트수("한글😀"));
        Fichièr.Escritura("한글자료.txt", 인사); Sortida.줄쓰기(Fichièr.Lectura("한글자료.txt"));
        Lista 이름들 = new Lista(); 이름들.더하기("가람"); 이름들.더하기("누리"); Sortida.줄쓰기(이름들.Lectura(1));
        Diccionari 뜻 = new Diccionari(); 뜻.넣기("가람", "강"); System.gc(); Sortida.줄쓰기(뜻.찾기("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { Sortida.줄쓰기("UTF-8 ERROR Refusar"); }
        Sortida.줄쓰기("한국어 Bibliotèca_partejada 완료");
    }
}
