// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package አማርኛ.자체;

/** 한국어로 እወጃ·던지기·잡기를 할 ቁጥር 있는 파일없음예외. */
public class 파일없음예외 extends ግቤት_ውጤት_ልዩነት {
    public 파일없음예외() { super(); }
    public 파일없음예외(String ማጠቃለያ) { super(ማጠቃለያ); }
    public String ማጠቃለያ() { return getMessage(); }
}
