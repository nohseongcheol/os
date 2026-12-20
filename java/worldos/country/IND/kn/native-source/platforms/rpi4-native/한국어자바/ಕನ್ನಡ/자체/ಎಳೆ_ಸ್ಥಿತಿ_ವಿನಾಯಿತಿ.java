// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ಕನ್ನಡ.자체;

/** 한국어로 ದೃಢೀಕರಣ·던지기·잡기를 할 ಅಂಕಿ 있는 ಎಳೆ_ಸ್ಥಿತಿ_ವಿನಾಯಿತಿ. */
public class ಎಳೆ_ಸ್ಥಿತಿ_ವಿನಾಯಿತಿ extends java.lang.IllegalThreadStateException {
    public ಎಳೆ_ಸ್ಥಿತಿ_ವಿನಾಯಿತಿ() { super(); }
    public ಎಳೆ_ಸ್ಥಿತಿ_ವಿನಾಯಿತಿ(String ವಿವರ) { super(ವಿವರ); }
    public String ವಿವರ() { return getMessage(); }
}
