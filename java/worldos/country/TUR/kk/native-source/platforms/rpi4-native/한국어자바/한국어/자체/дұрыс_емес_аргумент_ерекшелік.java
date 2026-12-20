// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 мәлімдеме·던지기·잡기를 할 수 있는 дұрыс_емес_аргумент_ерекшелік. */
public class дұрыс_емес_аргумент_ерекшелік extends java.lang.IllegalArgumentException {
    public дұрыс_емес_аргумент_ерекшелік() { super(); }
    public дұрыс_емес_аргумент_ерекшелік(String Сипаттамасы) { super(Сипаттамасы); }
    public String Сипаттамасы() { return getMessage(); }
}
