#include "파일규약.h"
int START_felhasználó_app(int Argumentumok) {
    (void)Argumentumok;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int Dokumentáció = készít_Fájl("C인사.txt", 읽고쓰기 | 없으면만들기 | vág_Tartalom, 0600);
    if (Dokumentáció < 0) return 1;
    입출력결과형 기록한수 = ír_Fájl_adat(Dokumentáció, 인사말, sizeof(인사말) - 1);
    bezár_Fájl(Dokumentáció);
    ír_Fájl_adat(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
