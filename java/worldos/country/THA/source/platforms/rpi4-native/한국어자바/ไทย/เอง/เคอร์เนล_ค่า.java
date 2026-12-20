// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ไทย.เอง;
/** เอง JVM이 연결하는 고정 ABI. JNI 또는 임의의 native เมธอด_ค่า 로더가 아니다. */
public final class เคอร์เนล_ค่า {
    private เคอร์เนล_ค่า() {}
    public static native int มิลลิวินาที();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int สี่เหลี่ยมผืนผ้า(int 가로, int แนวตั้ง_ตําแหน่ง, int 폭, int ความสูง, int สี);
}
