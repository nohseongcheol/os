// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] 인수) throws Exception {
        int SUM_VALUE = 0;
        int aantal = 1;
        while (aantal <= 10) {
            SUM_VALUE = SUM_VALUE + aantal;
            aantal = aantal + 1;
        }
        한국어.자체.Afvoer.수쓰기(SUM_VALUE);
        한국어.자체.Lêer.Skryf("aot.txt", "한글 AOT Lêer 😀");
        한국어.자체.Afvoer.skryf_lyn(한국어.자체.Lêer.Lees("aot.txt"));
    }
}
