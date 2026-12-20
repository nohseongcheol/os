// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 JVM이 연결하는 고정 ABI. JNI 또는 임의의 native მეთოდი_მნიშვნელობა 로더가 아니다. */
public final class ბირთვი_მნიშვნელობა {
    private ბირთვი_მნიშვნელობა() {}
    public static native int მილიწამი();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int მართკუთხედი(int 가로, int ვერტიკალური_პოზიცია, int 폭, int სიმაღლე, int ფერი);
}
