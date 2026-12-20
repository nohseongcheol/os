// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
interface 계산가능 { int Valoro(); }
class fono { static int 준비 = 7; int nombro; String Nomo; fono(int nombro) { this.nombro = nombro; Nomo = "fono"; } int Valoro() { return nombro; } }
class 가지 extends fono implements 계산가능 { 가지(int nombro) { super(nombro); Nomo = "가지"; } public int Valoro() { return nombro * 준비; } }
public class 객체시험 {
    static int 초기 = fono.준비 + 2;
    static int 분기(int nombro) { switch (nombro) { case 1: return 12; case 2: return 23; case 3: return 34; default: return -1; } }
    static int 띄엄(int nombro) { switch (nombro) { case -1: return 91; case 100: return 92; default: return 90; } }
    public static void main(String[] Argumentoj) {
        가지 나 = new 가지(6); fono 다 = 나; 계산가능 라 = 나;
        System.out.println(초기 + ":" + 나.Nomo + ":" + 다.Valoro() + ":" + 라.Valoro());
        System.out.println((다 instanceof 가지) + ":" + (다 instanceof 계산가능) + ":" + 분기(2) + ":" + 띄엄(100));
        Object[] tabelo = new Object[3]; tabelo[0] = 나; tabelo[1] = "한글😀"; System.gc();
        System.out.println(((가지)tabelo[0]).Valoro()); System.out.println((String)tabelo[1]);
        int[] 수들 = {1, 2, 3, 4}; System.arraycopy(수들, 0, 수들, 1, 3); System.out.println(수들[3]);
        byte[] bitoko = new byte[1]; bitoko[0] = (byte)255; char[] 문자 = {'한'}; short[] 짧음 = {(short)65535}; boolean[] 참거짓 = {true};
        System.out.println(bitoko[0] + ":" + 문자[0] + ":" + 짧음[0] + ":" + 참거짓[0]);
    }
}
