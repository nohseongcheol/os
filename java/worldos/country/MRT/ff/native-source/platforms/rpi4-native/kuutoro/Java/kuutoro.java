// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Java Kuuruɗum 전용 SVC seŋaade. 기존 x86 Kuuruɗum 원문을 함께 빌드한다. */
public final class kuutoro {
    public static native int 파일서술자열기(int[] innde, int Dartinde);
    public static native int 파일한바이트읽기(int 서술자);
    public static native int 파일한바이트쓰기(int 서술자, int njaru);
    public static native int 파일서술자닫기(int 서술자);
    public static native int 파일읽기(int[] innde, int[] keɓe);
    public static native int winndude_fiilde(int[] innde, int[] keɓe, int njuuteendi_njaru);
    public static native int winndude(String binndi);
    public static native int winndude_alkulal_njaru(int njaru);
    public static native int 인수개수();
    public static native String 인수(int joopirdu);
    public static native int 도구번호();
    public static native int 화면연결(int gollal, int joopirdu, int 가, int 나, int 다, int 라);
    public static native int 화면글(int joopirdu, int[] binndi, int njuuteendi_njaru);
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int waraango_yuurnitorde(int gollal, int 서술자, int njaru);
    public static native int seŋaade_waraango(int 서술자, int ñiiɓirde, int poor_njaru);
    public static native int udditde_laylaytol(int poor_njaru);
    public static native int neldude_laylaytol(int 서술자, int ñiiɓirde, int poor_njaru, int[] keɓe, int njuuteendi_njaru);
    public static native int 통신받기(int 서술자, int[] keɓe, int njuuteendi_njaru);
    public static native int laylaytol_poor(int 서술자);
    public static native int 밀리초();
    public static native int 그림대기();
    public static native int 사각형(int 가로, int 세로, int 폭, int 높이, int bagol);
}
