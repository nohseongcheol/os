// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package हिंदी.निज;

/** 검사(檢査): निष्पादित_करें_आदेश 예제와 시험에서 기대한 조건을 확인한다. */
public final class 검사 {
    private 검사() {}
    public static void 참인지(boolean शर्त, String कारण) {
        if (!शर्त) throw new अमान्य_तर्क_अपवाद(कारण);
    }
}
