// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] Argumenty) throws Exception {
        int SUM_VALUE = 0;
        int číslo = 1;
        while (číslo <= 10) {
            SUM_VALUE = SUM_VALUE + číslo;
            číslo = číslo + 1;
        }
        Slovenský.vlastné.Výstup.수쓰기(SUM_VALUE);
        Slovenský.vlastné.Súbor.Zápis("aot.txt", "한글 AOT Súbor 😀");
        Slovenský.vlastné.Výstup.zapísať_linka(Slovenský.vlastné.Súbor.Čítanie("aot.txt"));
    }
}
