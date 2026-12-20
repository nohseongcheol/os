// 동일 한국어 헤더를 사용하는 별도 EL0 라이브러리. 커널 직접 호출판과 혼합 금지.
#include "파일호출규약.h"
#include "호출.h"
#include "통신호출규약.h"
static int 오류값;
int *오류번호주소얻기(void) { return &오류값; }
static intptr_t 결과검사(intptr_t 결과) { if (결과 < 0) { 오류값 = -결과; return -1; } return 결과; }
int 체계파일열기(const char *경로, int 선택설정, ...) { return 결과검사(사용자호출(3, (uintptr_t)경로, 선택설정, 0, 0, 0, 0)); }
입출력결과형 체계파일읽기(int 파일서술자, void *자료위치, size_t 바이트수) { return 결과검사(사용자호출(2, 파일서술자, (uintptr_t)자료위치, 바이트수, 0, 0, 0)); }
입출력결과형 체계파일쓰기(int 파일서술자, const void *자료위치, size_t 바이트수) { return 결과검사(사용자호출(1, 파일서술자, (uintptr_t)자료위치, 바이트수, 0, 0, 0)); }
int 체계파일닫기(int 파일서술자) { return 결과검사(사용자호출(4, 파일서술자, 0, 0, 0, 0, 0)); }
파일위치형 체계파일위치옮기기(int 파일서술자, 파일위치형 옮길거리, int 기준점) { return 결과검사(사용자호출(5, 파일서술자, 옮길거리, 기준점, 0, 0, 0)); }
int 체계파일이름지우기(const char *경로) { return 결과검사(사용자호출(11, (uintptr_t)경로, 0, 0, 0, 0, 0)); }
int 체계파일길이정하기(int 파일서술자, 파일위치형 새크기) { return 결과검사(사용자호출(10, 파일서술자, 새크기, 0, 0, 0, 0)); }
int 체계파일저장확정(int 파일서술자) { return 결과검사(사용자호출(12, 파일서술자, 0, 0, 0, 0, 0)); }
int 체계파일크기읽기(int 파일서술자) { return 결과검사(사용자호출(9, 파일서술자, 0, 0, 0, 0, 0)); }
int 체계통신끝점만들기(int 주소갈래, int 통신방식, int 전송규약) { return 결과검사(사용자호출(32, 주소갈래, 통신방식, 전송규약, 0, 0, 0)); }
int 체계통신주소묶기(int 파일서술자, const struct pk_sockaddr *주소, pk_socklen_t 길이) {
    return 결과검사(사용자호출(33, 파일서술자, (uintptr_t)주소, 길이, 0, 0, 0));
}
intptr_t 체계자료전문보내기(int 파일서술자, const void *자료, size_t 바이트수, int 선택설정, const struct pk_sockaddr *주소, pk_socklen_t 길이) {
    return 결과검사(사용자호출(34, 파일서술자, (uintptr_t)자료, 바이트수, 선택설정, (uintptr_t)주소, 길이));
}
intptr_t 체계자료전문받기(int 파일서술자, void *자료, size_t 바이트수, int 선택설정, struct pk_sockaddr *주소, pk_socklen_t *길이) {
    return 결과검사(사용자호출(35, 파일서술자, (uintptr_t)자료, 바이트수, 선택설정, (uintptr_t)주소, (uintptr_t)길이));
}
int 체계통신주소읽기(int 파일서술자, struct pk_sockaddr *주소, pk_socklen_t *길이) {
    return 결과검사(사용자호출(36, 파일서술자, (uintptr_t)주소, (uintptr_t)길이, 0, 0, 0));
}
int 체계통신연결하기(int 파일서술자,const struct pk_sockaddr *주소,pk_socklen_t 길이){return 결과검사(사용자호출(37,파일서술자,(uintptr_t)주소,길이,0,0,0));}
int 체계통신연결기다리기(int 파일서술자,int 대기수){return 결과검사(사용자호출(38,파일서술자,대기수,0,0,0,0));}
int 체계통신연결받기(int 파일서술자,struct pk_sockaddr *주소,pk_socklen_t *길이){return 결과검사(사용자호출(39,파일서술자,(uintptr_t)주소,(uintptr_t)길이,0,0,0));}

/* 한국어 공개 함수의 실제 EL0 구현. 구조체는 SVC에서 복사·검증한다. */
int 통신종단점만들기(int 주소갈래,int 통신방식,int 전송규약) {
    return 결과검사(사용자호출(32,주소갈래,통신방식,전송규약,0,0,0));
}
int 통신주소묶기(int 종단,const struct 통신주소 *주소,통신주소길이형 길이) {
    return 결과검사(사용자호출(33,종단,(uintptr_t)주소,길이,0,0,0));
}
intptr_t 자료전문보내기(int 종단,const void *자료,size_t 개수,int 선택,const struct 통신주소 *주소,통신주소길이형 길이) {
    return 결과검사(사용자호출(34,종단,(uintptr_t)자료,개수,선택,(uintptr_t)주소,길이));
}
intptr_t 자료전문받기(int 종단,void *자료,size_t 개수,int 선택,struct 통신주소 *주소,통신주소길이형 *길이) {
    return 결과검사(사용자호출(35,종단,(uintptr_t)자료,개수,선택,(uintptr_t)주소,(uintptr_t)길이));
}
int 통신주소읽기(int 종단,struct 통신주소 *주소,통신주소길이형 *길이) {
    return 결과검사(사용자호출(36,종단,(uintptr_t)주소,(uintptr_t)길이,0,0,0));
}
int 통신연결하기(int 종단,const struct 통신주소 *주소,통신주소길이형 길이) {
    return 결과검사(사용자호출(37,종단,(uintptr_t)주소,길이,0,0,0));
}
int 통신연결기다리기(int 종단,int 대기수) {
    return 결과검사(사용자호출(38,종단,대기수,0,0,0,0));
}
int 통신연결받기(int 종단,struct 통신주소 *주소,통신주소길이형 *길이) {
    return 결과검사(사용자호출(39,종단,(uintptr_t)주소,(uintptr_t)길이,0,0,0));
}

/* 파일 함수도 독립된 한국어 함수 심볼로 제공한다. */
int 파일열기(const char *경로,int 방식,...) { return 결과검사(사용자호출(3,(uintptr_t)경로,방식,0,0,0,0)); }
입출력결과형 파일자료읽기(int 파일,void *자료,size_t 개수) { return 결과검사(사용자호출(2,파일,(uintptr_t)자료,개수,0,0,0)); }
입출력결과형 파일자료쓰기(int 파일,const void *자료,size_t 개수) { return 결과검사(사용자호출(1,파일,(uintptr_t)자료,개수,0,0,0)); }
int 파일닫기(int 파일) { return 결과검사(사용자호출(4,파일,0,0,0,0,0)); }
파일위치형 파일위치옮기기(int 파일,파일위치형 거리,int 기준) { return 결과검사(사용자호출(5,파일,거리,기준,0,0,0)); }
int 파일이름지우기(const char *경로) { return 결과검사(사용자호출(11,(uintptr_t)경로,0,0,0,0,0)); }
int 파일길이정하기(int 파일,파일위치형 크기) { return 결과검사(사용자호출(10,파일,크기,0,0,0,0)); }
int 파일저장확정(int 파일) { return 결과검사(사용자호출(12,파일,0,0,0,0,0)); }
int 파일크기(int 파일) { return 결과검사(사용자호출(9,파일,0,0,0,0,0)); }
