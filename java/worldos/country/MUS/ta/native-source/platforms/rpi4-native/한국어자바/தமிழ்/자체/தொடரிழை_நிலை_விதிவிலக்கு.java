// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package தமிழ்.자체;

/** 한국어로 அறிவிப்பு·던지기·잡기를 할 수 있는 தொடரிழை_நிலை_விதிவிலக்கு. */
public class தொடரிழை_நிலை_விதிவிலக்கு extends java.lang.IllegalThreadStateException {
    public தொடரிழை_நிலை_விதிவிலக்கு() { super(); }
    public தொடரிழை_நிலை_விதிவிலக்கு(String விளக்கம்) { super(விளக்கம்); }
    public String விளக்கம்() { return getMessage(); }
}
