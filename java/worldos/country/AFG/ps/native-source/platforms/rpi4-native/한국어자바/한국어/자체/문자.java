// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 문자(文字), کوډييزونه_ارزښت(符號): UTF-8 바이트와 UTF-16 문자열의 اړول. لیوی_کول_ارزښت/조합 입력기는 별개다. */
public final class 문자 {
    public static int 바이트수(byte[] اومتوک) { return اومتوک.length; }
    private 문자() {}
    public static int اوږدوالى_ارزښت(String ليکنه) { return ليکنه.length(); }
    public static boolean 같음(String 앞, String 뒤) { return 앞 == null ? 뒤 == null : 앞.equals(뒤); }
    public static String 붙이기(String 앞, String 뒤) { return 앞.concat(뒤); }
    public static String سکڼل_ارزښت(String ليکنه, int ځغلول, int 끝) { return ليکنه.substring(ځغلول, 끝); }
    public static int تجزیه_صحيح_عدد(String ليکنه) { try { return Integer.parseInt(ليکنه); } catch (NumberFormatException تېروتنه) { throw new 숫자형식예외("숫자의 형식이나 범위를 확인하십시오."); } }
    public static String ليکل_صحيح_عدد_ارزښت(int 수) { return Integer.toString(수); }
    public static int 코드포인트수(String ليکنه) {
        int 수 = 0;
        for (int کړۍ_لړیال = 0; کړۍ_لړیال < ليکنه.length(); کړۍ_لړیال++, 수++) {
            int 문자값 = ليکنه.charAt(کړۍ_لړیال);
            if (문자값 >= 0xd800 && 문자값 <= 0xdbff && کړۍ_لړیال + 1 < ليکنه.length() && ليکنه.charAt(کړۍ_لړیال + 1) >= 0xdc00 && ليکنه.charAt(کړۍ_لړیال + 1) <= 0xdfff) کړۍ_لړیال++;
        }
        return 수;
    }
    public static byte[] 부호화(String ليکنه) {
        byte[] 임시 = new byte[ليکنه.length() * 3]; int 쓴수 = 0;
        for (int کړۍ_لړیال = 0; کړۍ_لړیال < ليکنه.length(); کړۍ_لړیال++) {
            int 문자값 = ليکنه.charAt(کړۍ_لړیال);
            if (문자값 >= 0xd800 && 문자값 <= 0xdbff && کړۍ_لړیال + 1 < ليکنه.length() && ليکنه.charAt(کړۍ_لړیال + 1) >= 0xdc00 && ليکنه.charAt(کړۍ_لړیال + 1) <= 0xdfff) 문자값 = 0x10000 + ((문자값 - 0xd800) << 10) + ليکنه.charAt(++کړۍ_لړیال) - 0xdc00;
            else if (문자값 >= 0xd800 && 문자값 <= 0xdfff) 문자값 = '?';
            if (문자값 < 128) 임시[쓴수++] = (byte)문자값;
            else if (문자값 < 2048) { 임시[쓴수++] = (byte)(192 | 문자값 >> 6); 임시[쓴수++] = (byte)(128 | 문자값 & 63); }
            else if (문자값 < 65536) { 임시[쓴수++] = (byte)(224 | 문자값 >> 12); 임시[쓴수++] = (byte)(128 | 문자값 >> 6 & 63); 임시[쓴수++] = (byte)(128 | 문자값 & 63); }
            else { 임시[쓴수++] = (byte)(240 | 문자값 >> 18); 임시[쓴수++] = (byte)(128 | 문자값 >> 12 & 63); 임시[쓴수++] = (byte)(128 | 문자값 >> 6 & 63); 임시[쓴수++] = (byte)(128 | 문자값 & 63); }
        }
        byte[] نتيجه = new byte[쓴수]; System.arraycopy(임시, 0, نتيجه, 0, 쓴수); return نتيجه;
    }
    /** 잘못된 UTF-8은 잘못된인수예외으로 거부한다. */
    public static String کوډ_پرانېستل_اومتوک(byte[] بايټ_ارزښت) {
        StringBuilder نتيجه = new StringBuilder();
        for (int کړۍ_لړیال = 0; کړۍ_لړیال < بايټ_ارزښت.length;) {
            int 문자값 = بايټ_ارزښت[کړۍ_لړیال++] & 255, 수 = 문자값 < 128 ? 0 : 문자값 >= 194 && 문자값 < 224 ? 1 : 문자값 >= 224 && 문자값 < 240 ? 2 : 문자값 >= 240 && 문자값 <= 244 ? 3 : -1;
            if (수 < 0 || بايټ_ارزښت.length - کړۍ_لړیال < 수) throw new 잘못된인수예외("잘못된 UTF-8");
            int 최소 = 수 == 1 ? 128 : 수 == 2 ? 2048 : 수 == 3 ? 65536 : 0;
            if (수 > 0) 문자값 &= (1 << (6 - 수)) - 1;
            for (int 안쪽자리 = 0; 안쪽자리 < 수; 안쪽자리++) { int 뒤 = بايټ_ارزښت[کړۍ_لړیال++] & 255; if ((뒤 & 192) != 128) throw new 잘못된인수예외("잘못된 UTF-8"); 문자값 = 문자값 << 6 | 뒤 & 63; }
            if (문자값 < 최소 || 문자값 > 0x10ffff || 문자값 >= 0xd800 && 문자값 <= 0xdfff) throw new 잘못된인수예외("잘못된 UTF-8");
            if (문자값 < 65536) نتيجه.append((char)문자값);
            else { 문자값 -= 65536; نتيجه.append((char)(0xd800 | 문자값 >> 10)); نتيجه.append((char)(0xdc00 | 문자값 & 1023)); }
        }
        return نتيجه.toString();
    }
}
