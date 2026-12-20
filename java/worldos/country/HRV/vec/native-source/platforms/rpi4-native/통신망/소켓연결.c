#include "../명명/기계연결이름.h"
/* Preserve the deterministic Java loopback endpoints; route external IPv4 to lwIP. */
#include "통신망.h"
extern int32_t 되돌림전문만들기(int32_t,int32_t,int32_t), 되돌림전문묶기(int32_t,int32_t,int32_t);
extern int32_t 되돌림전문보내기(int32_t,int32_t,int32_t,int32_t), 되돌림전문받기(int32_t,int32_t);
extern int32_t 되돌림전문접속번호(int32_t), 되돌림전문주소(int32_t), 되돌림전문상대(int32_t), 되돌림전문닫기(int32_t);
extern int32_t 자바전문넣기(int32_t,int32_t),자바전문얻기(int32_t);
extern int32_t 되돌림흐름만들기(void),되돌림흐름묶기(int32_t,int32_t,int32_t),되돌림흐름듣기(int32_t,int32_t);
extern int32_t 되돌림흐름연결(int32_t,int32_t,int32_t),되돌림흐름연결받기(int32_t),되돌림흐름읽기(int32_t,int32_t),되돌림흐름쓰기(int32_t,int32_t);
extern int32_t 되돌림흐름접속번호(int32_t),되돌림흐름상대(int32_t),되돌림흐름닫기(int32_t);
static int 외부연결[24];
static int 임의주소[24], 양쪽수신창구[24], 전문외부상대[8], 묶인주소[8];
static int 외부번호(int 파일기술자) { return 파일기술자>=32 && 파일기술자<56 ? 외부연결[파일기술자-32]-1 : -1; }
static int 붙이기(int 파일기술자,int 유형) {
    if(파일기술자<32||파일기술자>=56)return -9;int 이전=외부번호(파일기술자);if(이전>=0)return 이전;
    int 개수=통신끝점만들기(유형);if(개수>=0)외부연결[파일기술자-32]=개수+1;return 개수;
}
int32_t 자바전문만들기(int32_t 첫째값,int32_t 둘째값,int32_t 문자값){return 되돌림전문만들기(첫째값,둘째값,문자값);}
int32_t 자바전문묶기(int32_t 파일기술자,int32_t 인터넷주소,int32_t Nùmaro_porta){
    if(인터넷주소==0x7f000001)return 되돌림전문묶기(파일기술자,인터넷주소,Nùmaro_porta);
    if(인터넷주소!=0&&인터넷주소!=망상태읽기(0,0))return -99;
    int 반환값=되돌림전문묶기(파일기술자,0,Nùmaro_porta);if(반환값<0)return 반환값;
    int 개수=붙이기(파일기술자,2);if(개수<0)return 개수;반환값=망주소묶기(개수,망상태읽기(0,0),되돌림전문접속번호(파일기술자));if(!반환값)묶인주소[파일기술자-32]=인터넷주소;return 반환값;
}
int32_t 자바전문보내기(int32_t 파일기술자,int32_t 인터넷주소,int32_t Nùmaro_porta,int32_t Dimension_in_byte){
    if(인터넷주소==0x7f000001)return 되돌림전문보내기(파일기술자,인터넷주소,Nùmaro_porta,Dimension_in_byte);
    if(Dimension_in_byte<0||Dimension_in_byte>512)return -90;if(Nùmaro_porta<1||Nùmaro_porta>65535)return -22;
    if(되돌림전문접속번호(파일기술자)<0)return -9;
    if(되돌림전문주소(파일기술자)==0x7f000001)return -101;
    int 개수=외부번호(파일기술자);if(개수<0){int 반환값=0;if(되돌림전문접속번호(파일기술자)==0)반환값=되돌림전문묶기(파일기술자,0,0);if(반환값<0)return 반환값;개수=붙이기(파일기술자,2);if(개수<0)return 개수;반환값=망주소묶기(개수,망상태읽기(0,0),되돌림전문접속번호(파일기술자));if(반환값<0)return 반환값;}
    unsigned char 자료[512];for(int 순번=0;순번<Dimension_in_byte;순번++)자료[순번]=자바전문얻기(순번);return 전문보내기(개수,자료,Dimension_in_byte,인터넷주소,Nùmaro_porta);
}
int32_t 자바전문받기(int32_t 파일기술자,int32_t Dimension_in_byte){
    int 개수=외부번호(파일기술자);if(개수<0)return 되돌림전문받기(파일기술자,Dimension_in_byte);if(Dimension_in_byte<0||Dimension_in_byte>512)return -22;
    int 내부값=되돌림전문받기(파일기술자,Dimension_in_byte);if(내부값!=-11){전문외부상대[파일기술자-32]=0;return 내부값;}
    unsigned char 자료[512];int 반환값=전문받기(개수,자료,Dimension_in_byte);if(반환값>=0)전문외부상대[파일기술자-32]=1;for(int 순번=0;순번<반환값;순번++)자바전문넣기(순번,자료[순번]);return 반환값;
}
int32_t 자바전문접속번호(int32_t 파일기술자){int 개수=외부번호(파일기술자);return 개수<0?되돌림전문접속번호(파일기술자):(int32_t)통신접속번호(개수);}
int32_t 자바전문주소(int32_t 파일기술자){return 외부번호(파일기술자)<0?되돌림전문주소(파일기술자):묶인주소[파일기술자-32];}
int32_t 자바전문상대(int32_t 파일기술자){int 개수=외부번호(파일기술자);return 개수<0||!전문외부상대[파일기술자-32]?되돌림전문상대(파일기술자):(int32_t)상대접속번호(개수);}
int32_t 자바전문원격주소(int32_t 파일기술자){int 개수=외부번호(파일기술자);return 개수<0||!전문외부상대[파일기술자-32]?0x7f000001:(int32_t)상대통신주소(개수);}
int32_t 자바전문닫기(int32_t 파일기술자){int 개수=외부번호(파일기술자);if(개수>=0){통신닫기(개수);외부연결[파일기술자-32]=0;}if(파일기술자>=32&&파일기술자<40)전문외부상대[파일기술자-32]=묶인주소[파일기술자-32]=0;return 되돌림전문닫기(파일기술자);}
int32_t 자바흐름만들기(void){return 되돌림흐름만들기();}
int32_t 자바흐름묶기(int32_t 파일기술자,int32_t 인터넷주소,int32_t Nùmaro_porta){
    if(인터넷주소==0||인터넷주소==0x7f000001){int 반환값=되돌림흐름묶기(파일기술자,인터넷주소,Nùmaro_porta);if(!반환값)임의주소[파일기술자-32]=인터넷주소==0;return 반환값;}
    if(인터넷주소!=망상태읽기(0,0))return -99;int 반환값=되돌림흐름묶기(파일기술자,0,Nùmaro_porta);if(반환값<0)return 반환값;
    int 개수=붙이기(파일기술자,1);return 개수<0?개수:망주소묶기(개수,인터넷주소,되돌림흐름접속번호(파일기술자));
}
int32_t 자바흐름듣기(int32_t 파일기술자,int32_t 연결대기한도){
    int 개수=외부번호(파일기술자);if(개수<0){int 반환값=되돌림흐름듣기(파일기술자,연결대기한도);if(반환값<0||!임의주소[파일기술자-32])return 반환값;
        개수=붙이기(파일기술자,1);if(개수<0)return 개수;반환값=망주소묶기(개수,망상태읽기(0,0),되돌림흐름접속번호(파일기술자));if(반환값<0)return 반환값;양쪽수신창구[파일기술자-32]=1;
    }return 연결대기한도<1?-22:연결기다리기(개수);
}
int32_t 자바흐름연결(int32_t 파일기술자,int32_t 인터넷주소,int32_t Nùmaro_porta){
    if(인터넷주소==0x7f000001 && 외부번호(파일기술자)<0)return 되돌림흐름연결(파일기술자,인터넷주소,Nùmaro_porta);
    if(되돌림흐름접속번호(파일기술자)<0)return -9;int 개수=붙이기(파일기술자,1);return 개수<0?개수:망연결하기(개수,인터넷주소,Nùmaro_porta);
}
int32_t 자바흐름연결받기(int32_t 파일기술자){
    int 개수=외부번호(파일기술자);if(개수<0)return 되돌림흐름연결받기(파일기술자);
    if(양쪽수신창구[파일기술자-32]){int 내부값=되돌림흐름연결받기(파일기술자);if(내부값!=-11)return 내부값;}
    int 상대=망연결받기(개수);if(상대<0)return 상대;
    int Destinasion=되돌림흐름만들기();if(Destinasion<0){통신닫기(상대);return Destinasion;}외부연결[Destinasion-32]=상대+1;return Destinasion;
}
int32_t 자바흐름읽기(int32_t 파일기술자,int32_t Dimension_in_byte){
    int 개수=외부번호(파일기술자);if(개수<0)return 되돌림흐름읽기(파일기술자,Dimension_in_byte);if(Dimension_in_byte<0||Dimension_in_byte>512)return -22;
    unsigned char 자료[512];int 반환값=통신읽기(개수,자료,Dimension_in_byte);for(int 순번=0;순번<반환값;순번++)자바전문넣기(순번,자료[순번]);return 반환값;
}
int32_t 자바흐름쓰기(int32_t 파일기술자,int32_t Dimension_in_byte){
    int 개수=외부번호(파일기술자);if(개수<0)return 되돌림흐름쓰기(파일기술자,Dimension_in_byte);if(Dimension_in_byte<0||Dimension_in_byte>512)return -22;
    unsigned char 자료[512];for(int 순번=0;순번<Dimension_in_byte;순번++)자료[순번]=자바전문얻기(순번);return 통신쓰기(개수,자료,Dimension_in_byte);
}
int32_t 자바흐름접속번호(int32_t 파일기술자){int 개수=외부번호(파일기술자);return 개수<0?되돌림흐름접속번호(파일기술자):(int32_t)통신접속번호(개수);}
int32_t 자바흐름상대(int32_t 파일기술자){int 개수=외부번호(파일기술자);return 개수<0?되돌림흐름상대(파일기술자):(int32_t)상대접속번호(개수);}
int32_t 자바흐름주소(int32_t 파일기술자){return 외부번호(파일기술자)<0?0x7f000001:양쪽수신창구[파일기술자-32]?0:망상태읽기(0,0);}
int32_t 자바흐름닫기(int32_t 파일기술자){int 개수=외부번호(파일기술자);if(개수>=0){통신닫기(개수);외부연결[파일기술자-32]=0;}if(파일기술자>=40&&파일기술자<56)임의주소[파일기술자-32]=양쪽수신창구[파일기술자-32]=0;return 되돌림흐름닫기(파일기술자);}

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
