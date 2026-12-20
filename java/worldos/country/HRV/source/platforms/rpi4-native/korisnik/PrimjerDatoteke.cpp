#include "파일규약.h"
#include "호출.h"
static int 초기화값;
static volatile int 초기화씨 = 72;
static volatile double plutajući_p_početno_unijeti = 1.25;
static int 소멸횟수;
struct 초기화시험 { 초기화시험() { 초기화값 = 초기화씨 + 1; } } 정적초기화;
class Automatski_Datoteka {
    int INDEX;
public:
    explicit Automatski_Datoteka(const char *Ime) : INDEX(otvoreno_Datoteka(Ime, 읽고쓰기 | 없으면만들기 | skratiti_Sadržaj, 0600)) {}
    ~Automatski_Datoteka() { if (INDEX >= 0) Zatvori_Datoteka(INDEX); 소멸횟수++; }
    int 서술자() const { return INDEX; }
};
extern "C" int START_korisnik_program(int) {
    if (초기화값 != 73 || 사용자호출(0, 0, 0, 0, 0, 0, 0) != 1) return 1;
    double plutajući_p_VALUE = plutajući_p_početno_unijeti * 2.0 + 0.5;
    if (사용자호출(0, 0, 0, 0, 0, 0, 0) != 1 || plutajući_p_VALUE != 3.0) return 16;
    static const char Sadržaj_VALUE[] = "EL0 C++ → posix-kor → Java Datoteka · 안녕하세요 😀\n";
    char pročitanaVrijednost[sizeof(Sadržaj_VALUE)] = {};
    {
        Automatski_Datoteka Datoteka("korisnik.txt");
        int INDEX = Datoteka.서술자();
        if (INDEX < 0 || zapisivanje_Datoteka_podaci(INDEX, Sadržaj_VALUE, sizeof(Sadržaj_VALUE)) != sizeof(Sadržaj_VALUE)) return 2;
        if (tražiti_Datoteka(INDEX, 0, 처음기준) || 파일자료읽기(INDEX, pročitanaVrijednost, sizeof(pročitanaVrijednost)) != sizeof(pročitanaVrijednost)) return 3;
        for (unsigned 순번 = 0; 순번 < sizeof(Sadržaj_VALUE); 순번++) if (pročitanaVrijednost[순번] != Sadržaj_VALUE[순번]) return 4;
    }
    if (소멸횟수 != 1) return 5;
    if (zapisivanje_Datoteka_podaci(1, Sadržaj_VALUE, sizeof(Sadržaj_VALUE) - 1) != sizeof(Sadržaj_VALUE) - 1) return 6;
    uintptr_t 바닥 = korisnik_Memorija_završiti_razgovor(0);
    if (바닥 != 0x02c00000 || korisnik_Memorija_završiti_razgovor(바닥 + 8192) != (intptr_t)(바닥 + 8192)) return 7;
    volatile unsigned char *Memorija_VALUE = (volatile unsigned char *)바닥;
    if (Memorija_VALUE[0] || Memorija_VALUE[8191]) return 8;
    Memorija_VALUE[8191] = 137;
    if (korisnik_Memorija_završiti_razgovor(바닥) != (intptr_t)바닥 || korisnik_Memorija_završiti_razgovor(바닥 + 8192) != (intptr_t)(바닥 + 8192) || Memorija_VALUE[8191]) return 9;
    // 잘못된 korisnik pokazivač/번호는 오류이며 커널을 중단하지 않는다.
    if (zapisivanje_Datoteka_podaci(1, (const void *)0x80000, 8) != -1 || broj_pogreške != 14) return 10;
    if (파일자료읽기(0, (void *)Sadržaj_VALUE, 1) != -1 || broj_pogreške != 14) return 11;
    if (사용자호출(999, 0, 0, 0, 0, 0, 0) != -38) return 12;
    intptr_t 화면폭 = 화면너비읽기(), 화면길이 = 화면높이읽기();
    if (화면폭 <= 0 || 화면길이 <= 0 || 사용자호출(13, 화면폭-1, 화면길이-1, 0, 2, 2, 0) != -22) return 13;
    if (화면사각형(470, 310, 80, 60, 0x40c050)) return 14;
    // 프로세스 Izlaz_program 시 열린 서술자가 자동 정리되어야 한다.
    if (otvoreno_Datoteka("korisnik.txt", samo_za_čitanje_VALUE) < 0) return 15;
    return 0;
}
