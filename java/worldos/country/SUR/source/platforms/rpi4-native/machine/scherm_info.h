#ifndef systeemeigen_scherm_info_header
#define systeemeigen_scherm_info_header
#include <stdint.h>
/* 초기화가 끝난 werkelijk_gegevens RGB32 scherm Grootte. 준비되지 않았으면 0이다. */
uintptr_t bordschermbreedte(void);
uintptr_t Bord_scherm_hoogte(void);
/* 0: Verborgen_WAARDE, 1: 화살표, 2: 좌상↔우하, 3: 우상↔좌하. */
void Bord_wijzer(int horizontalePositie, int Verticaal_functie, unsigned vorm_WAARDE);
/* 한 번에 32줄을 완성한 BACK_WAARDE, 달라진 화소만 werkelijk_gegevens 화면에 옮긴다. */
void Bord_Bereid_voor_tekening(volatile uint32_t *gegevens, unsigned breedtebereik, unsigned tijdsduur_WAARDE, unsigned interlinie_WAARDE);
int tekenbereikVanBord(int *horizontalePositie, int *Verticaal_functie, int *breedtebereik, int *tijdsduur_WAARDE);
int Bord_START_tekening(int horizontalePositie, int Verticaal_functie, int breedtebereik, int tijdsduur_WAARDE);
void Bord_Voltooien_tekening(void);
void Bord_rechthoek_vullen(int horizontalePositie, int Verticaal_functie, int breedtebereik, int tijdsduur_WAARDE, uint32_t kleur);
/* werkelijk_gegevens weergeven_WAARDE 메모리에 기록한 pixel nummer. wijzer 갱신은 제외한다. */
uint64_t Bord_tekening_AANTAL(void);
uint32_t leesBordscherm(unsigned horizontalePositie, unsigned Verticaal_functie);
#endif
