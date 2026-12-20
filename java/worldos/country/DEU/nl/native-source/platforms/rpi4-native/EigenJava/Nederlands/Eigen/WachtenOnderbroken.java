// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;

/** voerTaakUit 자체의 종료가 아니라, 가닥을 기다리던 동작의 중단을 나타낸다. */
public class WachtenOnderbroken extends java.lang.InterruptedException {
    public WachtenOnderbroken() { super(); }
    public WachtenOnderbroken(String Beschrijving) { super(Beschrijving); }
    public String Beschrijving() { return getMessage(); }
}
