#include "파일규약.h"
int START_användare_app(int argument) {
    (void)argument;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int Dokumentation = skapa_fil("C인사.txt", läsa_skriva | 없으면만들기 | trimma_Innehåll, 0600);
    if (Dokumentation < 0) return 1;
    입출력결과형 기록한수 = skriva_fil_data(Dokumentation, 인사말, sizeof(인사말) - 1);
    Stäng_fil(Dokumentation);
    skriva_fil_data(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
