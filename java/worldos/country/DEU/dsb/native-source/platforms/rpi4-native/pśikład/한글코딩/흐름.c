#include "통신규약.h"

int 사용자시작(int 인수) {
    (void)인수;
    struct 인터넷통신주소 Adresa = {0};
    Adresa.주소갈래 = 인터넷주소갈래;
    Adresa.Portowy_numer = 망차례짧은수(9260);
    Adresa.인터넷주소.주소값 = 망차례정수(되돌림주소);
    int Serwer = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (Serwer < 0 || 통신주소묶기(Serwer, (struct 통신주소 *)&Adresa, sizeof(Adresa)) < 0 ||
        통신연결기다리기(Serwer, 4) < 0) return 1;
    if (통신연결받기(Serwer, 0, 0) != -1 || 오류번호 != 11) return 2;
    int 손님 = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (손님 < 0 || 통신연결하기(손님, (struct 통신주소 *)&Adresa, sizeof(Adresa)) < 0) return 3;
    int 연결 = 통신연결받기(Serwer, 0, 0);
    if (연결 < 0) return 4;
    unsigned char 보낼것[1500], 받은것[1500];
    for (int numer = 0; numer < 1500; numer++) 보낼것[numer] = (unsigned char)numer;
    int 보낸수 = 0;
    while (보낸수 < 1024) {
        int dłujkosć = 파일자료쓰기(손님, 보낼것 + 보낸수, sizeof(보낼것) - 보낸수);
        if (dłujkosć <= 0) return 5;
        보낸수 += dłujkosć;
    }
    if (파일자료쓰기(손님, 보낼것, 1) != -1 || 오류번호 != 11) return 6;
    /* 상대가 닫아도 이미 도착한 자료를 모두 읽은 뒤 EOF가 된다. */
    파일닫기(손님);
    int 받은수 = 0;
    while (받은수 < 보낸수) {
        int dłujkosć = 파일자료읽기(연결, 받은것 + 받은수, sizeof(받은것) - 받은수);
        if (dłujkosć <= 0) return 7;
        받은수 += dłujkosć;
    }
    for (int numer = 0; numer < 받은수; numer++) if (받은것[numer] != 보낼것[numer]) return 8;
    if (파일자료읽기(연결, 받은것, 1) != 0) return 9;
    if (파일자료쓰기(연결, 보낼것, 1) != -1 || 오류번호 != 32) return 10;
    파일닫기(연결); 파일닫기(Serwer);
    const char wuslědk[] = "C posix-kor 연결형 Komunikacija PASS\n";
    파일자료쓰기(1, wuslědk, sizeof(wuslědk) - 1);
    return 0;
}
