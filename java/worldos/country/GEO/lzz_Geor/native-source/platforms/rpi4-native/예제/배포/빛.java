// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] 인수) throws Exception {
        int 합 = 0;
        int კორეცხალა = 1;
        while (კორეცხალა <= 10) {
            합 = 합 + კორეცხალა;
            კორეცხალა = კორეცხალა + 1;
        }
        한국어.자체.출력.수쓰기(합);
        한국어.자체.파일.쓰기("aot.txt", "한글 AOT 파일 😀");
        한국어.자체.출력.줄쓰기(한국어.자체.파일.읽기("aot.txt"));
    }
}
