// 동일 한국어 헤더를 사용하는 별도 EL0 tukisiurvik. kernel_atuutilik 직접 호출판과 혼합 금지.
#include "파일규약.h"
#include "호출.h"
#include "통신규약.h"
static int tammarniup_nalunaikkutaa;
int *pk_errno_location(void) { return &tammarniup_nalunaikkutaa; }
static intptr_t 결과검사(intptr_t 결과) { if (결과 < 0) { tammarniup_nalunaikkutaa = -결과; return -1; } return 결과; }
int pk_open(const char *aqqut, int flags, ...) { return 결과검사(사용자호출(3, (uintptr_t)aqqut, flags, 0, 0, 0, 0)); }
입출력결과형 pk_read(int fd, void *p, size_t n) { return 결과검사(사용자호출(2, fd, (uintptr_t)p, n, 0, 0, 0)); }
입출력결과형 pk_write(int fd, const void *p, size_t n) { return 결과검사(사용자호출(1, fd, (uintptr_t)p, n, 0, 0, 0)); }
int pk_close(int fd) { return 결과검사(사용자호출(4, fd, 0, 0, 0, 0, 0)); }
파일위치형 pk_lseek(int fd, 파일위치형 offset, int origin) { return 결과검사(사용자호출(5, fd, offset, origin, 0, 0, 0)); }
int pk_unlink(const char *aqqut) { return 결과검사(사용자호출(11, (uintptr_t)aqqut, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int fd, 파일위치형 anininga) { return 결과검사(사용자호출(10, fd, anininga, 0, 0, 0, 0)); }
int pk_fsync(int fd) { return 결과검사(사용자호출(12, fd, 0, 0, 0, 0, 0)); }
int pk_size(int fd) { return 결과검사(사용자호출(9, fd, 0, 0, 0, 0, 0)); }
int pk_socket(int turaarut_illumiuqatigiit, int type, int aullaaqtilli_pinasuut) { return 결과검사(사용자호출(32, turaarut_illumiuqatigiit, type, aullaaqtilli_pinasuut, 0, 0, 0)); }
int pk_bind(int fd, const struct pk_sockaddr *turaarut, pk_socklen_t takininga_atuutilik) {
    return 결과검사(사용자호출(33, fd, (uintptr_t)turaarut, takininga_atuutilik, 0, 0, 0));
}
intptr_t pk_sendto(int fd, const void *titiqqat, size_t count, int flags, const struct pk_sockaddr *turaarut, pk_socklen_t takininga_atuutilik) {
    return 결과검사(사용자호출(34, fd, (uintptr_t)titiqqat, count, flags, (uintptr_t)turaarut, takininga_atuutilik));
}
intptr_t pk_recvfrom(int fd, void *titiqqat, size_t count, int flags, struct pk_sockaddr *turaarut, pk_socklen_t *takininga_atuutilik) {
    return 결과검사(사용자호출(35, fd, (uintptr_t)titiqqat, count, flags, (uintptr_t)turaarut, (uintptr_t)takininga_atuutilik));
}
int pk_getsockname(int fd, struct pk_sockaddr *turaarut, pk_socklen_t *takininga_atuutilik) {
    return 결과검사(사용자호출(36, fd, (uintptr_t)turaarut, (uintptr_t)takininga_atuutilik, 0, 0, 0));
}
int pk_connect(int fd,const struct pk_sockaddr *turaarut,pk_socklen_t takininga_atuutilik){return 결과검사(사용자호출(37,fd,(uintptr_t)turaarut,takininga_atuutilik,0,0,0));}
int pk_listen(int fd,int backlog){return 결과검사(사용자호출(38,fd,backlog,0,0,0,0));}
int pk_accept(int fd,struct pk_sockaddr *turaarut,pk_socklen_t *takininga_atuutilik){return 결과검사(사용자호출(39,fd,(uintptr_t)turaarut,(uintptr_t)takininga_atuutilik,0,0,0));}

/* 한국어 공개 함수의 taannallarik_titiqqat EL0 구현. 구조체는 SVC에서 ijjuarli_atuutilik·검증한다. */
int 통신종단점만들기(int turaarut_illumiuqatigiit,int 통신방식,int aullaaqtilli_pinasuut) {
    return 결과검사(사용자호출(32,turaarut_illumiuqatigiit,통신방식,aullaaqtilli_pinasuut,0,0,0));
}
int unittilli_turaarut(int 종단,const struct 통신주소 *turaarut,통신주소길이형 takininga_atuutilik) {
    return 결과검사(사용자호출(33,종단,(uintptr_t)turaarut,takininga_atuutilik,0,0,0));
}
intptr_t 자료전문보내기(int 종단,const void *titiqqat,size_t 개수,int nirulussimaniq_atuutilik,const struct 통신주소 *turaarut,통신주소길이형 takininga_atuutilik) {
    return 결과검사(사용자호출(34,종단,(uintptr_t)titiqqat,개수,nirulussimaniq_atuutilik,(uintptr_t)turaarut,takininga_atuutilik));
}
intptr_t 자료전문받기(int 종단,void *titiqqat,size_t 개수,int nirulussimaniq_atuutilik,struct 통신주소 *turaarut,통신주소길이형 *takininga_atuutilik) {
    return 결과검사(사용자호출(35,종단,(uintptr_t)titiqqat,개수,nirulussimaniq_atuutilik,(uintptr_t)turaarut,(uintptr_t)takininga_atuutilik));
}
int 통신주소읽기(int 종단,struct 통신주소 *turaarut,통신주소길이형 *takininga_atuutilik) {
    return 결과검사(사용자호출(36,종단,(uintptr_t)turaarut,(uintptr_t)takininga_atuutilik,0,0,0));
}
int kasurli_Kasuqatigiitsimajut(int 종단,const struct 통신주소 *turaarut,통신주소길이형 takininga_atuutilik) {
    return 결과검사(사용자호출(37,종단,(uintptr_t)turaarut,takininga_atuutilik,0,0,0));
}
int 통신연결기다리기(int 종단,int 대기수) {
    return 결과검사(사용자호출(38,종단,대기수,0,0,0,0));
}
int 통신연결받기(int 종단,struct 통신주소 *turaarut,통신주소길이형 *takininga_atuutilik) {
    return 결과검사(사용자호출(39,종단,(uintptr_t)turaarut,(uintptr_t)takininga_atuutilik,0,0,0));
}

/* ini 함수도 독립된 한국어 sugiakkannirut_atuutilik 심볼로 제공한다. */
int matuirli_ini(const char *aqqut,int 방식,...) { return 결과검사(사용자호출(3,(uintptr_t)aqqut,방식,0,0,0,0)); }
입출력결과형 파일자료읽기(int ini,void *titiqqat,size_t 개수) { return 결과검사(사용자호출(2,ini,(uintptr_t)titiqqat,개수,0,0,0)); }
입출력결과형 titiraq_ini_titiqqat(int ini,const void *titiqqat,size_t 개수) { return 결과검사(사용자호출(1,ini,(uintptr_t)titiqqat,개수,0,0,0)); }
int matuli_ini(int ini) { return 결과검사(사용자호출(4,ini,0,0,0,0,0)); }
파일위치형 qinirli_ini(int ini,파일위치형 거리,int 기준) { return 결과검사(사용자호출(5,ini,거리,기준,0,0,0)); }
int sanirvalli_ini_Iliniku_atiq(const char *aqqut) { return 결과검사(사용자호출(11,(uintptr_t)aqqut,0,0,0,0,0)); }
int attiqsimaniit_ini_takininga(int ini,파일위치형 anininga) { return 결과검사(사용자호출(10,ini,anininga,0,0,0,0)); }
int 파일저장확정(int ini) { return 결과검사(사용자호출(12,ini,0,0,0,0,0)); }
int ini_anininga(int ini) { return 결과검사(사용자호출(9,ini,0,0,0,0,0)); }
