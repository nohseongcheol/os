// 동일 Ikinyarwanda 헤더를 사용하는 별도 EL0 isomero. intima_agaciro 직접 호출판과 혼합 금지.
#include "파일규약.h"
#include "호출.h"
#include "통신규약.h"
static int kodi_y_ikosa;
int *pk_errno_location(void) { return &kodi_y_ikosa; }
static intptr_t 결과검사(intptr_t Igisubizo) { if (Igisubizo < 0) { kodi_y_ikosa = -Igisubizo; return -1; } return Igisubizo; }
int pk_open(const char *Inzira, int kurema_Amagenamiterere, ...) { return 결과검사(사용자호출(3, (uintptr_t)Inzira, kurema_Amagenamiterere, 0, 0, 0, 0)); }
입출력결과형 pk_read(int fd, void *p, size_t n) { return 결과검사(사용자호출(2, fd, (uintptr_t)p, n, 0, 0, 0)); }
입출력결과형 pk_write(int fd, const void *p, size_t n) { return 결과검사(사용자호출(1, fd, (uintptr_t)p, n, 0, 0, 0)); }
int pk_close(int fd) { return 결과검사(사용자호출(4, fd, 0, 0, 0, 0, 0)); }
파일위치형 pk_lseek(int fd, 파일위치형 Ofuseti_agaciro, int origin) { return 결과검사(사용자호출(5, fd, Ofuseti_agaciro, origin, 0, 0, 0)); }
int pk_unlink(const char *Inzira) { return 결과검사(사용자호출(11, (uintptr_t)Inzira, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int fd, 파일위치형 Ingano) { return 결과검사(사용자호출(10, fd, Ingano, 0, 0, 0, 0)); }
int pk_fsync(int fd) { return 결과검사(사용자호출(12, fd, 0, 0, 0, 0, 0)); }
int pk_size(int fd) { return 결과검사(사용자호출(9, fd, 0, 0, 0, 0, 0)); }
int pk_socket(int aderesi_Umuryango, int type, int iyimura_porotokore) { return 결과검사(사용자호출(32, aderesi_Umuryango, type, iyimura_porotokore, 0, 0, 0)); }
int pk_bind(int fd, const struct pk_sockaddr *aderesi, pk_socklen_t uburebure_agaciro) {
    return 결과검사(사용자호출(33, fd, (uintptr_t)aderesi, uburebure_agaciro, 0, 0, 0));
}
intptr_t pk_sendto(int fd, const void *amakurushingiro, size_t count, int Amagenamiterere, const struct pk_sockaddr *aderesi, pk_socklen_t uburebure_agaciro) {
    return 결과검사(사용자호출(34, fd, (uintptr_t)amakurushingiro, count, Amagenamiterere, (uintptr_t)aderesi, uburebure_agaciro));
}
intptr_t pk_recvfrom(int fd, void *amakurushingiro, size_t count, int Amagenamiterere, struct pk_sockaddr *aderesi, pk_socklen_t *uburebure_agaciro) {
    return 결과검사(사용자호출(35, fd, (uintptr_t)amakurushingiro, count, Amagenamiterere, (uintptr_t)aderesi, (uintptr_t)uburebure_agaciro));
}
int pk_getsockname(int fd, struct pk_sockaddr *aderesi, pk_socklen_t *uburebure_agaciro) {
    return 결과검사(사용자호출(36, fd, (uintptr_t)aderesi, (uintptr_t)uburebure_agaciro, 0, 0, 0));
}
int pk_connect(int fd,const struct pk_sockaddr *aderesi,pk_socklen_t uburebure_agaciro){return 결과검사(사용자호출(37,fd,(uintptr_t)aderesi,uburebure_agaciro,0,0,0));}
int pk_listen(int fd,int backlog){return 결과검사(사용자호출(38,fd,backlog,0,0,0,0));}
int pk_accept(int fd,struct pk_sockaddr *aderesi,pk_socklen_t *uburebure_agaciro){return 결과검사(사용자호출(39,fd,(uintptr_t)aderesi,(uintptr_t)uburebure_agaciro,0,0,0));}

/* Ikinyarwanda 공개 함수의 nyakuri_amakurushingiro EL0 구현. 구조체는 SVC에서 kopi_agaciro·검증한다. */
int 통신종단점만들기(int aderesi_Umuryango,int 통신방식,int iyimura_porotokore) {
    return 결과검사(사용자호출(32,aderesi_Umuryango,통신방식,iyimura_porotokore,0,0,0));
}
int BIND_aderesi(int 종단,const struct 통신주소 *aderesi,통신주소길이형 uburebure_agaciro) {
    return 결과검사(사용자호출(33,종단,(uintptr_t)aderesi,uburebure_agaciro,0,0,0));
}
intptr_t 자료전문보내기(int 종단,const void *amakurushingiro,size_t 개수,int ihitamo_agaciro,const struct 통신주소 *aderesi,통신주소길이형 uburebure_agaciro) {
    return 결과검사(사용자호출(34,종단,(uintptr_t)amakurushingiro,개수,ihitamo_agaciro,(uintptr_t)aderesi,uburebure_agaciro));
}
intptr_t 자료전문받기(int 종단,void *amakurushingiro,size_t 개수,int ihitamo_agaciro,struct 통신주소 *aderesi,통신주소길이형 *uburebure_agaciro) {
    return 결과검사(사용자호출(35,종단,(uintptr_t)amakurushingiro,개수,ihitamo_agaciro,(uintptr_t)aderesi,(uintptr_t)uburebure_agaciro));
}
int 통신주소읽기(int 종단,struct 통신주소 *aderesi,통신주소길이형 *uburebure_agaciro) {
    return 결과검사(사용자호출(36,종단,(uintptr_t)aderesi,(uintptr_t)uburebure_agaciro,0,0,0));
}
int Guhuza_Urusobemiyoboro(int 종단,const struct 통신주소 *aderesi,통신주소길이형 uburebure_agaciro) {
    return 결과검사(사용자호출(37,종단,(uintptr_t)aderesi,uburebure_agaciro,0,0,0));
}
int 통신연결기다리기(int 종단,int 대기수) {
    return 결과검사(사용자호출(38,종단,대기수,0,0,0,0));
}
int kwemera_ukwihuza_ku_rusobemiyoboro(int 종단,struct 통신주소 *aderesi,통신주소길이형 *uburebure_agaciro) {
    return 결과검사(사용자호출(39,종단,(uintptr_t)aderesi,(uintptr_t)uburebure_agaciro,0,0,0));
}

/* Idosiye 함수도 독립된 Ikinyarwanda FUNCTION_agaciro 심볼로 제공한다. */
int kurema_dosiye(const char *Inzira,int uburyo_uburyo,...) { return 결과검사(사용자호출(3,(uintptr_t)Inzira,uburyo_uburyo,0,0,0,0)); }
입출력결과형 파일자료읽기(int Idosiye,void *amakurushingiro,size_t 개수) { return 결과검사(사용자호출(2,Idosiye,(uintptr_t)amakurushingiro,개수,0,0,0)); }
입출력결과형 kwandika_dosiye_amakurushingiro(int Idosiye,const void *amakurushingiro,size_t 개수) { return 결과검사(사용자호출(1,Idosiye,(uintptr_t)amakurushingiro,개수,0,0,0)); }
int gufunga_dosiye(int Idosiye) { return 결과검사(사용자호출(4,Idosiye,0,0,0,0,0)); }
파일위치형 파일위치옮기기(int Idosiye,파일위치형 거리,int 기준) { return 결과검사(사용자호출(5,Idosiye,거리,기준,0,0,0)); }
int gukuramo_dosiye_icyinjizwa_izina(const char *Inzira) { return 결과검사(사용자호출(11,(uintptr_t)Inzira,0,0,0,0,0)); }
int itsinda_dosiye_uburebure(int Idosiye,파일위치형 Ingano) { return 결과검사(사용자호출(10,Idosiye,Ingano,0,0,0,0)); }
int 파일저장확정(int Idosiye) { return 결과검사(사용자호출(12,Idosiye,0,0,0,0,0)); }
int dosiye_ingano(int Idosiye) { return 결과검사(사용자호출(9,Idosiye,0,0,0,0,0)); }
