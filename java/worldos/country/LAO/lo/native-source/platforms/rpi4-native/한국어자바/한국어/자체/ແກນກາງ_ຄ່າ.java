// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 JVM이 연결하는 고정 ABI. JNI 또는 임의의 native ວິ_ທີ_ຄ່າ 로더가 아니다. */
public final class ແກນກາງ_ຄ່າ {
    private ແກນກາງ_ຄ່າ() {}
    public static native int ມິນລີວິນາທີ();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int ຮູບສີ່ແຈສາກ(int 가로, int ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ, int 폭, int ຄວາມສຸງ, int ສີ);
}
