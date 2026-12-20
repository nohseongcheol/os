// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Java געצייג 전용 SVC 연결. 기존 x86 געצייג 원문을 함께 빌드한다. */
public final class 사용자 {
    public static native int 파일서술자열기(int[] נאָמען, int איינשטעלונגען);
    public static native int 파일한바이트읽기(int 서술자);
    public static native int 파일한바이트쓰기(int 서술자, int ווערט);
    public static native int 파일서술자닫기(int 서술자);
    public static native int 파일읽기(int[] נאָמען, int[] דאַטן);
    public static native int 파일쓰기(int[] נאָמען, int[] דאַטן, int לענג);
    public static native int 쓰기(String טעקסט);
    public static native int 문자쓰기(int ווערט);
    public static native int 인수개수();
    public static native String 인수(int 번호);
    public static native int 도구번호();
    public static native int 화면연결(int אַקציע, int 번호, int 가, int 나, int 다, int 라);
    public static native int 화면글(int 번호, int[] טעקסט, int לענג);
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int 흐름제어(int אַקציע, int 서술자, int ווערט);
    public static native int 흐름연결(int 서술자, int 주소, int 창구);
    public static native int 통신열기(int 창구);
    public static native int 통신보내기(int 서술자, int 주소, int 창구, int[] דאַטן, int לענג);
    public static native int 통신받기(int 서술자, int[] דאַטן, int לענג);
    public static native int 통신창구(int 서술자);
    public static native int 밀리초();
    public static native int 그림대기();
    public static native int גראָדעק(int 가로, int 세로, int 폭, int הייך, int קאליר);
}
