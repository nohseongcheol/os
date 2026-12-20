// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Java Абзорҳо 전용 SVC ПАЙВАСТ. 기존 x86 Абзорҳо 원문을 함께 빌드한다. */
public final class корбар {
    public static native int 파일서술자열기(int[] Ном, int Танзимот);
    public static native int 파일한바이트읽기(int 서술자);
    public static native int 파일한바이트쓰기(int 서술자, int қимат);
    public static native int 파일서술자닫기(int 서술자);
    public static native int 파일읽기(int[] Ном, int[] иттилоот);
    public static native int навиштан_файл(int[] Ном, int[] иттилоот, int дарозӣ_қимат);
    public static native int Навиштан(String Матн);
    public static native int навиштан_аломат_қимат(int қимат);
    public static native int 인수개수();
    public static native String 인수(int индекс);
    public static native int 도구번호();
    public static native int 화면연결(int Амал, int индекс, int 가, int 나, int 다, int 라);
    public static native int 화면글(int индекс, int[] Матн, int дарозӣ_қимат);
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int ҷараён_идоракунӣ(int Амал, int 서술자, int қимат);
    public static native int ПАЙВАСТ_ҷараён(int 서술자, int суроға, int порт_қимат);
    public static native int кушодан_Шабака(int порт_қимат);
    public static native int фиристодан_Шабака(int 서술자, int суроға, int порт_қимат, int[] иттилоот, int дарозӣ_қимат);
    public static native int 통신받기(int 서술자, int[] иттилоот, int дарозӣ_қимат);
    public static native int Шабака_порт(int 서술자);
    public static native int 밀리초();
    public static native int 그림대기();
    public static native int росткунҷа(int 가로, int 세로, int 폭, int баландӣ, int ранг);
}
