#include "파일규약.h"
int Anza_mtumiaji_programu(int 인수) {
    (void)인수;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int Nyaraka = unda_faili("C인사.txt", soma_andika | 없으면만들기 | 내용비우기, 0600);
    if (Nyaraka < 0) return 1;
    입출력결과형 기록한수 = andika_faili_data(Nyaraka, 인사말, sizeof(인사말) - 1);
    funga_faili(Nyaraka);
    andika_faili_data(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
