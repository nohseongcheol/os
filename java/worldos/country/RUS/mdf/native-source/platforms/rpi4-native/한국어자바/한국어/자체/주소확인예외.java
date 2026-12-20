// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 주소확인예외. */
public class 주소확인예외 extends 입출력예외 {
    public 주소확인예외() { super(); }
    public 주소확인예외(String Сембе_ширде_няфтема_и_азондома) { super(Сембе_ширде_няфтема_и_азондома); }
    public String Сембе_ширде_няфтема_и_азондома() { return getMessage(); }
}
