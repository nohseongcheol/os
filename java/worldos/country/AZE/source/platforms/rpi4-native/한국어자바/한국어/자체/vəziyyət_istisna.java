// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 bəyannamə·던지기·잡기를 할 수 있는 vəziyyət_istisna. */
public class vəziyyət_istisna extends java.lang.IllegalStateException {
    public vəziyyət_istisna() { super(); }
    public vəziyyət_istisna(String İzah) { super(İzah); }
    public String İzah() { return getMessage(); }
}
