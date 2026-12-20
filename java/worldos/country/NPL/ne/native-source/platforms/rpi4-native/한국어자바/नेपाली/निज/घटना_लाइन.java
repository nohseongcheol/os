// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package नेपाली.निज;
/** निज पर्दा घटना 큐에 실행할 일을 맡긴다. */
public final class घटना_लाइन {
    private घटना_लाइन() {}
    public static native void 나중에실행(실행할일 कार्य_कार्य);
    public static native boolean 사건처리중인가();
}
