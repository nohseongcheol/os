// 동일 한국어 헤더를 사용하는 별도 EL0 Biblioteko. 커널 직접 호출판과 혼합 금지.
#include "파일규약.h"
#include "호출.h"
#include "통신규약.h"
static int Erarkodo;
int *pk_errno_location(void) { return &Erarkodo; }
static intptr_t 결과검사(intptr_t rezulto) { if (rezulto < 0) { Erarkodo = -rezulto; return -1; } return rezulto; }
int pk_open(const char *Vojo, int flags, ...) { return 결과검사(사용자호출(3, (uintptr_t)Vojo, flags, 0, 0, 0, 0)); }
입출력결과형 pk_read(int fd, void *p, size_t n) { return 결과검사(사용자호출(2, fd, (uintptr_t)p, n, 0, 0, 0)); }
입출력결과형 pk_write(int fd, const void *p, size_t n) { return 결과검사(사용자호출(1, fd, (uintptr_t)p, n, 0, 0, 0)); }
int pk_close(int fd) { return 결과검사(사용자호출(4, fd, 0, 0, 0, 0, 0)); }
파일위치형 pk_lseek(int fd, 파일위치형 offset, int origin) { return 결과검사(사용자호출(5, fd, offset, origin, 0, 0, 0)); }
int pk_unlink(const char *Vojo) { return 결과검사(사용자호출(11, (uintptr_t)Vojo, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int fd, 파일위치형 Amplekso) { return 결과검사(사용자호출(10, fd, Amplekso, 0, 0, 0, 0)); }
int pk_fsync(int fd) { return 결과검사(사용자호출(12, fd, 0, 0, 0, 0, 0)); }
int pk_size(int fd) { return 결과검사(사용자호출(9, fd, 0, 0, 0, 0, 0)); }
int pk_socket(int domain, int type, int protocol) { return 결과검사(사용자호출(32, domain, type, protocol, 0, 0, 0)); }
int pk_bind(int fd, const struct pk_sockaddr *address, pk_socklen_t length) {
    return 결과검사(사용자호출(33, fd, (uintptr_t)address, length, 0, 0, 0));
}
intptr_t pk_sendto(int fd, const void *buffer, size_t count, int Agordoj, const struct pk_sockaddr *address, pk_socklen_t length) {
    return 결과검사(사용자호출(34, fd, (uintptr_t)buffer, count, Agordoj, (uintptr_t)address, length));
}
intptr_t pk_recvfrom(int fd, void *buffer, size_t count, int Agordoj, struct pk_sockaddr *address, pk_socklen_t *length) {
    return 결과검사(사용자호출(35, fd, (uintptr_t)buffer, count, Agordoj, (uintptr_t)address, (uintptr_t)length));
}
int pk_getsockname(int fd, struct pk_sockaddr *address, pk_socklen_t *length) {
    return 결과검사(사용자호출(36, fd, (uintptr_t)address, (uintptr_t)length, 0, 0, 0));
}
int pk_connect(int fd,const struct pk_sockaddr *address,pk_socklen_t length){return 결과검사(사용자호출(37,fd,(uintptr_t)address,length,0,0,0));}
int pk_listen(int fd,int backlog){return 결과검사(사용자호출(38,fd,backlog,0,0,0,0));}
int pk_accept(int fd,struct pk_sockaddr *address,pk_socklen_t *length){return 결과검사(사용자호출(39,fd,(uintptr_t)address,(uintptr_t)length,0,0,0));}

/* 한국어 공개 함수의 실제 EL0 realigo. 구조체는 SVC에서 Kopii·검증한다. */
int 통신종단점만들기(int 주소갈래,int 통신방식,int 전송규약) {
    return 결과검사(사용자호출(32,주소갈래,통신방식,전송규약,0,0,0));
}
int 통신주소묶기(int 종단,const struct 통신주소 *adreso,통신주소길이형 longo) {
    return 결과검사(사용자호출(33,종단,(uintptr_t)adreso,longo,0,0,0));
}
intptr_t 자료전문보내기(int 종단,const void *datumo,size_t 개수,int Elekto,const struct 통신주소 *adreso,통신주소길이형 longo) {
    return 결과검사(사용자호출(34,종단,(uintptr_t)datumo,개수,Elekto,(uintptr_t)adreso,longo));
}
intptr_t 자료전문받기(int 종단,void *datumo,size_t 개수,int Elekto,struct 통신주소 *adreso,통신주소길이형 *longo) {
    return 결과검사(사용자호출(35,종단,(uintptr_t)datumo,개수,Elekto,(uintptr_t)adreso,(uintptr_t)longo));
}
int 통신주소읽기(int 종단,struct 통신주소 *adreso,통신주소길이형 *longo) {
    return 결과검사(사용자호출(36,종단,(uintptr_t)adreso,(uintptr_t)longo,0,0,0));
}
int 통신연결하기(int 종단,const struct 통신주소 *adreso,통신주소길이형 longo) {
    return 결과검사(사용자호출(37,종단,(uintptr_t)adreso,longo,0,0,0));
}
int 통신연결기다리기(int 종단,int 대기수) {
    return 결과검사(사용자호출(38,종단,대기수,0,0,0,0));
}
int 통신연결받기(int 종단,struct 통신주소 *adreso,통신주소길이형 *longo) {
    return 결과검사(사용자호출(39,종단,(uintptr_t)adreso,(uintptr_t)longo,0,0,0));
}

/* Dosiero 함수도 독립된 한국어 funkcio 심볼로 제공한다. */
int Malfermi_dosieron(const char *Vojo,int 방식,...) { return 결과검사(사용자호출(3,(uintptr_t)Vojo,방식,0,0,0,0)); }
입출력결과형 파일자료읽기(int Dosiero,void *datumo,size_t 개수) { return 결과검사(사용자호출(2,Dosiero,(uintptr_t)datumo,개수,0,0,0)); }
입출력결과형 파일자료쓰기(int Dosiero,const void *datumo,size_t 개수) { return 결과검사(사용자호출(1,Dosiero,(uintptr_t)datumo,개수,0,0,0)); }
int 파일닫기(int Dosiero) { return 결과검사(사용자호출(4,Dosiero,0,0,0,0,0)); }
파일위치형 파일위치옮기기(int Dosiero,파일위치형 distanco,int 기준) { return 결과검사(사용자호출(5,Dosiero,distanco,기준,0,0,0)); }
int 파일이름지우기(const char *Vojo) { return 결과검사(사용자호출(11,(uintptr_t)Vojo,0,0,0,0,0)); }
int 파일길이정하기(int Dosiero,파일위치형 Amplekso) { return 결과검사(사용자호출(10,Dosiero,Amplekso,0,0,0,0)); }
int 파일저장확정(int Dosiero) { return 결과검사(사용자호출(12,Dosiero,0,0,0,0,0)); }
int 파일크기(int Dosiero) { return 결과검사(사용자호출(9,Dosiero,0,0,0,0,0)); }
