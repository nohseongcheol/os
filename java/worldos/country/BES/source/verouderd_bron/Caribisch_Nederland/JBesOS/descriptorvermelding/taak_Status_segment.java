// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.descriptorvermelding;

/** x86 voerTaakUit switch_MODUS 때 특권 쌓임공간을 제공하는 TSS 관리 표현이다. */
public final class taak_Status_segment {
    private int stack_nul_blok;
    private int stack_nul_ADRES;
    private int positieVanIORechtentabel = 104;

    public void stelBevoorrechteStapelIn(int fragmentwaarde, int ADRES) {
        stack_nul_blok = fragmentwaarde;
        stack_nul_ADRES = ADRES;
    }

    public int stack_nul_blok() { return stack_nul_blok; }
    public int stack_nul_ADRES() { return stack_nul_ADRES; }
    public int positieVanIORechtentabel() { return positieVanIORechtentabel; }
}

