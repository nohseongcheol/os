// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 JVM과 커널의 Fenestro 관리 기능에 직접 연결되는 Fenestro. */
public final class Fenestro extends 화면구성요소 {
    public Fenestro(String 제목, int 폭, int alteco) {
        throw new 상태예외("자체 JVM의 한국어 Fenestro 생성 기능이 필요합니다.");
    }
    public native void 담기(화면구성요소 Elemento);
    public native void 보이기();
    public native void Fermu();
    public native boolean 보이는가();
}
