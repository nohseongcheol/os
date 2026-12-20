// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 문자(文字), 부호(符號): UTF-8 바이트와 UTF-16 문자열의 Amdreiñ. 정규화/조합 입력기는 별개다. */
public final class 문자 {
    public static int 바이트수(byte[] 자료) { return 자료.length; }
    private 문자() {}
    public static int hed(String Testenn) { return Testenn.length(); }
    public static boolean 같음(String 앞, String 뒤) { return 앞 == null ? 뒤 == null : 앞.equals(뒤); }
    public static String 붙이기(String 앞, String 뒤) { return 앞.concat(뒤); }
    public static String 자르기(String Testenn, int Seveniñ_2, int 끝) { return Testenn.substring(Seveniñ_2, 끝); }
    public static int 정수읽기(String Testenn) { try { return Integer.parseInt(Testenn); } catch (NumberFormatException Fazi) { throw new 숫자형식예외("숫자의 형식이나 범위를 확인하십시오."); } }
    public static String 정수쓰기(int niver) { return Integer.toString(niver); }
    public static int 코드포인트수(String Testenn) {
        int niver = 0;
        for (int 반복자리 = 0; 반복자리 < Testenn.length(); 반복자리++, niver++) {
            int 문자값 = Testenn.charAt(반복자리);
            if (문자값 >= 0xd800 && 문자값 <= 0xdbff && 반복자리 + 1 < Testenn.length() && Testenn.charAt(반복자리 + 1) >= 0xdc00 && Testenn.charAt(반복자리 + 1) <= 0xdfff) 반복자리++;
        }
        return niver;
    }
    public static byte[] 부호화(String Testenn) {
        byte[] 임시 = new byte[Testenn.length() * 3]; int 쓴수 = 0;
        for (int 반복자리 = 0; 반복자리 < Testenn.length(); 반복자리++) {
            int 문자값 = Testenn.charAt(반복자리);
            if (문자값 >= 0xd800 && 문자값 <= 0xdbff && 반복자리 + 1 < Testenn.length() && Testenn.charAt(반복자리 + 1) >= 0xdc00 && Testenn.charAt(반복자리 + 1) <= 0xdfff) 문자값 = 0x10000 + ((문자값 - 0xd800) << 10) + Testenn.charAt(++반복자리) - 0xdc00;
            else if (문자값 >= 0xd800 && 문자값 <= 0xdfff) 문자값 = '?';
            if (문자값 < 128) 임시[쓴수++] = (byte)문자값;
            else if (문자값 < 2048) { 임시[쓴수++] = (byte)(192 | 문자값 >> 6); 임시[쓴수++] = (byte)(128 | 문자값 & 63); }
            else if (문자값 < 65536) { 임시[쓴수++] = (byte)(224 | 문자값 >> 12); 임시[쓴수++] = (byte)(128 | 문자값 >> 6 & 63); 임시[쓴수++] = (byte)(128 | 문자값 & 63); }
            else { 임시[쓴수++] = (byte)(240 | 문자값 >> 18); 임시[쓴수++] = (byte)(128 | 문자값 >> 12 & 63); 임시[쓴수++] = (byte)(128 | 문자값 >> 6 & 63); 임시[쓴수++] = (byte)(128 | 문자값 & 63); }
        }
        byte[] disoc_h = new byte[쓴수]; System.arraycopy(임시, 0, disoc_h, 0, 쓴수); return disoc_h;
    }
    /** 잘못된 UTF-8은 잘못된인수예외으로 거부한다. */
    public static String 복호화(byte[] okted) {
        StringBuilder disoc_h = new StringBuilder();
        for (int 반복자리 = 0; 반복자리 < okted.length;) {
            int 문자값 = okted[반복자리++] & 255, niver = 문자값 < 128 ? 0 : 문자값 >= 194 && 문자값 < 224 ? 1 : 문자값 >= 224 && 문자값 < 240 ? 2 : 문자값 >= 240 && 문자값 <= 244 ? 3 : -1;
            if (niver < 0 || okted.length - 반복자리 < niver) throw new 잘못된인수예외("잘못된 UTF-8");
            int Izek = niver == 1 ? 128 : niver == 2 ? 2048 : niver == 3 ? 65536 : 0;
            if (niver > 0) 문자값 &= (1 << (6 - niver)) - 1;
            for (int 안쪽자리 = 0; 안쪽자리 < niver; 안쪽자리++) { int 뒤 = okted[반복자리++] & 255; if ((뒤 & 192) != 128) throw new 잘못된인수예외("잘못된 UTF-8"); 문자값 = 문자값 << 6 | 뒤 & 63; }
            if (문자값 < Izek || 문자값 > 0x10ffff || 문자값 >= 0xd800 && 문자값 <= 0xdfff) throw new 잘못된인수예외("잘못된 UTF-8");
            if (문자값 < 65536) disoc_h.append((char)문자값);
            else { 문자값 -= 65536; disoc_h.append((char)(0xd800 | 문자값 >> 10)); disoc_h.append((char)(0xdc00 | 문자값 & 1023)); }
        }
        return disoc_h.toString();
    }
}
