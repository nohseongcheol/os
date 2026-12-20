// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Македонски.자체;

/** 한국어로 декларација·던지기·잡기를 할 수 있는 почекај_TIMEOUT_исклучок. */
public class почекај_TIMEOUT_исклучок extends В_И_исклучок {
    public почекај_TIMEOUT_исклучок() { super(); }
    public почекај_TIMEOUT_исклучок(String Опис) { super(Опис); }
    public String Опис() { return getMessage(); }
}
