// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Java Ferramientes 전용 SVC Coneutar. 기존 x86 Ferramientes 원문을 함께 빌드한다. */
public final class Usuariu {
    public static native int 파일서술자열기(int[] Nome, int Axustes);
    public static native int 파일한바이트읽기(int 서술자);
    public static native int 파일한바이트쓰기(int 서술자, int Valor);
    public static native int 파일서술자닫기(int 서술자);
    public static native int 파일읽기(int[] Nome, int[] 자료);
    public static native int 파일쓰기(int[] Nome, int[] 자료, int llonxitú);
    public static native int Escritura(String Testu);
    public static native int 문자쓰기(int Valor);
    public static native int 인수개수();
    public static native String Argumentu(int 번호);
    public static native int 도구번호();
    public static native int 화면연결(int Aición, int 번호, int 가, int 나, int 다, int 라);
    public static native int 화면글(int 번호, int[] Testu, int llonxitú);
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int 흐름제어(int Aición, int 서술자, int Valor);
    public static native int 흐름연결(int 서술자, int Señes, int 창구);
    public static native int 통신열기(int 창구);
    public static native int 통신보내기(int 서술자, int Señes, int 창구, int[] 자료, int llonxitú);
    public static native int 통신받기(int 서술자, int[] 자료, int llonxitú);
    public static native int 통신창구(int 서술자);
    public static native int milisegundu();
    public static native int 그림대기();
    public static native int rectángulu(int 가로, int 세로, int 폭, int altor, int color);
}
