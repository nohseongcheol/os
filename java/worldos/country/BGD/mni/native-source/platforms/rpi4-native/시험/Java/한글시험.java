// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ;
import 한국어.자체.পরিং;
import 한국어.자체.দিক্সনারী;
import 한국어.자체.আউতপুত;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        আউতপুত.줄쓰기(문자.복호화(문자.부호화(인사))); আউতপুত.수쓰기(문자.코드포인트수("한글😀"));
        ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ.쓰기("한글자료.txt", 인사); আউতপুত.줄쓰기(ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ.읽기("한글자료.txt"));
        পরিং 이름들 = new পরিং(); 이름들.더하기("가람"); 이름들.더하기("누리"); আউতপুত.줄쓰기(이름들.읽기(1));
        দিক্সনারী 뜻 = new দিক্সনারী(); 뜻.넣기("가람", "강"); System.gc(); আউতপুত.줄쓰기(뜻.찾기("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { আউতপুত.줄쓰기("UTF-8 ꯑꯔꯥꯟꯕ 거부"); }
        আউতপুত.줄쓰기("한국어 লাইব্রেরী 완료");
    }
}
