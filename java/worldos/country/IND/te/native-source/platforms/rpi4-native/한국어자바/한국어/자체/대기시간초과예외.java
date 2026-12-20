// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 ప్రకటన·던지기·잡기를 할 수 있는 대기시간초과예외. */
public class 대기시간초과예외 extends మూ_ఫ_మినహాయింపు {
    public 대기시간초과예외() { super(); }
    public 대기시간초과예외(String వివరణ) { super(వివరణ); }
    public String వివరణ() { return getMessage(); }
}
