// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] 인수) throws Exception {
        int summa = 0;
        int numerus = 1;
        while (numerus <= 10) {
            summa = summa + numerus;
            numerus = numerus + 1;
        }
        한국어.자체.출력.수쓰기(summa);
        한국어.자체.tabularium_informaticum.쓰기("aot.txt", "한글 AOT tabularium_informaticum 😀");
        한국어.자체.출력.줄쓰기(한국어.자체.tabularium_informaticum.읽기("aot.txt"));
    }
}
