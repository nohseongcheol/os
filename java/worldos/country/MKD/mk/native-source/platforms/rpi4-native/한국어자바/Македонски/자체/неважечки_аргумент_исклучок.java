// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Македонски.자체;

/** 한국어로 декларација·던지기·잡기를 할 수 있는 неважечки_аргумент_исклучок. */
public class неважечки_аргумент_исклучок extends java.lang.IllegalArgumentException {
    public неважечки_аргумент_исклучок() { super(); }
    public неважечки_аргумент_исклучок(String Опис) { super(Опис); }
    public String Опис() { return getMessage(); }
}
