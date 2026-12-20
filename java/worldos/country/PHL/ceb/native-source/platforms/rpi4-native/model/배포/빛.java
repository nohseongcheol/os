// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] 인수) throws Exception {
        int tingob = 0;
        int 수 = 1;
        while (수 <= 10) {
            tingob = tingob + 수;
            수 = 수 + 1;
        }
        한국어.자체.출력.수쓰기(tingob);
        한국어.자체.Payl.쓰기("aot.txt", "한글 AOT Payl 😀");
        한국어.자체.출력.줄쓰기(한국어.자체.Payl.읽기("aot.txt"));
    }
}
