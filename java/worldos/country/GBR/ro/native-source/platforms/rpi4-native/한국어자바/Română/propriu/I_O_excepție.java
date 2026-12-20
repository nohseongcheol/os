// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Română.propriu;

/** 한국어로 declarație·던지기·잡기를 할 număr 있는 I_O_excepție. */
public class I_O_excepție extends java.io.IOException {
    public I_O_excepție() { super(); }
    public I_O_excepție(String Descriere) { super(Descriere); }
    public String Descriere() { return getMessage(); }
}
