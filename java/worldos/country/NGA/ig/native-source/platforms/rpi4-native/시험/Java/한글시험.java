// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Faịlụ;
import 한국어.자체.ndebà_ndepụta;
import 한국어.자체.ọkọwa_okwu;
import 한국어.자체.출력;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        출력.dee_ahịrī(문자.tụghee_edenzizo_datà(문자.부호화(인사))); 출력.수쓰기(문자.코드포인트수("한글😀"));
        Faịlụ.Chekwaa_ozi("한글자료.txt", 인사); 출력.dee_ahịrī(Faịlụ.Wepụta_ọzi("한글자료.txt"));
        ndebà_ndepụta 이름들 = new ndebà_ndepụta(); 이름들.mgbakwunye("가람"); 이름들.mgbakwunye("누리"); 출력.dee_ahịrī(이름들.Wepụta_ọzi(1));
        ọkọwa_okwu 뜻 = new ọkọwa_okwu(); 뜻.넣기("가람", "강"); System.gc(); 출력.dee_ahịrī(뜻.chọta_ndebà("가람"));
        try { 문자.tụghee_edenzizo_datà(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { 출력.dee_ahịrī("UTF-8 mmejọ 거부"); }
        출력.dee_ahịrī("한국어 ọbaakwụkwọ 완료");
    }
}
