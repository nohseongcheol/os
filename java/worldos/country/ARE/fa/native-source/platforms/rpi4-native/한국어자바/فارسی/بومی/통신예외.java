// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package فارسی.بومی;

/** 한국어로 اعلامیه·던지기·잡기를 할 수 있는 통신예외. */
public class 통신예외 extends ورودی_خروجی_استثنا {
    public 통신예외() { super(); }
    public 통신예외(String توضیح) { super(توضیح); }
    public String توضیح() { return getMessage(); }
}
