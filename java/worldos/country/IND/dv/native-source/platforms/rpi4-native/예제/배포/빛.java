// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] 인수) throws Exception {
        int 합 = 0;
        int އަދަދު = 1;
        while (އަދަދު <= 10) {
            합 = 합 + އަދަދު;
            އަދަދު = އަދަދު + 1;
        }
        한국어.자체.출력.수쓰기(합);
        한국어.자체.ފައިލު.쓰기("aot.txt", "한글 AOT ފައިލު 😀");
        한국어.자체.출력.줄쓰기(한국어.자체.ފައިލު.읽기("aot.txt"));
    }
}
