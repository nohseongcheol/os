// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Български.자체;

/** 한국어로 декларация·던지기·잡기를 할 수 있는 адрес_Търсене_изключение. */
public class адрес_Търсене_изключение extends В_И_изключение {
    public адрес_Търсене_изключение() { super(); }
    public адрес_Търсене_изключение(String Описание) { super(Описание); }
    public String Описание() { return getMessage(); }
}
