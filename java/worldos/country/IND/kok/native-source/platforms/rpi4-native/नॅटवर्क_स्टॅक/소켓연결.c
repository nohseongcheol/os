#include "../명명/기계연결이름.h"
/* Preserve the deterministic Java loopback endpoints; route external IPv4 to lwIP. */
#include "नॅटवर्क_स्टॅक.h"
extern int32_t 되돌림전문만들기(int32_t,int32_t,int32_t), 되돌림전문묶기(int32_t,int32_t,int32_t);
extern int32_t 되돌림전문보내기(int32_t,int32_t,int32_t,int32_t), 되돌림전문받기(int32_t,int32_t);
extern int32_t 되돌림전문접속번호(int32_t), 되돌림전문주소(int32_t), 되돌림전문상대(int32_t), 되돌림전문닫기(int32_t);
extern int32_t 자바전문넣기(int32_t,int32_t),자바전문얻기(int32_t);
extern int32_t 되돌림흐름만들기(void),되돌림흐름묶기(int32_t,int32_t,int32_t),되돌림흐름듣기(int32_t,int32_t);
extern int32_t 되돌림흐름연결(int32_t,int32_t,int32_t),되돌림흐름연결받기(int32_t),되돌림흐름읽기(int32_t,int32_t),되돌림흐름쓰기(int32_t,int32_t);
extern int32_t 되돌림흐름접속번호(int32_t),되돌림흐름상대(int32_t),되돌림흐름닫기(int32_t);
static int 외부연결[24];
static int 임의주소[24], 양쪽수신창구[24], 전문외부상대[8], 묶인주소[8];
static int 외부번호(int फायल_हँडल) { return फायल_हँडल>=32 && फायल_हँडल<56 ? 외부연결[फायल_हँडल-32]-1 : -1; }
static int दसोवचें_SMS(int फायल_हँडल,int TYPE_वर्ग) {
    if(फायल_हँडल<32||फायल_हँडल>=56)return -9;int 이전=외부번호(फायल_हँडल);if(이전>=0)return 이전;
    int आयटम_COUNT=통신끝점만들기(TYPE_वर्ग);if(आयटम_COUNT>=0)외부연결[फायल_हँडल-32]=आयटम_COUNT+1;return आयटम_COUNT;
}
int32_t 자바전문만들기(int32_t 첫째값,int32_t SECOND_मोल,int32_t वर्ण_कोड){return 되돌림전문만들기(첫째값,SECOND_मोल,वर्ण_कोड);}
int32_t 자바전문묶기(int32_t फायल_हँडल,int32_t माजाळ्याचो_नामो,int32_t 접속번호){
    if(माजाळ्याचो_नामो==0x7f000001)return 되돌림전문묶기(फायल_हँडल,माजाळ्याचो_नामो,접속번호);
    if(माजाळ्याचो_नामो!=0&&माजाळ्याचो_नामो!=망상태읽기(0,0))return -99;
    int 반환값=되돌림전문묶기(फायल_हँडल,0,접속번호);if(반환값<0)return 반환값;
    int आयटम_COUNT=दसोवचें_SMS(फायल_हँडल,2);if(आयटम_COUNT<0)return आयटम_COUNT;반환값=망주소묶기(आयटम_COUNT,망상태읽기(0,0),되돌림전문접속번호(फायल_हँडल));if(!반환값)묶인주소[फायल_हँडल-32]=माजाळ्याचो_नामो;return 반환값;
}
int32_t 자바전문보내기(int32_t फायल_हँडल,int32_t माजाळ्याचो_नामो,int32_t 접속번호,int32_t आवाठ){
    if(माजाळ्याचो_नामो==0x7f000001)return 되돌림전문보내기(फायल_हँडल,माजाळ्याचो_नामो,접속번호,आवाठ);
    if(आवाठ<0||आवाठ>512)return -90;if(접속번호<1||접속번호>65535)return -22;
    if(되돌림전문접속번호(फायल_हँडल)<0)return -9;
    if(되돌림전문주소(फायल_हँडल)==0x7f000001)return -101;
    int आयटम_COUNT=외부번호(फायल_हँडल);if(आयटम_COUNT<0){int 반환값=0;if(되돌림전문접속번호(फायल_हँडल)==0)반환값=되돌림전문묶기(फायल_हँडल,0,0);if(반환값<0)return 반환값;आयटम_COUNT=दसोवचें_SMS(फायल_हँडल,2);if(आयटम_COUNT<0)return आयटम_COUNT;반환값=망주소묶기(आयटम_COUNT,망상태읽기(0,0),되돌림전문접속번호(फायल_हँडल));if(반환값<0)return 반환값;}
    unsigned char डेटा[512];for(int 순번=0;순번<आवाठ;순번++)डेटा[순번]=자바전문얻기(순번);return 전문보내기(आयटम_COUNT,डेटा,आवाठ,माजाळ्याचो_नामो,접속번호);
}
int32_t 자바전문받기(int32_t फायल_हँडल,int32_t आवाठ){
    int आयटम_COUNT=외부번호(फायल_हँडल);if(आयटम_COUNT<0)return 되돌림전문받기(फायल_हँडल,आवाठ);if(आवाठ<0||आवाठ>512)return -22;
    int थळावो=되돌림전문받기(फायल_हँडल,आवाठ);if(थळावो!=-11){전문외부상대[फायल_हँडल-32]=0;return थळावो;}
    unsigned char डेटा[512];int 반환값=전문받기(आयटम_COUNT,डेटा,आवाठ);if(반환값>=0)전문외부상대[फायल_हँडल-32]=1;for(int 순번=0;순번<반환값;순번++)자바전문넣기(순번,डेटा[순번]);return 반환값;
}
int32_t 자바전문접속번호(int32_t फायल_हँडल){int आयटम_COUNT=외부번호(फायल_हँडल);return आयटम_COUNT<0?되돌림전문접속번호(फायल_हँडल):(int32_t)통신접속번호(आयटम_COUNT);}
int32_t 자바전문주소(int32_t फायल_हँडल){return 외부번호(फायल_हँडल)<0?되돌림전문주소(फायल_हँडल):묶인주소[फायल_हँडल-32];}
int32_t 자바전문상대(int32_t फायल_हँडल){int आयटम_COUNT=외부번호(फायल_हँडल);return आयटम_COUNT<0||!전문외부상대[फायल_हँडल-32]?되돌림전문상대(फायल_हँडल):(int32_t)상대접속번호(आयटम_COUNT);}
int32_t 자바전문원격주소(int32_t फायल_हँडल){int आयटम_COUNT=외부번호(फायल_हँडल);return आयटम_COUNT<0||!전문외부상대[फायल_हँडल-32]?0x7f000001:(int32_t)상대통신주소(आयटम_COUNT);}
int32_t 자바전문닫기(int32_t फायल_हँडल){int आयटम_COUNT=외부번호(फायल_हँडल);if(आयटम_COUNT>=0){शेवट_नॅटवर्क(आयटम_COUNT);외부연결[फायल_हँडल-32]=0;}if(फायल_हँडल>=32&&फायल_हँडल<40)전문외부상대[फायल_हँडल-32]=묶인주소[फायल_हँडल-32]=0;return 되돌림전문닫기(फायल_हँडल);}
int32_t 자바흐름만들기(void){return 되돌림흐름만들기();}
int32_t 자바흐름묶기(int32_t फायल_हँडल,int32_t माजाळ्याचो_नामो,int32_t 접속번호){
    if(माजाळ्याचो_नामो==0||माजाळ्याचो_नामो==0x7f000001){int 반환값=되돌림흐름묶기(फायल_हँडल,माजाळ्याचो_नामो,접속번호);if(!반환값)임의주소[फायल_हँडल-32]=माजाळ्याचो_नामो==0;return 반환값;}
    if(माजाळ्याचो_नामो!=망상태읽기(0,0))return -99;int 반환값=되돌림흐름묶기(फायल_हँडल,0,접속번호);if(반환값<0)return 반환값;
    int आयटम_COUNT=दसोवचें_SMS(फायल_हँडल,1);return आयटम_COUNT<0?आयटम_COUNT:망주소묶기(आयटम_COUNT,माजाळ्याचो_नामो,되돌림흐름접속번호(फायल_हँडल));
}
int32_t 자바흐름듣기(int32_t फायल_हँडल,int32_t 연결대기한도){
    int आयटम_COUNT=외부번호(फायल_हँडल);if(आयटम_COUNT<0){int 반환값=되돌림흐름듣기(फायल_हँडल,연결대기한도);if(반환값<0||!임의주소[फायल_हँडल-32])return 반환값;
        आयटम_COUNT=दसोवचें_SMS(फायल_हँडल,1);if(आयटम_COUNT<0)return आयटम_COUNT;반환값=망주소묶기(आयटम_COUNT,망상태읽기(0,0),되돌림흐름접속번호(फायल_हँडल));if(반환값<0)return 반환값;양쪽수신창구[फायल_हँडल-32]=1;
    }return 연결대기한도<1?-22:연결기다리기(आयटम_COUNT);
}
int32_t 자바흐름연결(int32_t फायल_हँडल,int32_t माजाळ्याचो_नामो,int32_t 접속번호){
    if(माजाळ्याचो_नामो==0x7f000001 && 외부번호(फायल_हँडल)<0)return 되돌림흐름연결(फायल_हँडल,माजाळ्याचो_नामो,접속번호);
    if(되돌림흐름접속번호(फायल_हँडल)<0)return -9;int आयटम_COUNT=दसोवचें_SMS(फायल_हँडल,1);return आयटम_COUNT<0?आयटम_COUNT:망연결하기(आयटम_COUNT,माजाळ्याचो_नामो,접속번호);
}
int32_t 자바흐름연결받기(int32_t फायल_हँडल){
    int आयटम_COUNT=외부번호(फायल_हँडल);if(आयटम_COUNT<0)return 되돌림흐름연결받기(फायल_हँडल);
    if(양쪽수신창구[फायल_हँडल-32]){int थळावो=되돌림흐름연결받기(फायल_हँडल);if(थळावो!=-11)return थळावो;}
    int पीयर_मोल=망연결받기(आयटम_COUNT);if(पीयर_मोल<0)return पीयर_मोल;
    int लक्ष्य=되돌림흐름만들기();if(लक्ष्य<0){शेवट_नॅटवर्क(पीयर_मोल);return लक्ष्य;}외부연결[लक्ष्य-32]=पीयर_मोल+1;return लक्ष्य;
}
int32_t 자바흐름읽기(int32_t फायल_हँडल,int32_t आवाठ){
    int आयटम_COUNT=외부번호(फायल_हँडल);if(आयटम_COUNT<0)return 되돌림흐름읽기(फायल_हँडल,आवाठ);if(आवाठ<0||आवाठ>512)return -22;
    unsigned char डेटा[512];int 반환값=통신읽기(आयटम_COUNT,डेटा,आवाठ);for(int 순번=0;순번<반환값;순번++)자바전문넣기(순번,डेटा[순번]);return 반환값;
}
int32_t 자바흐름쓰기(int32_t फायल_हँडल,int32_t आवाठ){
    int आयटम_COUNT=외부번호(फायल_हँडल);if(आयटम_COUNT<0)return 되돌림흐름쓰기(फायल_हँडल,आवाठ);if(आवाठ<0||आवाठ>512)return -22;
    unsigned char डेटा[512];for(int 순번=0;순번<आवाठ;순번++)डेटा[순번]=자바전문얻기(순번);return 통신쓰기(आयटम_COUNT,डेटा,आवाठ);
}
int32_t 자바흐름접속번호(int32_t फायल_हँडल){int आयटम_COUNT=외부번호(फायल_हँडल);return आयटम_COUNT<0?되돌림흐름접속번호(फायल_हँडल):(int32_t)통신접속번호(आयटम_COUNT);}
int32_t 자바흐름상대(int32_t फायल_हँडल){int आयटम_COUNT=외부번호(फायल_हँडल);return आयटम_COUNT<0?되돌림흐름상대(फायल_हँडल):(int32_t)상대접속번호(आयटम_COUNT);}
int32_t 자바흐름주소(int32_t फायल_हँडल){return 외부번호(फायल_हँडल)<0?0x7f000001:양쪽수신창구[फायल_हँडल-32]?0:망상태읽기(0,0);}
int32_t 자바흐름닫기(int32_t फायल_हँडल){int आयटम_COUNT=외부번호(फायल_हँडल);if(आयटम_COUNT>=0){शेवट_नॅटवर्क(आयटम_COUNT);외부연결[फायल_हँडल-32]=0;}if(फायल_हँडल>=40&&फायल_हँडल<56)임의주소[फायल_हँडल-32]=양쪽수신창구[फायल_हँडल-32]=0;return 되돌림흐름닫기(फायल_हँडल);}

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
