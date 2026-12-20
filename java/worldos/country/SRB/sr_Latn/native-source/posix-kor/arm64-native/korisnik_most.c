// 동일 한국어 헤더를 사용하는 별도 EL0 biblioteka. jezgro_VALUE 직접 호출판과 혼합 금지.
#include "파일규약.h"
#include "호출.h"
#include "통신규약.h"
static int kôd_greške;
int *pk_errno_location(void) { return &kôd_greške; }
static intptr_t 결과검사(intptr_t KR) { if (KR < 0) { kôd_greške = -KR; return -1; } return KR; }
int pk_open(const char *putanja, int otvoren_Postavke, ...) { return 결과검사(사용자호출(3, (uintptr_t)putanja, otvoren_Postavke, 0, 0, 0, 0)); }
입출력결과형 pk_read(int fd, void *podaci_pozicija, size_t n) { return 결과검사(사용자호출(2, fd, (uintptr_t)podaci_pozicija, n, 0, 0, 0)); }
입출력결과형 pk_write(int fd, const void *podaci_pozicija, size_t n) { return 결과검사(사용자호출(1, fd, (uintptr_t)podaci_pozicija, n, 0, 0, 0)); }
int pk_close(int fd) { return 결과검사(사용자호출(4, fd, 0, 0, 0, 0, 0)); }
Datoteka_Pomak_tip pk_lseek(int fd, Datoteka_Pomak_tip Pomak_VALUE, int origin) { return 결과검사(사용자호출(5, fd, Pomak_VALUE, origin, 0, 0, 0)); }
int pk_unlink(const char *putanja) { return 결과검사(사용자호출(11, (uintptr_t)putanja, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int fd, Datoteka_Pomak_tip promeniti_veličinu) { return 결과검사(사용자호출(10, fd, promeniti_veličinu, 0, 0, 0, 0)); }
int pk_fsync(int fd) { return 결과검사(사용자호출(12, fd, 0, 0, 0, 0, 0)); }
int pk_size(int fd) { return 결과검사(사용자호출(9, fd, 0, 0, 0, 0, 0)); }
int pk_socket(int adresa_Porodica, int type, int prenos_protokol) { return 결과검사(사용자호출(32, adresa_Porodica, type, prenos_protokol, 0, 0, 0)); }
int pk_bind(int fd, const struct pk_sockaddr *adresa, pk_socklen_t length) {
    return 결과검사(사용자호출(33, fd, (uintptr_t)adresa, length, 0, 0, 0));
}
intptr_t pk_sendto(int fd, const void *podaci, size_t bajt_COUNT, int Postavke, const struct pk_sockaddr *adresa, pk_socklen_t length) {
    return 결과검사(사용자호출(34, fd, (uintptr_t)podaci, bajt_COUNT, Postavke, (uintptr_t)adresa, length));
}
intptr_t pk_recvfrom(int fd, void *podaci, size_t bajt_COUNT, int Postavke, struct pk_sockaddr *adresa, pk_socklen_t *length) {
    return 결과검사(사용자호출(35, fd, (uintptr_t)podaci, bajt_COUNT, Postavke, (uintptr_t)adresa, (uintptr_t)length));
}
int pk_getsockname(int fd, struct pk_sockaddr *adresa, pk_socklen_t *length) {
    return 결과검사(사용자호출(36, fd, (uintptr_t)adresa, (uintptr_t)length, 0, 0, 0));
}
int pk_connect(int fd,const struct pk_sockaddr *adresa,pk_socklen_t length){return 결과검사(사용자호출(37,fd,(uintptr_t)adresa,length,0,0,0));}
int pk_listen(int fd,int backlog){return 결과검사(사용자호출(38,fd,backlog,0,0,0,0));}
int pk_accept(int fd,struct pk_sockaddr *adresa,pk_socklen_t *length){return 결과검사(사용자호출(39,fd,(uintptr_t)adresa,(uintptr_t)length,0,0,0));}

/* 한국어 공개 함수의 stvarni_podaci EL0 구현. 구조체는 SVC에서 instanca_VALUE·검증한다. */
int Create_učesnik(int adresa_Porodica,int 통신방식,int prenos_protokol) {
    return 결과검사(사용자호출(32,adresa_Porodica,통신방식,prenos_protokol,0,0,0));
}
int povezati_adresa(int učesnik,const struct 통신주소 *adresa,통신주소길이형 길이) {
    return 결과검사(사용자호출(33,učesnik,(uintptr_t)adresa,길이,0,0,0));
}
intptr_t poslati_datagram_podaci(int učesnik,const void *podaci,size_t stavka_COUNT,int izbor_VALUE,const struct 통신주소 *adresa,통신주소길이형 길이) {
    return 결과검사(사용자호출(34,učesnik,(uintptr_t)podaci,stavka_COUNT,izbor_VALUE,(uintptr_t)adresa,길이));
}
intptr_t primiti_datagram_podaci(int učesnik,void *podaci,size_t stavka_COUNT,int izbor_VALUE,struct 통신주소 *adresa,통신주소길이형 *길이) {
    return 결과검사(사용자호출(35,učesnik,(uintptr_t)podaci,stavka_COUNT,izbor_VALUE,(uintptr_t)adresa,(uintptr_t)길이));
}
int 통신주소읽기(int učesnik,struct 통신주소 *adresa,통신주소길이형 *길이) {
    return 결과검사(사용자호출(36,učesnik,(uintptr_t)adresa,(uintptr_t)길이,0,0,0));
}
int veze_Mreža(int učesnik,const struct 통신주소 *adresa,통신주소길이형 길이) {
    return 결과검사(사용자호출(37,učesnik,(uintptr_t)adresa,길이,0,0,0));
}
int 통신연결기다리기(int učesnik,int 대기수) {
    return 결과검사(사용자호출(38,učesnik,대기수,0,0,0,0));
}
int prihvatiti_mrežna_veza(int učesnik,struct 통신주소 *adresa,통신주소길이형 *길이) {
    return 결과검사(사용자호출(39,učesnik,(uintptr_t)adresa,(uintptr_t)길이,0,0,0));
}

/* Datoteka 함수도 독립된 한국어 FUNCTION_VALUE 심볼로 제공한다. */
int otvoren_Datoteka(const char *putanja,int metod_MODE,...) { return 결과검사(사용자호출(3,(uintptr_t)putanja,metod_MODE,0,0,0,0)); }
입출력결과형 파일자료읽기(int Datoteka,void *podaci,size_t stavka_COUNT) { return 결과검사(사용자호출(2,Datoteka,(uintptr_t)podaci,stavka_COUNT,0,0,0)); }
입출력결과형 파일자료쓰기(int Datoteka,const void *podaci,size_t stavka_COUNT) { return 결과검사(사용자호출(1,Datoteka,(uintptr_t)podaci,stavka_COUNT,0,0,0)); }
int Zatvori_Datoteka(int Datoteka) { return 결과검사(사용자호출(4,Datoteka,0,0,0,0,0)); }
Datoteka_Pomak_tip tražiti_Datoteka(int Datoteka,Datoteka_Pomak_tip 거리,int radnja_koren) { return 결과검사(사용자호출(5,Datoteka,거리,radnja_koren,0,0,0)); }
int ukloniti_Datoteka_stavka_ime(const char *putanja) { return 결과검사(사용자호출(11,(uintptr_t)putanja,0,0,0,0,0)); }
int 파일길이정하기(int Datoteka,Datoteka_Pomak_tip promeniti_veličinu) { return 결과검사(사용자호출(10,Datoteka,promeniti_veličinu,0,0,0,0)); }
int izvršavanje_skladište_datoteka(int Datoteka) { return 결과검사(사용자호출(12,Datoteka,0,0,0,0,0)); }
int veličina_datoteke(int Datoteka) { return 결과검사(사용자호출(9,Datoteka,0,0,0,0,0)); }
