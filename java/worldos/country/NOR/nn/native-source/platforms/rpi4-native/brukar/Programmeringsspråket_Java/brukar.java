// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Programmeringsspråket_Java Verktøy 전용 SVC Kopla_til. 기존 x86 Verktøy 원문을 함께 빌드한다. */
public final class brukar {
    public static native int 파일서술자열기(int[] Namn, int Innstillingar);
    public static native int 파일한바이트읽기(int 서술자);
    public static native int 파일한바이트쓰기(int 서술자, int VALUE);
    public static native int 파일서술자닫기(int 서술자);
    public static native int 파일읽기(int[] Namn, int[] data);
    public static native int skrive_fil(int[] Namn, int[] data, int lengd_VALUE);
    public static native int Skriv(String Tekst);
    public static native int skrive_teikn_VALUE(int VALUE);
    public static native int 인수개수();
    public static native String Argument(int INDEX);
    public static native int 도구번호();
    public static native int 화면연결(int Handling, int INDEX, int 가, int 나, int 다, int 라);
    public static native int 화면글(int INDEX, int[] Tekst, int lengd_VALUE);
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int Stream_styring(int Handling, int 서술자, int VALUE);
    public static native int KOPLE_TIL_Stream(int 서술자, int ADDRESS, int port_VALUE);
    public static native int opne_Nettverk(int port_VALUE);
    public static native int sende_Nettverk(int 서술자, int ADDRESS, int port_VALUE, int[] data, int lengd_VALUE);
    public static native int 통신받기(int 서술자, int[] data, int lengd_VALUE);
    public static native int Nettverk_port(int 서술자);
    public static native int millisekund();
    public static native int 그림대기();
    public static native int rektangel(int 가로, int vertikalvising_plassere, int 폭, int høgd, int farge);
}
