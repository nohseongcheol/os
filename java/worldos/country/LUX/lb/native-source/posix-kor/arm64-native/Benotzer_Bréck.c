// 동일 한국어 헤더를 사용하는 별도 EL0 Bibliothéik. Kernel_VALUE 직접 호출판과 혼합 금지.
#include "파일규약.h"
#include "호출.h"
#include "통신규약.h"
static int Feelercode;
int *pk_errno_location(void) { return &Feelercode; }
static intptr_t 결과검사(intptr_t Mooss) { if (Mooss < 0) { Feelercode = -Mooss; return -1; } return Mooss; }
int pk_open(const char *Wee, int ariichten_Astellungen, ...) { return 결과검사(사용자호출(3, (uintptr_t)Wee, ariichten_Astellungen, 0, 0, 0, 0)); }
입출력결과형 pk_read(int fd, void *Daten_positionéieren, size_t n) { return 결과검사(사용자호출(2, fd, (uintptr_t)Daten_positionéieren, n, 0, 0, 0)); }
입출력결과형 pk_write(int fd, const void *Daten_positionéieren, size_t n) { return 결과검사(사용자호출(1, fd, (uintptr_t)Daten_positionéieren, n, 0, 0, 0)); }
int pk_close(int fd) { return 결과검사(사용자호출(4, fd, 0, 0, 0, 0, 0)); }
Fichier_OFFSET_TYPE pk_lseek(int fd, Fichier_OFFSET_TYPE OFFSET_VALUE, int origin) { return 결과검사(사용자호출(5, fd, OFFSET_VALUE, origin, 0, 0, 0)); }
int pk_unlink(const char *Wee) { return 결과검사(사용자호출(11, (uintptr_t)Wee, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int fd, Fichier_OFFSET_TYPE d_Gréisst_veränneren) { return 결과검사(사용자호출(10, fd, d_Gréisst_veränneren, 0, 0, 0, 0)); }
int pk_fsync(int fd) { return 결과검사(사용자호출(12, fd, 0, 0, 0, 0, 0)); }
int pk_size(int fd) { return 결과검사(사용자호출(9, fd, 0, 0, 0, 0, 0)); }
int pk_socket(int Adress_Famill, int type, int Transfer_Protokoll) { return 결과검사(사용자호출(32, Adress_Famill, type, Transfer_Protokoll, 0, 0, 0)); }
int pk_bind(int fd, const struct pk_sockaddr *Adress, pk_socklen_t Längt_VALUE) {
    return 결과검사(사용자호출(33, fd, (uintptr_t)Adress, Längt_VALUE, 0, 0, 0));
}
intptr_t pk_sendto(int fd, const void *Daten, size_t Byte_COUNT, int Astellungen, const struct pk_sockaddr *Adress, pk_socklen_t Längt_VALUE) {
    return 결과검사(사용자호출(34, fd, (uintptr_t)Daten, Byte_COUNT, Astellungen, (uintptr_t)Adress, Längt_VALUE));
}
intptr_t pk_recvfrom(int fd, void *Daten, size_t Byte_COUNT, int Astellungen, struct pk_sockaddr *Adress, pk_socklen_t *Längt_VALUE) {
    return 결과검사(사용자호출(35, fd, (uintptr_t)Daten, Byte_COUNT, Astellungen, (uintptr_t)Adress, (uintptr_t)Längt_VALUE));
}
int pk_getsockname(int fd, struct pk_sockaddr *Adress, pk_socklen_t *Längt_VALUE) {
    return 결과검사(사용자호출(36, fd, (uintptr_t)Adress, (uintptr_t)Längt_VALUE, 0, 0, 0));
}
int pk_connect(int fd,const struct pk_sockaddr *Adress,pk_socklen_t Längt_VALUE){return 결과검사(사용자호출(37,fd,(uintptr_t)Adress,Längt_VALUE,0,0,0));}
int pk_listen(int fd,int Waart_COUNT){return 결과검사(사용자호출(38,fd,Waart_COUNT,0,0,0,0));}
int pk_accept(int fd,struct pk_sockaddr *Adress,pk_socklen_t *Längt_VALUE){return 결과검사(사용자호출(39,fd,(uintptr_t)Adress,(uintptr_t)Längt_VALUE,0,0,0));}

/* 한국어 공개 함수의 aktuell_Daten EL0 구현. 구조체는 SVC에서 Instanz_VALUE·검증한다. */
int 통신종단점만들기(int Adress_Famill,int 통신방식,int Transfer_Protokoll) {
    return 결과검사(사용자호출(32,Adress_Famill,통신방식,Transfer_Protokoll,0,0,0));
}
int BANNEN_Adress(int 종단,const struct 통신주소 *Adress,통신주소길이형 Längt_VALUE) {
    return 결과검사(사용자호출(33,종단,(uintptr_t)Adress,Längt_VALUE,0,0,0));
}
intptr_t 자료전문보내기(int 종단,const void *Daten,size_t Element_COUNT,int Auswiel_VALUE,const struct 통신주소 *Adress,통신주소길이형 Längt_VALUE) {
    return 결과검사(사용자호출(34,종단,(uintptr_t)Daten,Element_COUNT,Auswiel_VALUE,(uintptr_t)Adress,Längt_VALUE));
}
intptr_t 자료전문받기(int 종단,void *Daten,size_t Element_COUNT,int Auswiel_VALUE,struct 통신주소 *Adress,통신주소길이형 *Längt_VALUE) {
    return 결과검사(사용자호출(35,종단,(uintptr_t)Daten,Element_COUNT,Auswiel_VALUE,(uintptr_t)Adress,(uintptr_t)Längt_VALUE));
}
int 통신주소읽기(int 종단,struct 통신주소 *Adress,통신주소길이형 *Längt_VALUE) {
    return 결과검사(사용자호출(36,종단,(uintptr_t)Adress,(uintptr_t)Längt_VALUE,0,0,0));
}
int Verbannen_Reseau(int 종단,const struct 통신주소 *Adress,통신주소길이형 Längt_VALUE) {
    return 결과검사(사용자호출(37,종단,(uintptr_t)Adress,Längt_VALUE,0,0,0));
}
int 통신연결기다리기(int 종단,int Waart_COUNT) {
    return 결과검사(사용자호출(38,종단,Waart_COUNT,0,0,0,0));
}
int acceptéieren_Netzwierksverbindung(int 종단,struct 통신주소 *Adress,통신주소길이형 *Längt_VALUE) {
    return 결과검사(사용자호출(39,종단,(uintptr_t)Adress,(uintptr_t)Längt_VALUE,0,0,0));
}

/* Fichier 함수도 독립된 한국어 FUNCTION_VALUE 심볼로 제공한다. */
int ariichten_Fichier(const char *Wee,int Method_MODE,...) { return 결과검사(사용자호출(3,(uintptr_t)Wee,Method_MODE,0,0,0,0)); }
입출력결과형 파일자료읽기(int Fichier,void *Daten,size_t Element_COUNT) { return 결과검사(사용자호출(2,Fichier,(uintptr_t)Daten,Element_COUNT,0,0,0)); }
입출력결과형 schreiwen_Fichier_Daten(int Fichier,const void *Daten,size_t Element_COUNT) { return 결과검사(사용자호출(1,Fichier,(uintptr_t)Daten,Element_COUNT,0,0,0)); }
int Clôture_Fichier(int Fichier) { return 결과검사(사용자호출(4,Fichier,0,0,0,0,0)); }
Fichier_OFFSET_TYPE sichen_Fichier(int Fichier,Fichier_OFFSET_TYPE Distanz,int projezéieren_Racinn) { return 결과검사(사용자호출(5,Fichier,Distanz,projezéieren_Racinn,0,0,0)); }
int ewechhuelen_Fichier_Agab_Numm(const char *Wee) { return 결과검사(사용자호출(11,(uintptr_t)Wee,0,0,0,0,0)); }
int Saz_Fichier_Längt(int Fichier,Fichier_OFFSET_TYPE d_Gréisst_veränneren) { return 결과검사(사용자호출(10,Fichier,d_Gréisst_veränneren,0,0,0,0)); }
int 파일저장확정(int Fichier) { return 결과검사(사용자호출(12,Fichier,0,0,0,0,0)); }
int Fichier_d_Gréisst_veränneren(int Fichier) { return 결과검사(사용자호출(9,Fichier,0,0,0,0,0)); }
