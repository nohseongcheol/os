#include "통신규약.h"

int 사용자시작(int Argumeanttat) {
    (void)Argumeanttat;
    struct 인터넷통신주소 주소 = {0};
    주소.주소갈래 = 인터넷주소갈래;
    주소.접속번호 = 망차례짧은수(9260);
    주소.인터넷주소.주소값 = 망차례정수(되돌림주소);
    int bálvá = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (bálvá < 0 || 통신주소묶기(bálvá, (struct 통신주소 *)&주소, sizeof(주소)) < 0 ||
        통신연결기다리기(bálvá, 4) < 0) return 1;
    if (통신연결받기(bálvá, 0, 0) != -1 || 오류번호 != 11) return 2;
    int 손님 = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (손님 < 0 || 통신연결하기(손님, (struct 통신주소 *)&주소, sizeof(주소)) < 0) return 3;
    int 연결 = 통신연결받기(bálvá, 0, 0);
    if (연결 < 0) return 4;
    unsigned char 보낼것[1500], 받은것[1500];
    for (int nummar = 0; nummar < 1500; nummar++) 보낼것[nummar] = (unsigned char)nummar;
    int 보낸수 = 0;
    while (보낸수 < 1024) {
        int guhkkodat = 파일자료쓰기(손님, 보낼것 + 보낸수, sizeof(보낼것) - 보낸수);
        if (guhkkodat <= 0) return 5;
        보낸수 += guhkkodat;
    }
    if (파일자료쓰기(손님, 보낼것, 1) != -1 || 오류번호 != 11) return 6;
    /* 상대가 닫아도 이미 도착한 자료를 모두 읽은 뒤 EOF가 된다. */
    파일닫기(손님);
    int 받은수 = 0;
    while (받은수 < 보낸수) {
        int guhkkodat = 파일자료읽기(연결, 받은것 + 받은수, sizeof(받은것) - 받은수);
        if (guhkkodat <= 0) return 7;
        받은수 += guhkkodat;
    }
    for (int nummar = 0; nummar < 받은수; nummar++) if (받은것[nummar] != 보낼것[nummar]) return 8;
    if (파일자료읽기(연결, 받은것, 1) != 0) return 9;
    if (파일자료쓰기(연결, 보낼것, 1) != -1 || 오류번호 != 32) return 10;
    파일닫기(연결); 파일닫기(bálvá);
    const char boađus[] = "C posix-kor 연결형 gulahallan PASS\n";
    파일자료쓰기(1, boađus, sizeof(boađus) - 1);
    return 0;
}
