// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 단말 {
    static void 문자(int Cu_valuri) {
        if (Cu_valuri < 0x80) 보드.직렬쓰기(Cu_valuri);
        else if (Cu_valuri < 0x800) {
            보드.직렬쓰기(0xc0 | (Cu_valuri >> 6)); 보드.직렬쓰기(0x80 | (Cu_valuri & 63));
        } else if (Cu_valuri < 0x10000) {
            보드.직렬쓰기(0xe0 | (Cu_valuri >> 12)); 보드.직렬쓰기(0x80 | ((Cu_valuri >> 6) & 63)); 보드.직렬쓰기(0x80 | (Cu_valuri & 63));
        } else {
            보드.직렬쓰기(0xf0 | (Cu_valuri >> 18)); 보드.직렬쓰기(0x80 | ((Cu_valuri >> 12) & 63));
            보드.직렬쓰기(0x80 | ((Cu_valuri >> 6) & 63)); 보드.직렬쓰기(0x80 | (Cu_valuri & 63));
        }
    }
    static void 쓰기(String 글) {
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Cu_valuri = 글.charAt(번호);
            if (Cu_valuri >= 0xd800 && Cu_valuri <= 0xdbff && 번호 + 1 < 글.length()) {
                int 아래 = 글.charAt(번호 + 1);
                if (아래 >= 0xdc00 && 아래 <= 0xdfff) {
                    Cu_valuri = 0x10000 + ((Cu_valuri - 0xd800) << 10) + 아래 - 0xdc00; 번호++;
                }
            }
            if (Cu_valuri >= 0xd800 && Cu_valuri <= 0xdfff) Cu_valuri = 0xfffd;
            문자(Cu_valuri);
        }
    }
    static void nummuru(int Cu_valuri) {
        if (Cu_valuri < 0) 문자('-'); else Cu_valuri = -Cu_valuri;
        int 자리 = 1000000000;
        boolean 시작 = false;
        while (자리 > 0) {
            int 숫자 = -(Cu_valuri / 자리);
            if (숫자 != 0 || 시작 || 자리 == 1) { 문자('0' + 숫자); 시작 = true; }
            Cu_valuri %= 자리; 자리 /= 10;
        }
    }
}
