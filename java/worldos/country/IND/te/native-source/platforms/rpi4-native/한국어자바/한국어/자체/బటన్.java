// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 화면에서 చర్య 알림을 보내는 బటన్. */
public final class బటన్ extends 화면구성요소 {
    public బటన్(String పాఠ్యము, int 가로, int నిలువు_స్థాయి, int 폭, int ఎత్తు, 동작받이 받이) {
        throw new స్థితి_మినహాయింపు("자체 JVM의 한국어 బటన్ రూపొందించు 기능이 필요합니다.");
    }
    public native void 동작맡기기(동작받이 받이);
}
