// 동일 Latviešu 헤더를 사용하는 별도 EL0 bibliotēka. kodols_VALUE 직접 호출판과 혼합 금지.
#include "파일규약.h"
#include "호출.h"
#include "통신규약.h"
static int kļūdas_kods;
int *pk_errno_location(void) { return &kļūdas_kods; }
static intptr_t 결과검사(intptr_t mērs) { if (mērs < 0) { kļūdas_kods = -mērs; return -1; } return mērs; }
int pk_open(const char *CEĻŠ, int atvērt_Iestatījumi, ...) { return 결과검사(사용자호출(3, (uintptr_t)CEĻŠ, atvērt_Iestatījumi, 0, 0, 0, 0)); }
입출력결과형 pk_read(int fd, void *dati_amats, size_t n) { return 결과검사(사용자호출(2, fd, (uintptr_t)dati_amats, n, 0, 0, 0)); }
입출력결과형 pk_write(int fd, const void *dati_amats, size_t n) { return 결과검사(사용자호출(1, fd, (uintptr_t)dati_amats, n, 0, 0, 0)); }
int pk_close(int fd) { return 결과검사(사용자호출(4, fd, 0, 0, 0, 0, 0)); }
Fails_Nobīde_TYPE pk_lseek(int fd, Fails_Nobīde_TYPE Nobīde_VALUE, int origin) { return 결과검사(사용자호출(5, fd, Nobīde_VALUE, origin, 0, 0, 0)); }
int pk_unlink(const char *CEĻŠ) { return 결과검사(사용자호출(11, (uintptr_t)CEĻŠ, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int fd, Fails_Nobīde_TYPE Izmērs) { return 결과검사(사용자호출(10, fd, Izmērs, 0, 0, 0, 0)); }
int pk_fsync(int fd) { return 결과검사(사용자호출(12, fd, 0, 0, 0, 0, 0)); }
int pk_size(int fd) { return 결과검사(사용자호출(9, fd, 0, 0, 0, 0, 0)); }
int pk_socket(int adrese_saime, int type, int nodot_protokols) { return 결과검사(사용자호출(32, adrese_saime, type, nodot_protokols, 0, 0, 0)); }
int pk_bind(int fd, const struct pk_sockaddr *adrese, pk_socklen_t length) {
    return 결과검사(사용자호출(33, fd, (uintptr_t)adrese, length, 0, 0, 0));
}
intptr_t pk_sendto(int fd, const void *dati, size_t byte_COUNT, int Uzstādījumi, const struct pk_sockaddr *adrese, pk_socklen_t length) {
    return 결과검사(사용자호출(34, fd, (uintptr_t)dati, byte_COUNT, Uzstādījumi, (uintptr_t)adrese, length));
}
intptr_t pk_recvfrom(int fd, void *dati, size_t byte_COUNT, int Uzstādījumi, struct pk_sockaddr *adrese, pk_socklen_t *length) {
    return 결과검사(사용자호출(35, fd, (uintptr_t)dati, byte_COUNT, Uzstādījumi, (uintptr_t)adrese, (uintptr_t)length));
}
int pk_getsockname(int fd, struct pk_sockaddr *adrese, pk_socklen_t *length) {
    return 결과검사(사용자호출(36, fd, (uintptr_t)adrese, (uintptr_t)length, 0, 0, 0));
}
int pk_connect(int fd,const struct pk_sockaddr *adrese,pk_socklen_t length){return 결과검사(사용자호출(37,fd,(uintptr_t)adrese,length,0,0,0));}
int pk_listen(int fd,int Gaidu_COUNT){return 결과검사(사용자호출(38,fd,Gaidu_COUNT,0,0,0,0));}
int pk_accept(int fd,struct pk_sockaddr *adrese,pk_socklen_t *length){return 결과검사(사용자호출(39,fd,(uintptr_t)adrese,(uintptr_t)length,0,0,0));}

/* Latviešu 공개 함수의 faktisks_dati EL0 구현. 구조체는 SVC에서 kopēt_VALUE·검증한다. */
int atvērt_dalībnieks(int adrese_saime,int 통신방식,int nodot_protokols) {
    return 결과검사(사용자호출(32,adrese_saime,통신방식,nodot_protokols,0,0,0));
}
int BIND_adrese(int dalībnieks,const struct 통신주소 *adrese,통신주소길이형 garums) {
    return 결과검사(사용자호출(33,dalībnieks,(uintptr_t)adrese,garums,0,0,0));
}
intptr_t sūtīt_datogramma_dati(int dalībnieks,const void *dati,size_t krājums_COUNT,int atlase_VALUE,const struct 통신주소 *adrese,통신주소길이형 garums) {
    return 결과검사(사용자호출(34,dalībnieks,(uintptr_t)dati,krājums_COUNT,atlase_VALUE,(uintptr_t)adrese,garums));
}
intptr_t saņemt_datogramma_dati(int dalībnieks,void *dati,size_t krājums_COUNT,int atlase_VALUE,struct 통신주소 *adrese,통신주소길이형 *garums) {
    return 결과검사(사용자호출(35,dalībnieks,(uintptr_t)dati,krājums_COUNT,atlase_VALUE,(uintptr_t)adrese,(uintptr_t)garums));
}
int 통신주소읽기(int dalībnieks,struct 통신주소 *adrese,통신주소길이형 *garums) {
    return 결과검사(사용자호출(36,dalībnieks,(uintptr_t)adrese,(uintptr_t)garums,0,0,0));
}
int saziņa_tīkls(int dalībnieks,const struct 통신주소 *adrese,통신주소길이형 garums) {
    return 결과검사(사용자호출(37,dalībnieks,(uintptr_t)adrese,garums,0,0,0));
}
int 통신연결기다리기(int dalībnieks,int Gaidu_COUNT) {
    return 결과검사(사용자호출(38,dalībnieks,Gaidu_COUNT,0,0,0,0));
}
int akceptēt_tīkla_savienojums(int dalībnieks,struct 통신주소 *adrese,통신주소길이형 *garums) {
    return 결과검사(사용자호출(39,dalībnieks,(uintptr_t)adrese,(uintptr_t)garums,0,0,0));
}

/* Fails 함수도 독립된 Latviešu FUNCTION_VALUE 심볼로 제공한다. */
int atvērt_Fails(const char *CEĻŠ,int metode_MODE,...) { return 결과검사(사용자호출(3,(uintptr_t)CEĻŠ,metode_MODE,0,0,0,0)); }
입출력결과형 파일자료읽기(int Fails,void *dati,size_t krājums_COUNT) { return 결과검사(사용자호출(2,Fails,(uintptr_t)dati,krājums_COUNT,0,0,0)); }
입출력결과형 rakstīšana_Fails_dati(int Fails,const void *dati,size_t krājums_COUNT) { return 결과검사(사용자호출(1,Fails,(uintptr_t)dati,krājums_COUNT,0,0,0)); }
int Aizvērt_Fails(int Fails) { return 결과검사(사용자호출(4,Fails,0,0,0,0,0)); }
Fails_Nobīde_TYPE meklēt_Fails(int Fails,Fails_Nobīde_TYPE atstatums,int Project_sakne) { return 결과검사(사용자호출(5,Fails,atstatums,Project_sakne,0,0,0)); }
int noņemt_Fails_ievade_nosaukums(const char *CEĻŠ) { return 결과검사(사용자호출(11,(uintptr_t)CEĻŠ,0,0,0,0,0)); }
int 파일길이정하기(int Fails,Fails_Nobīde_TYPE Izmērs) { return 결과검사(사용자호출(10,Fails,Izmērs,0,0,0,0)); }
int izpilde_failu_krātuve(int Fails) { return 결과검사(사용자호출(12,Fails,0,0,0,0,0)); }
int faila_lielums(int Fails) { return 결과검사(사용자호출(9,Fails,0,0,0,0,0)); }
