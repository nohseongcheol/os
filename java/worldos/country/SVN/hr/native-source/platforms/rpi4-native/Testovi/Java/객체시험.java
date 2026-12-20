// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
interface 계산가능 { int VALUE(); }
class podloga_VALUE { static int Pripremi = 7; int broj; String Ime; podloga_VALUE(int broj) { this.broj = broj; Ime = "podloga_VALUE"; } int VALUE() { return broj; } }
class grana_VALUE extends podloga_VALUE implements 계산가능 { grana_VALUE(int broj) { super(broj); Ime = "grana_VALUE"; } public int VALUE() { return broj * Pripremi; } }
public class 객체시험 {
    static int početno_stanje = podloga_VALUE.Pripremi + 2;
    static int grana(int broj) { switch (broj) { case 1: return 12; case 2: return 23; case 3: return 34; default: return -1; } }
    static int 띄엄(int broj) { switch (broj) { case -1: return 91; case 100: return 92; default: return 90; } }
    public static void main(String[] Argumenti) {
        grana_VALUE SECOND_operand = new grana_VALUE(6); podloga_VALUE 다 = SECOND_operand; 계산가능 라 = SECOND_operand;
        System.out.println(početno_stanje + ":" + SECOND_operand.Ime + ":" + 다.VALUE() + ":" + 라.VALUE());
        System.out.println((다 instanceof grana_VALUE) + ":" + (다 instanceof 계산가능) + ":" + grana(2) + ":" + 띄엄(100));
        Object[] ARRAY_VALUE = new Object[3]; ARRAY_VALUE[0] = SECOND_operand; ARRAY_VALUE[1] = "한글😀"; System.gc();
        System.out.println(((grana_VALUE)ARRAY_VALUE[0]).VALUE()); System.out.println((String)ARRAY_VALUE[1]);
        int[] COUNT_Popis = {1, 2, 3, 4}; System.arraycopy(COUNT_Popis, 0, COUNT_Popis, 1, 3); System.out.println(COUNT_Popis[3]);
        byte[] bajt_VALUE = new byte[1]; bajt_VALUE[0] = (byte)255; char[] 문자 = {'한'}; short[] 짧음 = {(short)65535}; boolean[] Booleov_VALUE = {true};
        System.out.println(bajt_VALUE[0] + ":" + 문자[0] + ":" + 짧음[0] + ":" + Booleov_VALUE[0]);
    }
}
