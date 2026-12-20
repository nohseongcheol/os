#include "통신규약.h"

int 사용자시작(int Arguminten) {
    (void)Arguminten;
    struct 인터넷통신주소 Adres = {0};
    Adres.주소갈래 = 인터넷주소갈래;
    Adres.Poartenûmer = 망차례짧은수(9260);
    Adres.인터넷주소.주소값 = 망차례정수(되돌림주소);
    int Tsjinner = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (Tsjinner < 0 || 통신주소묶기(Tsjinner, (struct 통신주소 *)&Adres, sizeof(Adres)) < 0 ||
        통신연결기다리기(Tsjinner, 4) < 0) return 1;
    if (통신연결받기(Tsjinner, 0, 0) != -1 || 오류번호 != 11) return 2;
    int 손님 = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (손님 < 0 || 통신연결하기(손님, (struct 통신주소 *)&Adres, sizeof(Adres)) < 0) return 3;
    int 연결 = 통신연결받기(Tsjinner, 0, 0);
    if (연결 < 0) return 4;
    unsigned char 보낼것[1500], 받은것[1500];
    for (int nûmer = 0; nûmer < 1500; nûmer++) 보낼것[nûmer] = (unsigned char)nûmer;
    int 보낸수 = 0;
    while (보낸수 < 1024) {
        int lingtemaat = 파일자료쓰기(손님, 보낼것 + 보낸수, sizeof(보낼것) - 보낸수);
        if (lingtemaat <= 0) return 5;
        보낸수 += lingtemaat;
    }
    if (파일자료쓰기(손님, 보낼것, 1) != -1 || 오류번호 != 11) return 6;
    /* 상대가 닫아도 이미 도착한 자료를 모두 읽은 뒤 EOF가 된다. */
    파일닫기(손님);
    int 받은수 = 0;
    while (받은수 < 보낸수) {
        int lingtemaat = 파일자료읽기(연결, 받은것 + 받은수, sizeof(받은것) - 받은수);
        if (lingtemaat <= 0) return 7;
        받은수 += lingtemaat;
    }
    for (int nûmer = 0; nûmer < 받은수; nûmer++) if (받은것[nûmer] != 보낼것[nûmer]) return 8;
    if (파일자료읽기(연결, 받은것, 1) != 0) return 9;
    if (파일자료쓰기(연결, 보낼것, 1) != -1 || 오류번호 != 32) return 10;
    파일닫기(연결); 파일닫기(Tsjinner);
    const char ôfrin[] = "C posix-kor 연결형 Kommunikaasje PASS\n";
    파일자료쓰기(1, ôfrin, sizeof(ôfrin) - 1);
    return 0;
}
