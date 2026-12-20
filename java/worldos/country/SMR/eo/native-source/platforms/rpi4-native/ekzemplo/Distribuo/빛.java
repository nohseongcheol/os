// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] Argumentoj) throws Exception {
        int Sumo = 0;
        int nombro = 1;
        while (nombro <= 10) {
            Sumo = Sumo + nombro;
            nombro = nombro + 1;
        }
        한국어.자체.Eligo.수쓰기(Sumo);
        한국어.자체.Dosiero.Skribo("aot.txt", "한글 AOT Dosiero 😀");
        한국어.자체.Eligo.줄쓰기(한국어.자체.Dosiero.Lego("aot.txt"));
    }
}
