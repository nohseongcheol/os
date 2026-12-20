// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] Argumentos) throws Exception {
        int 합 = 0;
        int numero = 1;
        while (numero <= 10) {
            합 = 합 + numero;
            numero = numero + 1;
        }
        한국어.자체.Exito.수쓰기(합);
        한국어.자체.File.Scribe("aot.txt", "한글 AOT File 😀");
        한국어.자체.Exito.줄쓰기(한국어.자체.File.Lege("aot.txt"));
    }
}
