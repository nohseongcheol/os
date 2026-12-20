// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 문자(文字), 부호(符號): UTF-8 바이트와 UTF-16 문자열의 Konverti. 정규화/조합 입력기는 별개다. */
public final class 문자 {
    public static int 바이트수(byte[] datumo) { return datumo.length; }
    private 문자() {}
    public static int longo(String Teksto) { return Teksto.length(); }
    public static boolean 같음(String 앞, String 뒤) { return 앞 == null ? 뒤 == null : 앞.equals(뒤); }
    public static String 붙이기(String 앞, String 뒤) { return 앞.concat(뒤); }
    public static String 자르기(String Teksto, int Ruli, int 끝) { return Teksto.substring(Ruli, 끝); }
    public static int 정수읽기(String Teksto) { try { return Integer.parseInt(Teksto); } catch (NumberFormatException eraro) { throw new 숫자형식예외("숫자의 형식이나 범위를 확인하십시오."); } }
    public static String 정수쓰기(int nombro) { return Integer.toString(nombro); }
    public static int 코드포인트수(String Teksto) {
        int nombro = 0;
        for (int 반복자리 = 0; 반복자리 < Teksto.length(); 반복자리++, nombro++) {
            int 문자값 = Teksto.charAt(반복자리);
            if (문자값 >= 0xd800 && 문자값 <= 0xdbff && 반복자리 + 1 < Teksto.length() && Teksto.charAt(반복자리 + 1) >= 0xdc00 && Teksto.charAt(반복자리 + 1) <= 0xdfff) 반복자리++;
        }
        return nombro;
    }
    public static byte[] 부호화(String Teksto) {
        byte[] 임시 = new byte[Teksto.length() * 3]; int 쓴수 = 0;
        for (int 반복자리 = 0; 반복자리 < Teksto.length(); 반복자리++) {
            int 문자값 = Teksto.charAt(반복자리);
            if (문자값 >= 0xd800 && 문자값 <= 0xdbff && 반복자리 + 1 < Teksto.length() && Teksto.charAt(반복자리 + 1) >= 0xdc00 && Teksto.charAt(반복자리 + 1) <= 0xdfff) 문자값 = 0x10000 + ((문자값 - 0xd800) << 10) + Teksto.charAt(++반복자리) - 0xdc00;
            else if (문자값 >= 0xd800 && 문자값 <= 0xdfff) 문자값 = '?';
            if (문자값 < 128) 임시[쓴수++] = (byte)문자값;
            else if (문자값 < 2048) { 임시[쓴수++] = (byte)(192 | 문자값 >> 6); 임시[쓴수++] = (byte)(128 | 문자값 & 63); }
            else if (문자값 < 65536) { 임시[쓴수++] = (byte)(224 | 문자값 >> 12); 임시[쓴수++] = (byte)(128 | 문자값 >> 6 & 63); 임시[쓴수++] = (byte)(128 | 문자값 & 63); }
            else { 임시[쓴수++] = (byte)(240 | 문자값 >> 18); 임시[쓴수++] = (byte)(128 | 문자값 >> 12 & 63); 임시[쓴수++] = (byte)(128 | 문자값 >> 6 & 63); 임시[쓴수++] = (byte)(128 | 문자값 & 63); }
        }
        byte[] rezulto = new byte[쓴수]; System.arraycopy(임시, 0, rezulto, 0, 쓴수); return rezulto;
    }
    /** 잘못된 UTF-8은 잘못된인수예외으로 거부한다. */
    public static String 복호화(byte[] bitoko) {
        StringBuilder rezulto = new StringBuilder();
        for (int 반복자리 = 0; 반복자리 < bitoko.length;) {
            int 문자값 = bitoko[반복자리++] & 255, nombro = 문자값 < 128 ? 0 : 문자값 >= 194 && 문자값 < 224 ? 1 : 문자값 >= 224 && 문자값 < 240 ? 2 : 문자값 >= 240 && 문자값 <= 244 ? 3 : -1;
            if (nombro < 0 || bitoko.length - 반복자리 < nombro) throw new 잘못된인수예외("잘못된 UTF-8");
            int minimumo = nombro == 1 ? 128 : nombro == 2 ? 2048 : nombro == 3 ? 65536 : 0;
            if (nombro > 0) 문자값 &= (1 << (6 - nombro)) - 1;
            for (int 안쪽자리 = 0; 안쪽자리 < nombro; 안쪽자리++) { int 뒤 = bitoko[반복자리++] & 255; if ((뒤 & 192) != 128) throw new 잘못된인수예외("잘못된 UTF-8"); 문자값 = 문자값 << 6 | 뒤 & 63; }
            if (문자값 < minimumo || 문자값 > 0x10ffff || 문자값 >= 0xd800 && 문자값 <= 0xdfff) throw new 잘못된인수예외("잘못된 UTF-8");
            if (문자값 < 65536) rezulto.append((char)문자값);
            else { 문자값 -= 65536; rezulto.append((char)(0xd800 | 문자값 >> 10)); rezulto.append((char)(0xdc00 | 문자값 & 1023)); }
        }
        return rezulto.toString();
    }
}
