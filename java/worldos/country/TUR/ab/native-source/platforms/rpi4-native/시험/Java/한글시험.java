// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.문자;
import 한국어.자체.Афаил;
import 한국어.자체.Асиа;
import 한국어.자체.Ажәар;
import 한국어.자체.Аҭыгара;
public class 한글시험 {
    public static void main(String[] a) throws Exception {
        String 인사 = "안녕하세요 · 日本語 · العربية · 😀";
        Аҭыгара.줄쓰기(문자.복호화(문자.부호화(인사))); Аҭыгара.수쓰기(문자.코드포인트수("한글😀"));
        Афаил.쓰기("한글자료.txt", 인사); Аҭыгара.줄쓰기(Афаил.읽기("한글자료.txt"));
        Асиа 이름들 = new Асиа(); 이름들.더하기("가람"); 이름들.더하기("누리"); Аҭыгара.줄쓰기(이름들.읽기(1));
        Ажәар 뜻 = new Ажәар(); 뜻.넣기("가람", "강"); System.gc(); Аҭыгара.줄쓰기(뜻.Аԥшаара("가람"));
        try { 문자.복호화(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { Аҭыгара.줄쓰기("UTF-8 Агха Мап_ацәктәуп"); }
        Аҭыгара.줄쓰기("한국어 Абиблиотека 완료");
    }
}
