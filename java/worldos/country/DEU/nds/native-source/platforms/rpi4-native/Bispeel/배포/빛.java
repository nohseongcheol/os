// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] Argumenten) throws Exception {
        int 합 = 0;
        int Nummer = 1;
        while (Nummer <= 10) {
            합 = 합 + Nummer;
            Nummer = Nummer + 1;
        }
        한국어.자체.Utgaav.수쓰기(합);
        한국어.자체.Datei.Schrieven("aot.txt", "한글 AOT Datei 😀");
        한국어.자체.Utgaav.줄쓰기(한국어.자체.Datei.Lesen("aot.txt"));
    }
}
