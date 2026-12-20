#include "Plik_ABI.h"
// 이 기호는 ARM64 AOT 변환기가 Java 메서드의 AAPCS64 래퍼로 만든다.
extern int32_t jfs_path_start(int32_t);
extern int32_t jfs_path_byte(int32_t, int32_t);
extern int32_t jfs_open(int32_t);
extern int32_t jfs_read(int32_t);
extern int32_t jfs_write(int32_t, int32_t);
extern int32_t jfs_close(int32_t);
extern int32_t jfs_seek(int32_t, int32_t, int32_t);
extern int32_t jfs_unlink(void);
extern int32_t jfs_truncate(int32_t, int32_t);
extern int32_t jfs_size(int32_t);

static int result(int WARTOŚĆ) {
    if (WARTOŚĆ < 0) { numer_błędu = -WARTOŚĆ; return -1; }
    return WARTOŚĆ;
}
static int przekażŚcieżkęDoJądra(const char *ścieżka_2) {
    if (!ścieżka_2) return result(-14);
    size_t długość_WARTOŚĆ = 0;
    while (długość_WARTOŚĆ < 64 && ścieżka_2[długość_WARTOŚĆ]) długość_WARTOŚĆ++;
    if (result(jfs_path_start((int32_t)długość_WARTOŚĆ)) < 0) return -1;
    for (size_t indeks_dolny_WARTOŚĆ = 0; indeks_dolny_WARTOŚĆ < długość_WARTOŚĆ; indeks_dolny_WARTOŚĆ++)
        if (result(jfs_path_byte(indeks_dolny_WARTOŚĆ, (unsigned char)ścieżka_2[indeks_dolny_WARTOŚĆ])) < 0) return -1;
    return 0;
}
int otwarty_Plik(const char *ścieżka_2, int otwarty_Ustawienia, ...) {
    // bieżący_towar 파일에는 uprawnienia 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (przekażŚcieżkęDoJądra(ścieżka_2) < 0) return -1;
    return result(jfs_open(otwarty_Ustawienia));
}
입출력결과형 파일자료읽기(int Plik_deskryptor, void *dane, size_t bajt_ILE_LICZB) {
    if (bajt_ILE_LICZB > INTPTR_MAX) return result(-22);
    if (!dane && bajt_ILE_LICZB) return result(-14);
    if (!bajt_ILE_LICZB) return result(jfs_seek(Plik_deskryptor, 0, 1)) < 0 ? -1 : 0;
    unsigned char *dane_stanowisko = dane;
    size_t Wykonane_ILE_LICZB = 0;
    while (Wykonane_ILE_LICZB < bajt_ILE_LICZB) {
        int WARTOŚĆ = jfs_read(Plik_deskryptor);
        if (WARTOŚĆ < 0) return Wykonane_ILE_LICZB ? (입출력결과형)Wykonane_ILE_LICZB : result(WARTOŚĆ);
        if (WARTOŚĆ == 256) break;
        dane_stanowisko[Wykonane_ILE_LICZB++] = WARTOŚĆ;
    }
    return Wykonane_ILE_LICZB;
}
입출력결과형 zapis_Plik_dane(int Plik_deskryptor, const void *dane, size_t bajt_ILE_LICZB) {
    if (bajt_ILE_LICZB > INTPTR_MAX) return result(-22);
    if (!dane && bajt_ILE_LICZB) return result(-14);
    if (!bajt_ILE_LICZB) return result(jfs_seek(Plik_deskryptor, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *dane_stanowisko = dane;
    size_t Wykonane_ILE_LICZB = 0;
    while (Wykonane_ILE_LICZB < bajt_ILE_LICZB) {
        int WARTOŚĆ = jfs_write(Plik_deskryptor, dane_stanowisko[Wykonane_ILE_LICZB]);
        if (WARTOŚĆ < 0) return Wykonane_ILE_LICZB ? (입출력결과형)Wykonane_ILE_LICZB : result(WARTOŚĆ);
        Wykonane_ILE_LICZB++;
    }
    return Wykonane_ILE_LICZB;
}
int Zamknij_Plik(int Plik_deskryptor) { return result(jfs_close(Plik_deskryptor)); }
Plik_przesunąć_TYP szukać_Plik(int Plik_deskryptor, Plik_przesunąć_TYP przesunąć_WARTOŚĆ_450fc799, int szukać_źródło) {
    if (przesunąć_WARTOŚĆ_450fc799 < -16384 || przesunąć_WARTOŚĆ_450fc799 > 16384) return result(-22);
    return result(jfs_seek(Plik_deskryptor, (int32_t)przesunąć_WARTOŚĆ_450fc799, szukać_źródło));
}
int usuń_Plik_wpis_nazwa(const char *ścieżka_2) { return przekażŚcieżkęDoJądra(ścieżka_2) < 0 ? -1 : result(jfs_unlink()); }
int set_Plik_długość(int Plik_deskryptor, Plik_przesunąć_TYP Rozmiar) {
    if (Rozmiar < 0 || Rozmiar > 16384) return result(-22);
    return result(jfs_truncate(Plik_deskryptor, (int32_t)Rozmiar));
}
int przekazywać_Files(int Plik_deskryptor) {
    if (result(jfs_size(Plik_deskryptor)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FAŁSZ_WARTOŚĆ 응답하지 않는다.
}
int rozmiar_pliku(int Plik_deskryptor) { return result(jfs_size(Plik_deskryptor)); }

/* nazwa_pliku 함수도 독립된 polski FUNKCJA_WARTOŚĆ 심볼로 제공한다. */
int pk_open(const char *ścieżka_2,int metoda_tryb,...) { return otwarty_Plik(ścieżka_2,metoda_tryb); }
입출력결과형 pk_read(int nazwa_pliku,void *dane,size_t towar_ILE_LICZB) { return 파일자료읽기(nazwa_pliku,dane,towar_ILE_LICZB); }
입출력결과형 pk_write(int nazwa_pliku,const void *dane,size_t towar_ILE_LICZB) { return zapis_Plik_dane(nazwa_pliku,dane,towar_ILE_LICZB); }
int pk_close(int nazwa_pliku) { return Zamknij_Plik(nazwa_pliku); }
Plik_przesunąć_TYP pk_lseek(int nazwa_pliku,Plik_przesunąć_TYP dystans,int Project_korzeń) { return szukać_Plik(nazwa_pliku,dystans,Project_korzeń); }
int pk_unlink(const char *ścieżka_2) { return usuń_Plik_wpis_nazwa(ścieżka_2); }
int pk_ftruncate(int nazwa_pliku,Plik_przesunąć_TYP Rozmiar) { return set_Plik_długość(nazwa_pliku,Rozmiar); }
int pk_fsync(int nazwa_pliku) { return przekazywać_Files(nazwa_pliku); }
int pk_size(int nazwa_pliku) { return rozmiar_pliku(nazwa_pliku); }
