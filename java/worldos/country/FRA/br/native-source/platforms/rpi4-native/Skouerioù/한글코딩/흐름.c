#include "통신규약.h"

int 사용자시작(int Arventennoù) {
    (void)Arventennoù;
    struct 인터넷통신주소 Chomlec_h = {0};
    Chomlec_h.주소갈래 = 인터넷주소갈래;
    Chomlec_h.Niverenn_borzh = 망차례짧은수(9260);
    Chomlec_h.인터넷주소.주소값 = 망차례정수(되돌림주소);
    int servijer = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (servijer < 0 || 통신주소묶기(servijer, (struct 통신주소 *)&Chomlec_h, sizeof(Chomlec_h)) < 0 ||
        통신연결기다리기(servijer, 4) < 0) return 1;
    if (통신연결받기(servijer, 0, 0) != -1 || 오류번호 != 11) return 2;
    int 손님 = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (손님 < 0 || 통신연결하기(손님, (struct 통신주소 *)&Chomlec_h, sizeof(Chomlec_h)) < 0) return 3;
    int Kennaskañ = 통신연결받기(servijer, 0, 0);
    if (Kennaskañ < 0) return 4;
    unsigned char 보낼것[1500], 받은것[1500];
    for (int niver = 0; niver < 1500; niver++) 보낼것[niver] = (unsigned char)niver;
    int 보낸수 = 0;
    while (보낸수 < 1024) {
        int hed = 파일자료쓰기(손님, 보낼것 + 보낸수, sizeof(보낼것) - 보낸수);
        if (hed <= 0) return 5;
        보낸수 += hed;
    }
    if (파일자료쓰기(손님, 보낼것, 1) != -1 || 오류번호 != 11) return 6;
    /* 상대가 닫아도 이미 도착한 자료를 모두 읽은 뒤 EOF가 된다. */
    파일닫기(손님);
    int 받은수 = 0;
    while (받은수 < 보낸수) {
        int hed = 파일자료읽기(Kennaskañ, 받은것 + 받은수, sizeof(받은것) - 받은수);
        if (hed <= 0) return 7;
        받은수 += hed;
    }
    for (int niver = 0; niver < 받은수; niver++) if (받은것[niver] != 보낼것[niver]) return 8;
    if (파일자료읽기(Kennaskañ, 받은것, 1) != 0) return 9;
    if (파일자료쓰기(Kennaskañ, 보낼것, 1) != -1 || 오류번호 != 32) return 10;
    파일닫기(Kennaskañ); 파일닫기(servijer);
    const char disoc_h[] = "C posix-kor 연결형 Kehentiñ PASS\n";
    파일자료쓰기(1, disoc_h, sizeof(disoc_h) - 1);
    return 0;
}
