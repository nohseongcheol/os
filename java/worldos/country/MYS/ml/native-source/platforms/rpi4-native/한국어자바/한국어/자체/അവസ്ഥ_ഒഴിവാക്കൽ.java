// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 പ്രസ്താവം·던지기·잡기를 할 수 있는 അവസ്ഥ_ഒഴിവാക്കൽ. */
public class അവസ്ഥ_ഒഴിവാക്കൽ extends java.lang.IllegalStateException {
    public അവസ്ഥ_ഒഴിവാക്കൽ() { super(); }
    public അവസ്ഥ_ഒഴിവാക്കൽ(String വിവരണം) { super(വിവരണം); }
    public String വിവരണം() { return getMessage(); }
}
