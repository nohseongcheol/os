// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] 인수) throws Exception {
        int Soma = 0;
        int nùmaro = 1;
        while (nùmaro <= 10) {
            Soma = Soma + nùmaro;
            nùmaro = nùmaro + 1;
        }
        한국어.자체.출력.수쓰기(Soma);
        한국어.자체.File.쓰기("aot.txt", "한글 AOT File 😀");
        한국어.자체.출력.줄쓰기(한국어.자체.File.읽기("aot.txt"));
    }
}
