#include "통신규약.h"

int 사용자시작(int Argumentoj) {
    (void)Argumentoj;
    struct 인터넷통신주소 adreso = {0};
    adreso.주소갈래 = 인터넷주소갈래;
    adreso.Porda_numero = 망차례짧은수(9260);
    adreso.인터넷주소.주소값 = 망차례정수(되돌림주소);
    int Servilo = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (Servilo < 0 || 통신주소묶기(Servilo, (struct 통신주소 *)&adreso, sizeof(adreso)) < 0 ||
        통신연결기다리기(Servilo, 4) < 0) return 1;
    if (통신연결받기(Servilo, 0, 0) != -1 || 오류번호 != 11) return 2;
    int 손님 = 통신종단점만들기(인터넷주소갈래, 흐름통신, 흐름전송규약);
    if (손님 < 0 || 통신연결하기(손님, (struct 통신주소 *)&adreso, sizeof(adreso)) < 0) return 3;
    int Konekti = 통신연결받기(Servilo, 0, 0);
    if (Konekti < 0) return 4;
    unsigned char 보낼것[1500], 받은것[1500];
    for (int nombro = 0; nombro < 1500; nombro++) 보낼것[nombro] = (unsigned char)nombro;
    int 보낸수 = 0;
    while (보낸수 < 1024) {
        int longo = 파일자료쓰기(손님, 보낼것 + 보낸수, sizeof(보낼것) - 보낸수);
        if (longo <= 0) return 5;
        보낸수 += longo;
    }
    if (파일자료쓰기(손님, 보낼것, 1) != -1 || 오류번호 != 11) return 6;
    /* 상대가 닫아도 이미 도착한 자료를 모두 읽은 뒤 EOF가 된다. */
    파일닫기(손님);
    int 받은수 = 0;
    while (받은수 < 보낸수) {
        int longo = 파일자료읽기(Konekti, 받은것 + 받은수, sizeof(받은것) - 받은수);
        if (longo <= 0) return 7;
        받은수 += longo;
    }
    for (int nombro = 0; nombro < 받은수; nombro++) if (받은것[nombro] != 보낼것[nombro]) return 8;
    if (파일자료읽기(Konekti, 받은것, 1) != 0) return 9;
    if (파일자료쓰기(Konekti, 보낼것, 1) != -1 || 오류번호 != 32) return 10;
    파일닫기(Konekti); 파일닫기(Servilo);
    const char rezulto[] = "C posix-kor 연결형 interkomunikiĝo PASS\n";
    파일자료쓰기(1, rezulto, sizeof(rezulto) - 1);
    return 0;
}
