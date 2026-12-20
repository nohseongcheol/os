// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package فارسی.بومی;

/** 한국어로 اعلامیه·던지기·잡기를 할 수 있는 ورودی_خروجی_استثنا. */
public class ورودی_خروجی_استثنا extends java.io.IOException {
    public ورودی_خروجی_استثنا() { super(); }
    public ورودی_خروجی_استثنا(String توضیح) { super(توضیح); }
    public String توضیح() { return getMessage(); }
}
