// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Java Warktüüch 전용 SVC Verbinnen. 기존 x86 Warktüüch 원문을 함께 빌드한다. */
public final class 사용자 {
    public static native int 파일서술자열기(int[] Naam, int Instellens);
    public static native int 파일한바이트읽기(int 서술자);
    public static native int 파일한바이트쓰기(int 서술자, int Wert);
    public static native int 파일서술자닫기(int 서술자);
    public static native int 파일읽기(int[] Naam, int[] 자료);
    public static native int 파일쓰기(int[] Naam, int[] 자료, int Längd);
    public static native int Schrieven(String Text);
    public static native int 문자쓰기(int Wert);
    public static native int 인수개수();
    public static native String Argumenten(int 번호);
    public static native int 도구번호();
    public static native int 화면연결(int Akschoon, int 번호, int 가, int 나, int 다, int 라);
    public static native int 화면글(int 번호, int[] Text, int Längd);
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int 흐름제어(int Akschoon, int 서술자, int Wert);
    public static native int 흐름연결(int 서술자, int 주소, int 창구);
    public static native int 통신열기(int 창구);
    public static native int 통신보내기(int 서술자, int 주소, int 창구, int[] 자료, int Längd);
    public static native int 통신받기(int 서술자, int[] 자료, int Längd);
    public static native int 통신창구(int 서술자);
    public static native int Millisekunnen();
    public static native int 그림대기();
    public static native int 사각형(int 가로, int 세로, int 폭, int Höögd, int Klöör);
}
