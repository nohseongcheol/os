// 동일 한국어 헤더를 사용하는 별도 EL0 Tamkarḍit. 커널 직접 호출판과 혼합 금지.
#include "파일규약.h"
#include "호출.h"
#include "통신규약.h"
static int Tangalt_n_unezri;
int *pk_errno_location(void) { return &Tangalt_n_unezri; }
static intptr_t 결과검사(intptr_t Agmuḍ) { if (Agmuḍ < 0) { Tangalt_n_unezri = -Agmuḍ; return -1; } return Agmuḍ; }
int pk_open(const char *path, int flags, ...) { return 결과검사(사용자호출(3, (uintptr_t)path, flags, 0, 0, 0, 0)); }
입출력결과형 pk_read(int fd, void *p, size_t n) { return 결과검사(사용자호출(2, fd, (uintptr_t)p, n, 0, 0, 0)); }
입출력결과형 pk_write(int fd, const void *p, size_t n) { return 결과검사(사용자호출(1, fd, (uintptr_t)p, n, 0, 0, 0)); }
int pk_close(int fd) { return 결과검사(사용자호출(4, fd, 0, 0, 0, 0, 0)); }
파일위치형 pk_lseek(int fd, 파일위치형 offset, int origin) { return 결과검사(사용자호출(5, fd, offset, origin, 0, 0, 0)); }
int pk_unlink(const char *path) { return 결과검사(사용자호출(11, (uintptr_t)path, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int fd, 파일위치형 size) { return 결과검사(사용자호출(10, fd, size, 0, 0, 0, 0)); }
int pk_fsync(int fd) { return 결과검사(사용자호출(12, fd, 0, 0, 0, 0, 0)); }
int pk_size(int fd) { return 결과검사(사용자호출(9, fd, 0, 0, 0, 0, 0)); }
int pk_socket(int domain, int type, int protocol) { return 결과검사(사용자호출(32, domain, type, protocol, 0, 0, 0)); }
int pk_bind(int fd, const struct pk_sockaddr *address, pk_socklen_t length) {
    return 결과검사(사용자호출(33, fd, (uintptr_t)address, length, 0, 0, 0));
}
intptr_t pk_sendto(int fd, const void *buffer, size_t count, int flags, const struct pk_sockaddr *address, pk_socklen_t length) {
    return 결과검사(사용자호출(34, fd, (uintptr_t)buffer, count, flags, (uintptr_t)address, length));
}
intptr_t pk_recvfrom(int fd, void *buffer, size_t count, int flags, struct pk_sockaddr *address, pk_socklen_t *length) {
    return 결과검사(사용자호출(35, fd, (uintptr_t)buffer, count, flags, (uintptr_t)address, (uintptr_t)length));
}
int pk_getsockname(int fd, struct pk_sockaddr *address, pk_socklen_t *length) {
    return 결과검사(사용자호출(36, fd, (uintptr_t)address, (uintptr_t)length, 0, 0, 0));
}
int pk_connect(int fd,const struct pk_sockaddr *address,pk_socklen_t length){return 결과검사(사용자호출(37,fd,(uintptr_t)address,length,0,0,0));}
int pk_listen(int fd,int backlog){return 결과검사(사용자호출(38,fd,backlog,0,0,0,0));}
int pk_accept(int fd,struct pk_sockaddr *address,pk_socklen_t *length){return 결과검사(사용자호출(39,fd,(uintptr_t)address,(uintptr_t)length,0,0,0));}

/* 한국어 공개 함수의 실제 EL0 구현. 구조체는 SVC에서 Nɣel·검증한다. */
int 통신종단점만들기(int 주소갈래,int 통신방식,int 전송규약) {
    return 결과검사(사용자호출(32,주소갈래,통신방식,전송규약,0,0,0));
}
int 통신주소묶기(int 종단,const struct 통신주소 *Tansa,통신주소길이형 Tanzagt) {
    return 결과검사(사용자호출(33,종단,(uintptr_t)Tansa,Tanzagt,0,0,0));
}
intptr_t 자료전문보내기(int 종단,const void *자료,size_t 개수,int Tafrant,const struct 통신주소 *Tansa,통신주소길이형 Tanzagt) {
    return 결과검사(사용자호출(34,종단,(uintptr_t)자료,개수,Tafrant,(uintptr_t)Tansa,Tanzagt));
}
intptr_t 자료전문받기(int 종단,void *자료,size_t 개수,int Tafrant,struct 통신주소 *Tansa,통신주소길이형 *Tanzagt) {
    return 결과검사(사용자호출(35,종단,(uintptr_t)자료,개수,Tafrant,(uintptr_t)Tansa,(uintptr_t)Tanzagt));
}
int 통신주소읽기(int 종단,struct 통신주소 *Tansa,통신주소길이형 *Tanzagt) {
    return 결과검사(사용자호출(36,종단,(uintptr_t)Tansa,(uintptr_t)Tanzagt,0,0,0));
}
int 통신연결하기(int 종단,const struct 통신주소 *Tansa,통신주소길이형 Tanzagt) {
    return 결과검사(사용자호출(37,종단,(uintptr_t)Tansa,Tanzagt,0,0,0));
}
int 통신연결기다리기(int 종단,int 대기수) {
    return 결과검사(사용자호출(38,종단,대기수,0,0,0,0));
}
int 통신연결받기(int 종단,struct 통신주소 *Tansa,통신주소길이형 *Tanzagt) {
    return 결과검사(사용자호출(39,종단,(uintptr_t)Tansa,(uintptr_t)Tanzagt,0,0,0));
}

/* Afaylu 함수도 독립된 한국어 Tasɣent 심볼로 제공한다. */
int Ldi_afaylu(const char *Abrid,int 방식,...) { return 결과검사(사용자호출(3,(uintptr_t)Abrid,방식,0,0,0,0)); }
입출력결과형 파일자료읽기(int Afaylu,void *자료,size_t 개수) { return 결과검사(사용자호출(2,Afaylu,(uintptr_t)자료,개수,0,0,0)); }
입출력결과형 파일자료쓰기(int Afaylu,const void *자료,size_t 개수) { return 결과검사(사용자호출(1,Afaylu,(uintptr_t)자료,개수,0,0,0)); }
int 파일닫기(int Afaylu) { return 결과검사(사용자호출(4,Afaylu,0,0,0,0,0)); }
파일위치형 파일위치옮기기(int Afaylu,파일위치형 Ameccaq,int 기준) { return 결과검사(사용자호출(5,Afaylu,Ameccaq,기준,0,0,0)); }
int 파일이름지우기(const char *Abrid) { return 결과검사(사용자호출(11,(uintptr_t)Abrid,0,0,0,0,0)); }
int 파일길이정하기(int Afaylu,파일위치형 Teɣzi) { return 결과검사(사용자호출(10,Afaylu,Teɣzi,0,0,0,0)); }
int 파일저장확정(int Afaylu) { return 결과검사(사용자호출(12,Afaylu,0,0,0,0,0)); }
int 파일크기(int Afaylu) { return 결과검사(사용자호출(9,Afaylu,0,0,0,0,0)); }
