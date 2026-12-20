// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package বাংলা.নিজ;

/** 한국어로 ঘোষণা·던지기·잡기를 할 수 있는 অপেক্ষা_টাইমআউট_ব্যতিক্রম. */
public class অপেক্ষা_টাইমআউট_ব্যতিক্রম extends ইনপুট_আউটপুট_ব্যতিক্রম {
    public অপেক্ষা_টাইমআউট_ব্যতিক্রম() { super(); }
    public অপেক্ষা_টাইমআউট_ব্যতিক্রম(String বিবরণ) { super(বিবরণ); }
    public String বিবরণ() { return getMessage(); }
}
