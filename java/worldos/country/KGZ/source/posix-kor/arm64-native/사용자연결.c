// 동일 한국어 헤더를 사용하는 별도 EL0 жыйнак. өзөк_маани 직접 호출판과 혼합 금지.
#include "파일규약.h"
#include "호출.h"
#include "통신규약.h"
static int ката_коду;
int *pk_errno_location(void) { return &ката_коду; }
static intptr_t 결과검사(intptr_t натыйжа) { if (натыйжа < 0) { ката_коду = -натыйжа; return -1; } return натыйжа; }
int pk_open(const char *ЖОЛ, int ачуу_Орнотуулар, ...) { return 결과검사(사용자호출(3, (uintptr_t)ЖОЛ, ачуу_Орнотуулар, 0, 0, 0, 0)); }
입출력결과형 pk_read(int fd, void *p, size_t n) { return 결과검사(사용자호출(2, fd, (uintptr_t)p, n, 0, 0, 0)); }
입출력결과형 pk_write(int fd, const void *p, size_t n) { return 결과검사(사용자호출(1, fd, (uintptr_t)p, n, 0, 0, 0)); }
int pk_close(int fd) { return 결과검사(사용자호출(4, fd, 0, 0, 0, 0, 0)); }
файл_Жылбышуу_түрү pk_lseek(int fd, файл_Жылбышуу_түрү Жылбышуу_маани, int origin) { return 결과검사(사용자호출(5, fd, Жылбышуу_маани, origin, 0, 0, 0)); }
int pk_unlink(const char *ЖОЛ) { return 결과검사(사용자호출(11, (uintptr_t)ЖОЛ, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int fd, файл_Жылбышуу_түрү Өлчөмү) { return 결과검사(사용자호출(10, fd, Өлчөмү, 0, 0, 0, 0)); }
int pk_fsync(int fd) { return 결과검사(사용자호출(12, fd, 0, 0, 0, 0, 0)); }
int pk_size(int fd) { return 결과검사(사용자호출(9, fd, 0, 0, 0, 0, 0)); }
int pk_socket(int дарек_Үй_бүлө, int type, int ташүү_протокол) { return 결과검사(사용자호출(32, дарек_Үй_бүлө, type, ташүү_протокол, 0, 0, 0)); }
int pk_bind(int fd, const struct pk_sockaddr *дарек, pk_socklen_t узундук_маани) {
    return 결과검사(사용자호출(33, fd, (uintptr_t)дарек, узундук_маани, 0, 0, 0));
}
intptr_t pk_sendto(int fd, const void *берилмелер, size_t count, int Орнотуулар, const struct pk_sockaddr *дарек, pk_socklen_t узундук_маани) {
    return 결과검사(사용자호출(34, fd, (uintptr_t)берилмелер, count, Орнотуулар, (uintptr_t)дарек, узундук_маани));
}
intptr_t pk_recvfrom(int fd, void *берилмелер, size_t count, int Орнотуулар, struct pk_sockaddr *дарек, pk_socklen_t *узундук_маани) {
    return 결과검사(사용자호출(35, fd, (uintptr_t)берилмелер, count, Орнотуулар, (uintptr_t)дарек, (uintptr_t)узундук_маани));
}
int pk_getsockname(int fd, struct pk_sockaddr *дарек, pk_socklen_t *узундук_маани) {
    return 결과검사(사용자호출(36, fd, (uintptr_t)дарек, (uintptr_t)узундук_маани, 0, 0, 0));
}
int pk_connect(int fd,const struct pk_sockaddr *дарек,pk_socklen_t узундук_маани){return 결과검사(사용자호출(37,fd,(uintptr_t)дарек,узундук_маани,0,0,0));}
int pk_listen(int fd,int backlog){return 결과검사(사용자호출(38,fd,backlog,0,0,0,0));}
int pk_accept(int fd,struct pk_sockaddr *дарек,pk_socklen_t *узундук_маани){return 결과검사(사용자호출(39,fd,(uintptr_t)дарек,(uintptr_t)узундук_маани,0,0,0));}

/* 한국어 공개 함수의 актуалдуу_берилмелер EL0 구현. 구조체는 SVC에서 даана_маани·검증한다. */
int 통신종단점만들기(int дарек_Үй_бүлө,int 통신방식,int ташүү_протокол) {
    return 결과검사(사용자호출(32,дарек_Үй_бүлө,통신방식,ташүү_протокол,0,0,0));
}
int байланыштыруу_дарек(int 종단,const struct 통신주소 *дарек,통신주소길이형 узундук_маани) {
    return 결과검사(사용자호출(33,종단,(uintptr_t)дарек,узундук_маани,0,0,0));
}
intptr_t 자료전문보내기(int 종단,const void *берилмелер,size_t 개수,int белгилөө_маани,const struct 통신주소 *дарек,통신주소길이형 узундук_маани) {
    return 결과검사(사용자호출(34,종단,(uintptr_t)берилмелер,개수,белгилөө_маани,(uintptr_t)дарек,узундук_маани));
}
intptr_t 자료전문받기(int 종단,void *берилмелер,size_t 개수,int белгилөө_маани,struct 통신주소 *дарек,통신주소길이형 *узундук_маани) {
    return 결과검사(사용자호출(35,종단,(uintptr_t)берилмелер,개수,белгилөө_маани,(uintptr_t)дарек,(uintptr_t)узундук_маани));
}
int 통신주소읽기(int 종단,struct 통신주소 *дарек,통신주소길이형 *узундук_маани) {
    return 결과검사(사용자호출(36,종단,(uintptr_t)дарек,(uintptr_t)узундук_маани,0,0,0));
}
int ТУТАШУУ_Желе(int 종단,const struct 통신주소 *дарек,통신주소길이형 узундук_маани) {
    return 결과검사(사용자호출(37,종단,(uintptr_t)дарек,узундук_маани,0,0,0));
}
int 통신연결기다리기(int 종단,int 대기수) {
    return 결과검사(사용자호출(38,종단,대기수,0,0,0,0));
}
int кабыл_алуу_желе_туташуусу(int 종단,struct 통신주소 *дарек,통신주소길이형 *узундук_маани) {
    return 결과검사(사용자호출(39,종단,(uintptr_t)дарек,(uintptr_t)узундук_маани,0,0,0));
}

/* Файл 함수도 독립된 한국어 функция_маани 심볼로 제공한다. */
int ачуу_файл(const char *ЖОЛ,int ыкма_режим,...) { return 결과검사(사용자호출(3,(uintptr_t)ЖОЛ,ыкма_режим,0,0,0,0)); }
입출력결과형 파일자료읽기(int Файл,void *берилмелер,size_t 개수) { return 결과검사(사용자호출(2,Файл,(uintptr_t)берилмелер,개수,0,0,0)); }
입출력결과형 жазуу_файл_берилмелер(int Файл,const void *берилмелер,size_t 개수) { return 결과검사(사용자호출(1,Файл,(uintptr_t)берилмелер,개수,0,0,0)); }
int жабуу_файл(int Файл) { return 결과검사(사용자호출(4,Файл,0,0,0,0,0)); }
файл_Жылбышуу_түрү издөө_файл(int Файл,файл_Жылбышуу_түрү аралык,int 기준) { return 결과검사(사용자호출(5,Файл,аралык,기준,0,0,0)); }
int алып_салуу_файл_киргизме_жазуу_аты(const char *ЖОЛ) { return 결과검사(사용자호출(11,(uintptr_t)ЖОЛ,0,0,0,0,0)); }
int топ_файл_узундук(int Файл,файл_Жылбышуу_түрү Өлчөмү) { return 결과검사(사용자호출(10,Файл,Өлчөмү,0,0,0,0)); }
int 파일저장확정(int Файл) { return 결과검사(사용자호출(12,Файл,0,0,0,0,0)); }
int файл_көлөм(int Файл) { return 결과검사(사용자호출(9,Файл,0,0,0,0,0)); }
