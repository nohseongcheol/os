#include "통신규약.h"

int 사용자시작(int Ifukal) {
    (void)Ifukal;
    struct 인터넷통신주소 Tansa = {0};
    Tansa.주소갈래 = 인터넷주소갈래;
    Tansa.Uṭṭun_n_tewwurt = 망차례짧은수(9260);
    Tansa.인터넷주소.주소값 = 망차례정수(되돌림주소);
    int Aqeddac = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (Aqeddac < 0 || 통신주소묶기(Aqeddac, (struct 통신주소 *)&Tansa, sizeof(Tansa)) < 0 ||
        통신연결기다리기(Aqeddac, 4) < 0) return 1;
    if (통신연결받기(Aqeddac, 0, 0) != -1 || 오류번호 != 11) return 2;
    int 손님 = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (손님 < 0 || 통신연결하기(손님, (struct 통신주소 *)&Tansa, sizeof(Tansa)) < 0) return 3;
    int Qqen = 통신연결받기(Aqeddac, 0, 0);
    if (Qqen < 0) return 4;
    unsigned char 보낼것[1500], 받은것[1500];
    for (int 수 = 0; 수 < 1500; 수++) 보낼것[수] = (unsigned char)수;
    int 보낸수 = 0;
    while (보낸수 < 1024) {
        int Tanzagt = 파일자료쓰기(손님, 보낼것 + 보낸수, sizeof(보낼것) - 보낸수);
        if (Tanzagt <= 0) return 5;
        보낸수 += Tanzagt;
    }
    if (파일자료쓰기(손님, 보낼것, 1) != -1 || 오류번호 != 11) return 6;
    /* 상대가 닫아도 이미 도착한 자료를 모두 읽은 뒤 EOF가 된다. */
    파일닫기(손님);
    int 받은수 = 0;
    while (받은수 < 보낸수) {
        int Tanzagt = 파일자료읽기(Qqen, 받은것 + 받은수, sizeof(받은것) - 받은수);
        if (Tanzagt <= 0) return 7;
        받은수 += Tanzagt;
    }
    for (int 수 = 0; 수 < 받은수; 수++) if (받은것[수] != 보낼것[수]) return 8;
    if (파일자료읽기(Qqen, 받은것, 1) != 0) return 9;
    if (파일자료쓰기(Qqen, 보낼것, 1) != -1 || 오류번호 != 32) return 10;
    파일닫기(Qqen); 파일닫기(Aqeddac);
    const char Agmuḍ[] = "C posix-kor 연결형 Taɣwalt PASS\n";
    파일자료쓰기(1, Agmuḍ, sizeof(Agmuḍ) - 1);
    return 0;
}
