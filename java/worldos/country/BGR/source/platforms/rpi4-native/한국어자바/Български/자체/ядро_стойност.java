// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Български.자체;
/** 자체 JVM이 연결하는 고정 ABI. JNI 또는 임의의 native метод_стойност 로더가 아니다. */
public final class ядро_стойност {
    private ядро_стойност() {}
    public static native int милисекунда();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int правоъгълник(int 가로, int вертикал_позиция, int 폭, int височина, int цвят);
}
