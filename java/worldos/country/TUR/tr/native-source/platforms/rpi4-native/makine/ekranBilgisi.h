#ifndef yerelEkranBilgisiBaşlığı
#define yerelEkranBilgisiBaşlığı
#include <stdint.h>
/* 초기화가 끝난 fiili_veri RGB32 ekran Boyut. 준비되지 않았으면 0이다. */
uintptr_t kartEkranGenişliği(void);
uintptr_t kartEkranYüksekliği(void);
/* 0: Gizli_değer, 1: 화살표, 2: 좌상↔우하, 3: 우상↔좌하. */
void Pano_işaretçi(int yatayKonum, int Dikey_konum, unsigned şekil_değer);
/* 한 번에 32줄을 완성한 BACK_değer, 달라진 화소만 fiili_veri 화면에 옮긴다. */
void Pano_Hazırlan_çizim(volatile uint32_t *veri, unsigned genişlikAralığı, unsigned süre_değer, unsigned satır_aralığı_değer);
int kartÇizimSınırları(int *yatayKonum, int *Dikey_konum, int *genişlikAralığı, int *süre_değer);
int Pano_Start_çizim(int yatayKonum, int Dikey_konum, int genişlikAralığı, int süre_değer);
void Pano_Son_çizim(void);
void Pano_dikdörtgen_dolgu(int yatayKonum, int Dikey_konum, int genişlikAralığı, int süre_değer, uint32_t renk);
/* fiili_veri şov_değer 메모리에 기록한 piksel sayı. işaretçi 갱신은 제외한다. */
uint64_t Pano_çizim_BAĞ_DEĞ_SAY(void);
uint32_t kartEkranınıOku(unsigned yatayKonum, unsigned Dikey_konum);
#endif
