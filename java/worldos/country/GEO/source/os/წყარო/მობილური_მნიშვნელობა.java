// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** x86 명령과 물리 მისამართი 접근만 담당하는 컴파일러의 제한된 native მიჯნა. */
public final class მობილური_მნიშვნელობა {
    public static native int ფაილი_მეხსიერება();
    public static native int 자바파일묶음();
    public static native int 자바파일묶음크기();
    public static native int 입출력바이트읽기(int ინდექსი);
    public static native void 입출력바이트쓰기(int ინდექსი, int მნიშვნელობა);
    public static native int 기억읽기(int მისამართი);
    public static native void ჩაწერა_მეხსიერება(int მისამართი, int მნიშვნელობა);
    public static native int 부팅표식();
    public static native int 부팅정보();
    public static native int მასივი_გამოყენება();
    public static native void 잠시양보();
    public static native void 정지();
    public static native void 시험종료(int მნიშვნელობა);
    public static native int 입출력정수읽기(int ინდექსი);
    public static native void 입출력정수쓰기(int ინდექსი, int მნიშვნელობა);
    public static native void 입출력짧은수쓰기(int ინდექსი, int მნიშვნელობა);
    public static native int 입출력짧은수읽기(int ინდექსი);
    public static native void მომზადება_მომხმარებელი_აპი();
    public static native void მომხმარებელი_გასუფთავება_სარჩევი();
    public static native int სერია_მომხმარებელი_აპი(int შენატანი_მისამართი, int 스택주소);
    public static native int მილიწამი();
    public static native int 사용자남은밀리초();
    public static native int 실행묶음();
    public static native int 실행묶음크기();
    public static native int ქსელი_მეხსიერება();
}
