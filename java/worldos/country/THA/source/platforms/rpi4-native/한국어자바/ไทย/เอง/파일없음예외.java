// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ไทย.เอง;

/** 한국어로 การประกาศ·던지기·잡기를 할 หมายเลข 있는 파일없음예외. */
public class 파일없음예외 extends รับเข้า_ส่งออก_ข้อยกเว้น {
    public 파일없음예외() { super(); }
    public 파일없음예외(String คําอธิบาย) { super(คําอธิบาย); }
    public String คําอธิบาย() { return getMessage(); }
}
