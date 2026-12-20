#include "통신규약.h"

int 사용자시작(int 인수) {
    (void)인수;
    struct 인터넷통신주소 Adreça = {0};
    Adreça.주소갈래 = 인터넷주소갈래;
    Adreça.Numèro_de_pòrt = 망차례짧은수(9260);
    Adreça.인터넷주소.주소값 = 망차례정수(되돌림주소);
    int Servidor = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (Servidor < 0 || 통신주소묶기(Servidor, (struct 통신주소 *)&Adreça, sizeof(Adreça)) < 0 ||
        통신연결기다리기(Servidor, 4) < 0) return 1;
    if (통신연결받기(Servidor, 0, 0) != -1 || 오류번호 != 11) return 2;
    int 손님 = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (손님 < 0 || 통신연결하기(손님, (struct 통신주소 *)&Adreça, sizeof(Adreça)) < 0) return 3;
    int Se_connectar = 통신연결받기(Servidor, 0, 0);
    if (Se_connectar < 0) return 4;
    unsigned char 보낼것[1500], 받은것[1500];
    for (int 수 = 0; 수 < 1500; 수++) 보낼것[수] = (unsigned char)수;
    int 보낸수 = 0;
    while (보낸수 < 1024) {
        int longor = 파일자료쓰기(손님, 보낼것 + 보낸수, sizeof(보낼것) - 보낸수);
        if (longor <= 0) return 5;
        보낸수 += longor;
    }
    if (파일자료쓰기(손님, 보낼것, 1) != -1 || 오류번호 != 11) return 6;
    /* 상대가 닫아도 이미 도착한 자료를 모두 읽은 뒤 EOF가 된다. */
    파일닫기(손님);
    int 받은수 = 0;
    while (받은수 < 보낸수) {
        int longor = 파일자료읽기(Se_connectar, 받은것 + 받은수, sizeof(받은것) - 받은수);
        if (longor <= 0) return 7;
        받은수 += longor;
    }
    for (int 수 = 0; 수 < 받은수; 수++) if (받은것[수] != 보낼것[수]) return 8;
    if (파일자료읽기(Se_connectar, 받은것, 1) != 0) return 9;
    if (파일자료쓰기(Se_connectar, 보낼것, 1) != -1 || 오류번호 != 32) return 10;
    파일닫기(Se_connectar); 파일닫기(Servidor);
    const char resultat[] = "C posix-kor 연결형 comunicacion PASS\n";
    파일자료쓰기(1, resultat, sizeof(resultat) - 1);
    return 0;
}
