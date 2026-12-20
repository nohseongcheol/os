// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Български.자체;

/** 한국어로 декларация·던지기·잡기를 할 수 있는 숫자형식예외. */
public class 숫자형식예외 extends невалиден_аргумент_изключение {
    public 숫자형식예외() { super(); }
    public 숫자형식예외(String Описание) { super(Описание); }
    public String Описание() { return getMessage(); }
}
