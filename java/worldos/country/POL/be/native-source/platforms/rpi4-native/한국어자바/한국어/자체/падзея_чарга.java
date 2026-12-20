// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 экран Падзея 큐에 실행할 일을 맡긴다. */
public final class падзея_чарга {
    private падзея_чарга() {}
    public static native void 나중에실행(실행할일 задача_дзеянне);
    public static native boolean 사건처리중인가();
}
