// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ไทย.เอง;

/** 한국어로 การประกาศ·던지기·잡기를 할 หมายเลข 있는 สถานะ_ข้อยกเว้น. */
public class สถานะ_ข้อยกเว้น extends java.lang.IllegalStateException {
    public สถานะ_ข้อยกเว้น() { super(); }
    public สถานะ_ข้อยกเว้น(String คําอธิบาย) { super(คําอธิบาย); }
    public String คําอธิบาย() { return getMessage(); }
}
