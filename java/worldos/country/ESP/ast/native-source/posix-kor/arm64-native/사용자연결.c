// 동일 한국어 헤더를 사용하는 별도 EL0 Biblioteca. 커널 직접 호출판과 혼합 금지.
#include "파일규약.h"
#include "호출.h"
#include "통신규약.h"
static int Códigu_d_error;
int *pk_errno_location(void) { return &Códigu_d_error; }
static intptr_t 결과검사(intptr_t resultáu) { if (resultáu < 0) { Códigu_d_error = -resultáu; return -1; } return resultáu; }
int pk_open(const char *Camín, int flags, ...) { return 결과검사(사용자호출(3, (uintptr_t)Camín, flags, 0, 0, 0, 0)); }
입출력결과형 pk_read(int fd, void *p, size_t n) { return 결과검사(사용자호출(2, fd, (uintptr_t)p, n, 0, 0, 0)); }
입출력결과형 pk_write(int fd, const void *p, size_t n) { return 결과검사(사용자호출(1, fd, (uintptr_t)p, n, 0, 0, 0)); }
int pk_close(int fd) { return 결과검사(사용자호출(4, fd, 0, 0, 0, 0, 0)); }
파일위치형 pk_lseek(int fd, 파일위치형 offset, int origin) { return 결과검사(사용자호출(5, fd, offset, origin, 0, 0, 0)); }
int pk_unlink(const char *Camín) { return 결과검사(사용자호출(11, (uintptr_t)Camín, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int fd, 파일위치형 Tamañu) { return 결과검사(사용자호출(10, fd, Tamañu, 0, 0, 0, 0)); }
int pk_fsync(int fd) { return 결과검사(사용자호출(12, fd, 0, 0, 0, 0, 0)); }
int pk_size(int fd) { return 결과검사(사용자호출(9, fd, 0, 0, 0, 0, 0)); }
int pk_socket(int domain, int type, int protocol) { return 결과검사(사용자호출(32, domain, type, protocol, 0, 0, 0)); }
int pk_bind(int fd, const struct pk_sockaddr *address, pk_socklen_t length) {
    return 결과검사(사용자호출(33, fd, (uintptr_t)address, length, 0, 0, 0));
}
intptr_t pk_sendto(int fd, const void *buffer, size_t count, int Axustes, const struct pk_sockaddr *address, pk_socklen_t length) {
    return 결과검사(사용자호출(34, fd, (uintptr_t)buffer, count, Axustes, (uintptr_t)address, length));
}
intptr_t pk_recvfrom(int fd, void *buffer, size_t count, int Axustes, struct pk_sockaddr *address, pk_socklen_t *length) {
    return 결과검사(사용자호출(35, fd, (uintptr_t)buffer, count, Axustes, (uintptr_t)address, (uintptr_t)length));
}
int pk_getsockname(int fd, struct pk_sockaddr *address, pk_socklen_t *length) {
    return 결과검사(사용자호출(36, fd, (uintptr_t)address, (uintptr_t)length, 0, 0, 0));
}
int pk_connect(int fd,const struct pk_sockaddr *address,pk_socklen_t length){return 결과검사(사용자호출(37,fd,(uintptr_t)address,length,0,0,0));}
int pk_listen(int fd,int backlog){return 결과검사(사용자호출(38,fd,backlog,0,0,0,0));}
int pk_accept(int fd,struct pk_sockaddr *address,pk_socklen_t *length){return 결과검사(사용자호출(39,fd,(uintptr_t)address,(uintptr_t)length,0,0,0));}

/* 한국어 공개 함수의 실제 EL0 구현. 구조체는 SVC에서 Copiar·검증한다. */
int 통신종단점만들기(int 주소갈래,int 통신방식,int 전송규약) {
    return 결과검사(사용자호출(32,주소갈래,통신방식,전송규약,0,0,0));
}
int 통신주소묶기(int 종단,const struct 통신주소 *Señes,통신주소길이형 llonxitú) {
    return 결과검사(사용자호출(33,종단,(uintptr_t)Señes,llonxitú,0,0,0));
}
intptr_t 자료전문보내기(int 종단,const void *자료,size_t 개수,int Seleición,const struct 통신주소 *Señes,통신주소길이형 llonxitú) {
    return 결과검사(사용자호출(34,종단,(uintptr_t)자료,개수,Seleición,(uintptr_t)Señes,llonxitú));
}
intptr_t 자료전문받기(int 종단,void *자료,size_t 개수,int Seleición,struct 통신주소 *Señes,통신주소길이형 *llonxitú) {
    return 결과검사(사용자호출(35,종단,(uintptr_t)자료,개수,Seleición,(uintptr_t)Señes,(uintptr_t)llonxitú));
}
int 통신주소읽기(int 종단,struct 통신주소 *Señes,통신주소길이형 *llonxitú) {
    return 결과검사(사용자호출(36,종단,(uintptr_t)Señes,(uintptr_t)llonxitú,0,0,0));
}
int 통신연결하기(int 종단,const struct 통신주소 *Señes,통신주소길이형 llonxitú) {
    return 결과검사(사용자호출(37,종단,(uintptr_t)Señes,llonxitú,0,0,0));
}
int 통신연결기다리기(int 종단,int 대기수) {
    return 결과검사(사용자호출(38,종단,대기수,0,0,0,0));
}
int 통신연결받기(int 종단,struct 통신주소 *Señes,통신주소길이형 *llonxitú) {
    return 결과검사(사용자호출(39,종단,(uintptr_t)Señes,(uintptr_t)llonxitú,0,0,0));
}

/* Ficheru 함수도 독립된 한국어 Función 심볼로 제공한다. */
int Abrir_un_ficheru(const char *Camín,int 방식,...) { return 결과검사(사용자호출(3,(uintptr_t)Camín,방식,0,0,0,0)); }
입출력결과형 파일자료읽기(int Ficheru,void *자료,size_t 개수) { return 결과검사(사용자호출(2,Ficheru,(uintptr_t)자료,개수,0,0,0)); }
입출력결과형 파일자료쓰기(int Ficheru,const void *자료,size_t 개수) { return 결과검사(사용자호출(1,Ficheru,(uintptr_t)자료,개수,0,0,0)); }
int 파일닫기(int Ficheru) { return 결과검사(사용자호출(4,Ficheru,0,0,0,0,0)); }
파일위치형 파일위치옮기기(int Ficheru,파일위치형 Distancia,int 기준) { return 결과검사(사용자호출(5,Ficheru,Distancia,기준,0,0,0)); }
int 파일이름지우기(const char *Camín) { return 결과검사(사용자호출(11,(uintptr_t)Camín,0,0,0,0,0)); }
int 파일길이정하기(int Ficheru,파일위치형 Tamañu) { return 결과검사(사용자호출(10,Ficheru,Tamañu,0,0,0,0)); }
int 파일저장확정(int Ficheru) { return 결과검사(사용자호출(12,Ficheru,0,0,0,0,0)); }
int 파일크기(int Ficheru) { return 결과검사(사용자호출(9,Ficheru,0,0,0,0,0)); }
