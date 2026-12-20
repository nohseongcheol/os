#include "../명명/기계연결이름.h"
/* Preserve the deterministic Java loopback endpoints; route external IPv4 to lwIP. */
#include "Netweke_kgoboko.h"
extern int32_t 되돌림전문만들기(int32_t,int32_t,int32_t), 되돌림전문묶기(int32_t,int32_t,int32_t);
extern int32_t 되돌림전문보내기(int32_t,int32_t,int32_t,int32_t), 되돌림전문받기(int32_t,int32_t);
extern int32_t 되돌림전문접속번호(int32_t), 되돌림전문주소(int32_t), 되돌림전문상대(int32_t), 되돌림전문닫기(int32_t);
extern int32_t 자바전문넣기(int32_t,int32_t),자바전문얻기(int32_t);
extern int32_t 되돌림흐름만들기(void),되돌림흐름묶기(int32_t,int32_t,int32_t),되돌림흐름듣기(int32_t,int32_t);
extern int32_t 되돌림흐름연결(int32_t,int32_t,int32_t),되돌림흐름연결받기(int32_t),되돌림흐름읽기(int32_t,int32_t),되돌림흐름쓰기(int32_t,int32_t);
extern int32_t 되돌림흐름접속번호(int32_t),되돌림흐름상대(int32_t),되돌림흐름닫기(int32_t);
static int 외부연결[24];
static int 임의주소[24], 양쪽수신창구[24], 전문외부상대[8], 묶인주소[8];
static int 외부번호(int faele_tshwaro) { return faele_tshwaro>=32 && faele_tshwaro<56 ? 외부연결[faele_tshwaro-32]-1 : -1; }
static int pheista_SMS(int faele_tshwaro,int thaepa_legoro) {
    if(faele_tshwaro<32||faele_tshwaro>=56)return -9;int 이전=외부번호(faele_tshwaro);if(이전>=0)return 이전;
    int 개수=통신끝점만들기(thaepa_legoro);if(개수>=0)외부연결[faele_tshwaro-32]=개수+1;return 개수;
}
int32_t 자바전문만들기(int32_t 첫째값,int32_t 둘째값,int32_t khouto_ya_tlhaka){return 되돌림전문만들기(첫째값,둘째값,khouto_ya_tlhaka);}
int32_t 자바전문묶기(int32_t faele_tshwaro,int32_t atrese_ya_Inthanete,int32_t 접속번호){
    if(atrese_ya_Inthanete==0x7f000001)return 되돌림전문묶기(faele_tshwaro,atrese_ya_Inthanete,접속번호);
    if(atrese_ya_Inthanete!=0&&atrese_ya_Inthanete!=망상태읽기(0,0))return -99;
    int 반환값=되돌림전문묶기(faele_tshwaro,0,접속번호);if(반환값<0)return 반환값;
    int 개수=pheista_SMS(faele_tshwaro,2);if(개수<0)return 개수;반환값=망주소묶기(개수,망상태읽기(0,0),되돌림전문접속번호(faele_tshwaro));if(!반환값)묶인주소[faele_tshwaro-32]=atrese_ya_Inthanete;return 반환값;
}
int32_t 자바전문보내기(int32_t faele_tshwaro,int32_t atrese_ya_Inthanete,int32_t 접속번호,int32_t Bogolo){
    if(atrese_ya_Inthanete==0x7f000001)return 되돌림전문보내기(faele_tshwaro,atrese_ya_Inthanete,접속번호,Bogolo);
    if(Bogolo<0||Bogolo>512)return -90;if(접속번호<1||접속번호>65535)return -22;
    if(되돌림전문접속번호(faele_tshwaro)<0)return -9;
    if(되돌림전문주소(faele_tshwaro)==0x7f000001)return -101;
    int 개수=외부번호(faele_tshwaro);if(개수<0){int 반환값=0;if(되돌림전문접속번호(faele_tshwaro)==0)반환값=되돌림전문묶기(faele_tshwaro,0,0);if(반환값<0)return 반환값;개수=pheista_SMS(faele_tshwaro,2);if(개수<0)return 개수;반환값=망주소묶기(개수,망상태읽기(0,0),되돌림전문접속번호(faele_tshwaro));if(반환값<0)return 반환값;}
    unsigned char data[512];for(int 순번=0;순번<Bogolo;순번++)data[순번]=자바전문얻기(순번);return 전문보내기(개수,data,Bogolo,atrese_ya_Inthanete,접속번호);
}
int32_t 자바전문받기(int32_t faele_tshwaro,int32_t Bogolo){
    int 개수=외부번호(faele_tshwaro);if(개수<0)return 되돌림전문받기(faele_tshwaro,Bogolo);if(Bogolo<0||Bogolo>512)return -22;
    int kgauswi=되돌림전문받기(faele_tshwaro,Bogolo);if(kgauswi!=-11){전문외부상대[faele_tshwaro-32]=0;return kgauswi;}
    unsigned char data[512];int 반환값=전문받기(개수,data,Bogolo);if(반환값>=0)전문외부상대[faele_tshwaro-32]=1;for(int 순번=0;순번<반환값;순번++)자바전문넣기(순번,data[순번]);return 반환값;
}
int32_t 자바전문접속번호(int32_t faele_tshwaro){int 개수=외부번호(faele_tshwaro);return 개수<0?되돌림전문접속번호(faele_tshwaro):(int32_t)통신접속번호(개수);}
int32_t 자바전문주소(int32_t faele_tshwaro){return 외부번호(faele_tshwaro)<0?되돌림전문주소(faele_tshwaro):묶인주소[faele_tshwaro-32];}
int32_t 자바전문상대(int32_t faele_tshwaro){int 개수=외부번호(faele_tshwaro);return 개수<0||!전문외부상대[faele_tshwaro-32]?되돌림전문상대(faele_tshwaro):(int32_t)상대접속번호(개수);}
int32_t 자바전문원격주소(int32_t faele_tshwaro){int 개수=외부번호(faele_tshwaro);return 개수<0||!전문외부상대[faele_tshwaro-32]?0x7f000001:(int32_t)상대통신주소(개수);}
int32_t 자바전문닫기(int32_t faele_tshwaro){int 개수=외부번호(faele_tshwaro);if(개수>=0){tswalela_Netweke(개수);외부연결[faele_tshwaro-32]=0;}if(faele_tshwaro>=32&&faele_tshwaro<40)전문외부상대[faele_tshwaro-32]=묶인주소[faele_tshwaro-32]=0;return 되돌림전문닫기(faele_tshwaro);}
int32_t 자바흐름만들기(void){return 되돌림흐름만들기();}
int32_t 자바흐름묶기(int32_t faele_tshwaro,int32_t atrese_ya_Inthanete,int32_t 접속번호){
    if(atrese_ya_Inthanete==0||atrese_ya_Inthanete==0x7f000001){int 반환값=되돌림흐름묶기(faele_tshwaro,atrese_ya_Inthanete,접속번호);if(!반환값)임의주소[faele_tshwaro-32]=atrese_ya_Inthanete==0;return 반환값;}
    if(atrese_ya_Inthanete!=망상태읽기(0,0))return -99;int 반환값=되돌림흐름묶기(faele_tshwaro,0,접속번호);if(반환값<0)return 반환값;
    int 개수=pheista_SMS(faele_tshwaro,1);return 개수<0?개수:망주소묶기(개수,atrese_ya_Inthanete,되돌림흐름접속번호(faele_tshwaro));
}
int32_t 자바흐름듣기(int32_t faele_tshwaro,int32_t 연결대기한도){
    int 개수=외부번호(faele_tshwaro);if(개수<0){int 반환값=되돌림흐름듣기(faele_tshwaro,연결대기한도);if(반환값<0||!임의주소[faele_tshwaro-32])return 반환값;
        개수=pheista_SMS(faele_tshwaro,1);if(개수<0)return 개수;반환값=망주소묶기(개수,망상태읽기(0,0),되돌림흐름접속번호(faele_tshwaro));if(반환값<0)return 반환값;양쪽수신창구[faele_tshwaro-32]=1;
    }return 연결대기한도<1?-22:연결기다리기(개수);
}
int32_t 자바흐름연결(int32_t faele_tshwaro,int32_t atrese_ya_Inthanete,int32_t 접속번호){
    if(atrese_ya_Inthanete==0x7f000001 && 외부번호(faele_tshwaro)<0)return 되돌림흐름연결(faele_tshwaro,atrese_ya_Inthanete,접속번호);
    if(되돌림흐름접속번호(faele_tshwaro)<0)return -9;int 개수=pheista_SMS(faele_tshwaro,1);return 개수<0?개수:망연결하기(개수,atrese_ya_Inthanete,접속번호);
}
int32_t 자바흐름연결받기(int32_t faele_tshwaro){
    int 개수=외부번호(faele_tshwaro);if(개수<0)return 되돌림흐름연결받기(faele_tshwaro);
    if(양쪽수신창구[faele_tshwaro-32]){int kgauswi=되돌림흐름연결받기(faele_tshwaro);if(kgauswi!=-11)return kgauswi;}
    int sedirišwa_sa_legoro_le_tee_boleng=망연결받기(개수);if(sedirišwa_sa_legoro_le_tee_boleng<0)return sedirišwa_sa_legoro_le_tee_boleng;
    int nepo=되돌림흐름만들기();if(nepo<0){tswalela_Netweke(sedirišwa_sa_legoro_le_tee_boleng);return nepo;}외부연결[nepo-32]=sedirišwa_sa_legoro_le_tee_boleng+1;return nepo;
}
int32_t 자바흐름읽기(int32_t faele_tshwaro,int32_t Bogolo){
    int 개수=외부번호(faele_tshwaro);if(개수<0)return 되돌림흐름읽기(faele_tshwaro,Bogolo);if(Bogolo<0||Bogolo>512)return -22;
    unsigned char data[512];int 반환값=통신읽기(개수,data,Bogolo);for(int 순번=0;순번<반환값;순번++)자바전문넣기(순번,data[순번]);return 반환값;
}
int32_t 자바흐름쓰기(int32_t faele_tshwaro,int32_t Bogolo){
    int 개수=외부번호(faele_tshwaro);if(개수<0)return 되돌림흐름쓰기(faele_tshwaro,Bogolo);if(Bogolo<0||Bogolo>512)return -22;
    unsigned char data[512];for(int 순번=0;순번<Bogolo;순번++)data[순번]=자바전문얻기(순번);return 통신쓰기(개수,data,Bogolo);
}
int32_t 자바흐름접속번호(int32_t faele_tshwaro){int 개수=외부번호(faele_tshwaro);return 개수<0?되돌림흐름접속번호(faele_tshwaro):(int32_t)통신접속번호(개수);}
int32_t 자바흐름상대(int32_t faele_tshwaro){int 개수=외부번호(faele_tshwaro);return 개수<0?되돌림흐름상대(faele_tshwaro):(int32_t)상대접속번호(개수);}
int32_t 자바흐름주소(int32_t faele_tshwaro){return 외부번호(faele_tshwaro)<0?0x7f000001:양쪽수신창구[faele_tshwaro-32]?0:망상태읽기(0,0);}
int32_t 자바흐름닫기(int32_t faele_tshwaro){int 개수=외부번호(faele_tshwaro);if(개수>=0){tswalela_Netweke(개수);외부연결[faele_tshwaro-32]=0;}if(faele_tshwaro>=40&&faele_tshwaro<56)임의주소[faele_tshwaro-32]=양쪽수신창구[faele_tshwaro-32]=0;return 되돌림흐름닫기(faele_tshwaro);}

extern __typeof__(자바전문닫기) jnet_close __attribute__((alias("자바전문닫기")));
extern __typeof__(자바전문만들기) jnet_socket __attribute__((alias("자바전문만들기")));
extern __typeof__(자바전문묶기) jnet_bind __attribute__((alias("자바전문묶기")));
extern __typeof__(자바전문받기) jnet_recv __attribute__((alias("자바전문받기")));
extern __typeof__(자바전문보내기) jnet_send __attribute__((alias("자바전문보내기")));
extern __typeof__(자바전문상대) jnet_peer __attribute__((alias("자바전문상대")));
extern __typeof__(자바전문원격주소) jnet_remote __attribute__((alias("자바전문원격주소")));
extern __typeof__(자바전문접속번호) jnet_port __attribute__((alias("자바전문접속번호")));
extern __typeof__(자바전문주소) jnet_address __attribute__((alias("자바전문주소")));
extern __typeof__(자바흐름닫기) jstream_close __attribute__((alias("자바흐름닫기")));
extern __typeof__(자바흐름듣기) jstream_listen __attribute__((alias("자바흐름듣기")));
extern __typeof__(자바흐름만들기) jstream_create __attribute__((alias("자바흐름만들기")));
extern __typeof__(자바흐름묶기) jstream_bind __attribute__((alias("자바흐름묶기")));
extern __typeof__(자바흐름상대) jstream_peer __attribute__((alias("자바흐름상대")));
extern __typeof__(자바흐름쓰기) jstream_write __attribute__((alias("자바흐름쓰기")));
extern __typeof__(자바흐름연결) jstream_connect __attribute__((alias("자바흐름연결")));
extern __typeof__(자바흐름연결받기) jstream_accept __attribute__((alias("자바흐름연결받기")));
extern __typeof__(자바흐름읽기) jstream_read __attribute__((alias("자바흐름읽기")));
extern __typeof__(자바흐름접속번호) jstream_port __attribute__((alias("자바흐름접속번호")));
extern __typeof__(자바흐름주소) jstream_address __attribute__((alias("자바흐름주소")));
