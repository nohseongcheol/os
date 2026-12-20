#include "파일규약.h"
int HASI_erabiltzaile_aplik(int Argumentuak) {
    (void)Argumentuak;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int Dokumentazioa = ireki_fitxategi("C인사.txt", irakurri_idatzi | 없으면만들기 | 내용비우기, 0600);
    if (Dokumentazioa < 0) return 1;
    입출력결과형 기록한수 = idatzi_fitxategi_datuak(Dokumentazioa, 인사말, sizeof(인사말) - 1);
    itxi_fitxategi(Dokumentazioa);
    idatzi_fitxategi_datuak(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
