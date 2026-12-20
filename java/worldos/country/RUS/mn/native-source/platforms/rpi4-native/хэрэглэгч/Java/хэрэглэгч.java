// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Java Хэрэгслүүд 전용 SVC Холбох. 기존 x86 Хэрэгслүүд 원문을 함께 빌드한다. */
public final class хэрэглэгч {
    public static native int 파일서술자열기(int[] Нэр, int Тохиргоо);
    public static native int 파일한바이트읽기(int 서술자);
    public static native int 파일한바이트쓰기(int 서술자, int утга);
    public static native int 파일서술자닫기(int 서술자);
    public static native int 파일읽기(int[] Нэр, int[] өгөгдөл);
    public static native int бичих_файл(int[] Нэр, int[] өгөгдөл, int урт_утга);
    public static native int Бичих(String Бичвэр);
    public static native int бичих_тэмдэгт_утга(int утга);
    public static native int 인수개수();
    public static native String 인수(int индекс);
    public static native int 도구번호();
    public static native int 화면연결(int Үйлдэл, int индекс, int 가, int 나, int 다, int 라);
    public static native int 화면글(int индекс, int[] Бичвэр, int урт_утга);
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int урсгал_хяналт(int Үйлдэл, int 서술자, int утга);
    public static native int холбох_урсгал(int 서술자, int хаяг, int порт_утга);
    public static native int нээх_Сүлжээ(int порт_утга);
    public static native int илгээх_Сүлжээ(int 서술자, int хаяг, int порт_утга, int[] өгөгдөл, int урт_утга);
    public static native int 통신받기(int 서술자, int[] өгөгдөл, int урт_утга);
    public static native int Сүлжээ_порт(int 서술자);
    public static native int миллисекунд();
    public static native int 그림대기();
    public static native int тэгш_өнцөгт(int 가로, int 세로, int 폭, int өндөр, int өнгө);
}
