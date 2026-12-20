// 동일 한국어 헤더를 사용하는 별도 EL0 bibliotek. kjerne_VALUE 직접 호출판과 혼합 금지.
#include "파일규약.h"
#include "호출.h"
#include "통신규약.h"
static int feilkode;
int *pk_errno_location(void) { return &feilkode; }
static intptr_t 결과검사(intptr_t forretningsmål) { if (forretningsmål < 0) { feilkode = -forretningsmål; return -1; } return forretningsmål; }
int pk_open(const char *STIGE, int opne_Innstillingar, ...) { return 결과검사(사용자호출(3, (uintptr_t)STIGE, opne_Innstillingar, 0, 0, 0, 0)); }
입출력결과형 pk_read(int fd, void *data_plassere, size_t n) { return 결과검사(사용자호출(2, fd, (uintptr_t)data_plassere, n, 0, 0, 0)); }
입출력결과형 pk_write(int fd, const void *data_plassere, size_t n) { return 결과검사(사용자호출(1, fd, (uintptr_t)data_plassere, n, 0, 0, 0)); }
int pk_close(int fd) { return 결과검사(사용자호출(4, fd, 0, 0, 0, 0, 0)); }
fil_OFFSET_TYPE pk_lseek(int fd, fil_OFFSET_TYPE OFFSET_VALUE, int søk_nullpunkt) { return 결과검사(사용자호출(5, fd, OFFSET_VALUE, søk_nullpunkt, 0, 0, 0)); }
int pk_unlink(const char *STIGE) { return 결과검사(사용자호출(11, (uintptr_t)STIGE, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int fd, fil_OFFSET_TYPE Storleik) { return 결과검사(사용자호출(10, fd, Storleik, 0, 0, 0, 0)); }
int pk_fsync(int fd) { return 결과검사(사용자호출(12, fd, 0, 0, 0, 0, 0)); }
int pk_size(int fd) { return 결과검사(사용자호출(9, fd, 0, 0, 0, 0, 0)); }
int pk_socket(int ADDRESS_Familie, int type, int Overfør_protokoll) { return 결과검사(사용자호출(32, ADDRESS_Familie, type, Overfør_protokoll, 0, 0, 0)); }
int pk_bind(int fd, const struct pk_sockaddr *ADDRESS, pk_socklen_t lengd_VALUE) {
    return 결과검사(사용자호출(33, fd, (uintptr_t)ADDRESS, lengd_VALUE, 0, 0, 0));
}
intptr_t pk_sendto(int fd, const void *data, size_t byte_COUNT, int Innstillingar, const struct pk_sockaddr *ADDRESS, pk_socklen_t lengd_VALUE) {
    return 결과검사(사용자호출(34, fd, (uintptr_t)data, byte_COUNT, Innstillingar, (uintptr_t)ADDRESS, lengd_VALUE));
}
intptr_t pk_recvfrom(int fd, void *data, size_t byte_COUNT, int Innstillingar, struct pk_sockaddr *ADDRESS, pk_socklen_t *lengd_VALUE) {
    return 결과검사(사용자호출(35, fd, (uintptr_t)data, byte_COUNT, Innstillingar, (uintptr_t)ADDRESS, (uintptr_t)lengd_VALUE));
}
int pk_getsockname(int fd, struct pk_sockaddr *ADDRESS, pk_socklen_t *lengd_VALUE) {
    return 결과검사(사용자호출(36, fd, (uintptr_t)ADDRESS, (uintptr_t)lengd_VALUE, 0, 0, 0));
}
int pk_connect(int fd,const struct pk_sockaddr *ADDRESS,pk_socklen_t lengd_VALUE){return 결과검사(사용자호출(37,fd,(uintptr_t)ADDRESS,lengd_VALUE,0,0,0));}
int pk_listen(int fd,int Ventar_COUNT){return 결과검사(사용자호출(38,fd,Ventar_COUNT,0,0,0,0));}
int pk_accept(int fd,struct pk_sockaddr *ADDRESS,pk_socklen_t *lengd_VALUE){return 결과검사(사용자호출(39,fd,(uintptr_t)ADDRESS,(uintptr_t)lengd_VALUE,0,0,0));}

/* 한국어 공개 함수의 faktisk_data EL0 gjennomføring. 구조체는 SVC에서 kopiere_VALUE·검증한다. */
int Opprett_endepunkt(int ADDRESS_Familie,int 통신방식,int Overfør_protokoll) {
    return 결과검사(사용자호출(32,ADDRESS_Familie,통신방식,Overfør_protokoll,0,0,0));
}
int BIND_ADDRESS(int endepunkt,const struct 통신주소 *ADDRESS,통신주소길이형 lengd_VALUE) {
    return 결과검사(사용자호출(33,endepunkt,(uintptr_t)ADDRESS,lengd_VALUE,0,0,0));
}
intptr_t 자료전문보내기(int endepunkt,const void *data,size_t vare_COUNT,int merkt_område_VALUE,const struct 통신주소 *ADDRESS,통신주소길이형 lengd_VALUE) {
    return 결과검사(사용자호출(34,endepunkt,(uintptr_t)data,vare_COUNT,merkt_område_VALUE,(uintptr_t)ADDRESS,lengd_VALUE));
}
intptr_t 자료전문받기(int endepunkt,void *data,size_t vare_COUNT,int merkt_område_VALUE,struct 통신주소 *ADDRESS,통신주소길이형 *lengd_VALUE) {
    return 결과검사(사용자호출(35,endepunkt,(uintptr_t)data,vare_COUNT,merkt_område_VALUE,(uintptr_t)ADDRESS,(uintptr_t)lengd_VALUE));
}
int 통신주소읽기(int endepunkt,struct 통신주소 *ADDRESS,통신주소길이형 *lengd_VALUE) {
    return 결과검사(사용자호출(36,endepunkt,(uintptr_t)ADDRESS,(uintptr_t)lengd_VALUE,0,0,0));
}
int KOPLE_TIL_Nettverk(int endepunkt,const struct 통신주소 *ADDRESS,통신주소길이형 lengd_VALUE) {
    return 결과검사(사용자호출(37,endepunkt,(uintptr_t)ADDRESS,lengd_VALUE,0,0,0));
}
int 통신연결기다리기(int endepunkt,int Ventar_COUNT) {
    return 결과검사(사용자호출(38,endepunkt,Ventar_COUNT,0,0,0,0));
}
int godta_nettverkstilkopling(int endepunkt,struct 통신주소 *ADDRESS,통신주소길이형 *lengd_VALUE) {
    return 결과검사(사용자호출(39,endepunkt,(uintptr_t)ADDRESS,(uintptr_t)lengd_VALUE,0,0,0));
}

/* Fil 함수도 독립된 한국어 FUNCTION_VALUE 심볼로 제공한다. */
int opne_fil(const char *STIGE,int metode_MODE,...) { return 결과검사(사용자호출(3,(uintptr_t)STIGE,metode_MODE,0,0,0,0)); }
입출력결과형 파일자료읽기(int Fil,void *data,size_t vare_COUNT) { return 결과검사(사용자호출(2,Fil,(uintptr_t)data,vare_COUNT,0,0,0)); }
입출력결과형 skrive_fil_data(int Fil,const void *data,size_t vare_COUNT) { return 결과검사(사용자호출(1,Fil,(uintptr_t)data,vare_COUNT,0,0,0)); }
int Lukk_fil(int Fil) { return 결과검사(사용자호출(4,Fil,0,0,0,0,0)); }
fil_OFFSET_TYPE søk_fil(int Fil,fil_OFFSET_TYPE avstand,int spegle_rot) { return 결과검사(사용자호출(5,Fil,avstand,spegle_rot,0,0,0)); }
int fjerne_fil_oppføring_namn(const char *STIGE) { return 결과검사(사용자호출(11,(uintptr_t)STIGE,0,0,0,0,0)); }
int sett_fil_lengd(int Fil,fil_OFFSET_TYPE Storleik) { return 결과검사(사용자호출(10,Fil,Storleik,0,0,0,0)); }
int 파일저장확정(int Fil) { return 결과검사(사용자호출(12,Fil,0,0,0,0,0)); }
int fil_endre_storleik(int Fil) { return 결과검사(사용자호출(9,Fil,0,0,0,0,0)); }
