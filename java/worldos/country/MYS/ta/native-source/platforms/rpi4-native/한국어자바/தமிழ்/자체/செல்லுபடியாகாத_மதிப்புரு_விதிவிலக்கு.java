// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package தமிழ்.자체;

/** 한국어로 அறிவிப்பு·던지기·잡기를 할 수 있는 செல்லுபடியாகாத_மதிப்புரு_விதிவிலக்கு. */
public class செல்லுபடியாகாத_மதிப்புரு_விதிவிலக்கு extends java.lang.IllegalArgumentException {
    public செல்லுபடியாகாத_மதிப்புரு_விதிவிலக்கு() { super(); }
    public செல்லுபடியாகாத_மதிப்புரு_விதிவிலக்கு(String விளக்கம்) { super(விளக்கம்); }
    public String விளக்கம்() { return getMessage(); }
}
