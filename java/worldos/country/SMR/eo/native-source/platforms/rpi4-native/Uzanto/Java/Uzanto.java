// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Java Iloj 전용 SVC Konekti. 기존 x86 Iloj 원문을 함께 빌드한다. */
public final class Uzanto {
    public static native int 파일서술자열기(int[] Nomo, int Agordoj);
    public static native int 파일한바이트읽기(int 서술자);
    public static native int 파일한바이트쓰기(int 서술자, int Valoro);
    public static native int 파일서술자닫기(int 서술자);
    public static native int 파일읽기(int[] Nomo, int[] datumo);
    public static native int 파일쓰기(int[] Nomo, int[] datumo, int longo);
    public static native int Skribo(String Teksto);
    public static native int 문자쓰기(int Valoro);
    public static native int 인수개수();
    public static native String Argumentoj(int indekso);
    public static native int 도구번호();
    public static native int 화면연결(int Ago, int indekso, int 가, int 나, int 다, int 라);
    public static native int 화면글(int indekso, int[] Teksto, int longo);
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int 흐름제어(int Ago, int 서술자, int Valoro);
    public static native int 흐름연결(int 서술자, int adreso, int 창구);
    public static native int 통신열기(int 창구);
    public static native int 통신보내기(int 서술자, int adreso, int 창구, int[] datumo, int longo);
    public static native int 통신받기(int 서술자, int[] datumo, int longo);
    public static native int 통신창구(int 서술자);
    public static native int milisekundo();
    public static native int 그림대기();
    public static native int ortangulo(int 가로, int 세로, int 폭, int alteco, int koloro);
}
