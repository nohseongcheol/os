// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 sgàilean tachartas 큐에 실행할 일을 맡긴다. */
public final class tachartas_ciutha {
    private tachartas_ciutha() {}
    public static native void 나중에실행(실행할일 saothair_gnìomh);
    public static native boolean 사건처리중인가();
}
