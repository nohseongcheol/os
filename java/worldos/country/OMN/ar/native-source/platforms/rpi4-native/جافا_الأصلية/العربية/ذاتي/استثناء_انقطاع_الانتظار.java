// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.ذاتي;

/** تنفيذ_المهمة 자체의 종료가 아니라, 가닥을 기다리던 동작의 중단을 나타낸다. */
public class استثناء_انقطاع_الانتظار extends java.lang.InterruptedException {
    public استثناء_انقطاع_الانتظار() { super(); }
    public استثناء_انقطاع_الانتظار(String الوصف) { super(الوصف); }
    public String الوصف() { return getMessage(); }
}
