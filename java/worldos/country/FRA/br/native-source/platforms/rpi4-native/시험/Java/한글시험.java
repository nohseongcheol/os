// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Restr;
import 한국어.자체.Roll;
import 한국어.자체.Geriadur;
import 한국어.자체.Ec_hankad;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        Ec_hankad.줄쓰기(문자.복호화(문자.부호화(인사))); Ec_hankad.수쓰기(문자.코드포인트수("한글😀"));
        Restr.Skrivañ("한글자료.txt", 인사); Ec_hankad.줄쓰기(Restr.Lenn("한글자료.txt"));
        Roll 이름들 = new Roll(); 이름들.mui("가람"); 이름들.mui("누리"); Ec_hankad.줄쓰기(이름들.Lenn(1));
        Geriadur ster = new Geriadur(); ster.넣기("가람", "강"); System.gc(); Ec_hankad.줄쓰기(ster.찾기("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { Ec_hankad.줄쓰기("UTF-8 Fazi Nac_hañ"); }
        Ec_hankad.줄쓰기("한국어 Levraoueg 완료");
    }
}
