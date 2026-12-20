// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] Argumentos) throws Exception {
        int Suma = 0;
        int 수 = 1;
        while (수 <= 10) {
            Suma = Suma + 수;
            수 = 수 + 1;
        }
        한국어.자체.salida.수쓰기(Suma);
        한국어.자체.Fichero.쓰기("aot.txt", "한글 AOT Fichero 😀");
        한국어.자체.salida.줄쓰기(한국어.자체.Fichero.읽기("aot.txt"));
    }
}
