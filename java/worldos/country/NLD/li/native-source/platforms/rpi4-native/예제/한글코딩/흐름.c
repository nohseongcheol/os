#include "통신규약.h"

int 사용자시작(int 인수) {
    (void)인수;
    struct 인터넷통신주소 주소 = {0};
    주소.주소갈래 = 인터넷주소갈래;
    주소.접속번호 = 망차례짧은수(9260);
    주소.인터넷주소.주소값 = 망차례정수(되돌림주소);
    int 서버 = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (서버 < 0 || 통신주소묶기(서버, (struct 통신주소 *)&주소, sizeof(주소)) < 0 ||
        통신연결기다리기(서버, 4) < 0) return 1;
    if (통신연결받기(서버, 0, 0) != -1 || 오류번호 != 11) return 2;
    int 손님 = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (손님 < 0 || 통신연결하기(손님, (struct 통신주소 *)&주소, sizeof(주소)) < 0) return 3;
    int Verbènje = 통신연결받기(서버, 0, 0);
    if (Verbènje < 0) return 4;
    unsigned char 보낼것[1500], 받은것[1500];
    for (int nómmer = 0; nómmer < 1500; nómmer++) 보낼것[nómmer] = (unsigned char)nómmer;
    int 보낸수 = 0;
    while (보낸수 < 1024) {
        int 길이 = 파일자료쓰기(손님, 보낼것 + 보낸수, sizeof(보낼것) - 보낸수);
        if (길이 <= 0) return 5;
        보낸수 += 길이;
    }
    if (파일자료쓰기(손님, 보낼것, 1) != -1 || 오류번호 != 11) return 6;
    /* 상대가 닫아도 이미 도착한 자료를 모두 읽은 뒤 EOF가 된다. */
    파일닫기(손님);
    int 받은수 = 0;
    while (받은수 < 보낸수) {
        int 길이 = 파일자료읽기(Verbènje, 받은것 + 받은수, sizeof(받은것) - 받은수);
        if (길이 <= 0) return 7;
        받은수 += 길이;
    }
    for (int nómmer = 0; nómmer < 받은수; nómmer++) if (받은것[nómmer] != 보낼것[nómmer]) return 8;
    if (파일자료읽기(Verbènje, 받은것, 1) != 0) return 9;
    if (파일자료쓰기(Verbènje, 보낼것, 1) != -1 || 오류번호 != 32) return 10;
    파일닫기(Verbènje); 파일닫기(서버);
    const char autkoms[] = "C posix-kor 연결형 통신 PASS\n";
    파일자료쓰기(1, autkoms, sizeof(autkoms) - 1);
    return 0;
}
