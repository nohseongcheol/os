// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Ficheru;
import 한국어.자체.llista;
import 한국어.자체.Diccionariu;
import 한국어.자체.Salida;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        Salida.줄쓰기(문자.복호화(문자.부호화(인사))); Salida.수쓰기(문자.코드포인트수("한글😀"));
        Ficheru.Escritura("한글자료.txt", 인사); Salida.줄쓰기(Ficheru.Llectura("한글자료.txt"));
        llista 이름들 = new llista(); 이름들.더하기("가람"); 이름들.더하기("누리"); Salida.줄쓰기(이름들.Llectura(1));
        Diccionariu significáu = new Diccionariu(); significáu.넣기("가람", "강"); System.gc(); Salida.줄쓰기(significáu.찾기("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { Salida.줄쓰기("UTF-8 Fallu Refugar"); }
        Salida.줄쓰기("한국어 Biblioteca 완료");
    }
}
