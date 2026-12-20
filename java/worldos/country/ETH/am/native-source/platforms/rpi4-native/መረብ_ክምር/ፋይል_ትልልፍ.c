#include "../명명/기계연결이름.h"
/* Passive FTP service in EL1. Uploads commit to the Java RAM VFS only after EOF. */
#include "መረብ_ክምር.h"
#include "string.h"
#include "파일규약.h"
extern uintptr_t 보드밀리초(void);
extern int32_t 자바파일항목길이(int32_t), 자바파일항목바이트(int32_t,int32_t), 자바파일항목크기(int32_t);
extern int32_t 자바파일항목개수(void);
static int 수신창구 = -1, ቁጥጥር = -1, በእጅ_ግንኙነት = -1, ውሂብ = -1;
static unsigned 로그인됨, ተጠቃሚ_እሺ, መስመር_መጠን_ቀይር, 줄오류, ጨርሰህ_ውጣ_ፕሮግራም, 수행작업, 사용량, 보낸수, 실패여부;
static unsigned መልስ_መጠን_ቀይር, 응답전송량, ቀጣይ_የወደብ_ቁጥር;
static uint32_t ድርጊት;
static char መስመር[256], 응답모음[2048], ፋይል_ምዝግብ_ስም[64], ትልልፍ_ስም[64];
static unsigned char ትልልፍ_ዞን[16384];
static int 같은지(const char *첫째값, const char *둘째값) { while (*첫째값 && *첫째값 == *둘째값) { 첫째값++; 둘째값++; } return *첫째값 == *둘째값; }
static void መልስ(const char *ኅብረቁምፊ_ውሂብ) {
    size_t 개수 = strlen(ኅብረቁምፊ_ውሂብ);
    if (응답전송량) { memmove(응답모음, 응답모음 + 응답전송량, መልስ_መጠን_ቀይር - 응답전송량); መልስ_መጠን_ቀይር -= 응답전송량; 응답전송량 = 0; }
    if (개수 > sizeof(응답모음) - መልስ_መጠን_ቀይር) { ጨርሰህ_ውጣ_ፕሮግራም = 1; return; }
    memcpy(응답모음 + መልስ_መጠን_ቀይር, ኅብረቁምፊ_ውሂብ, 개수); መልስ_መጠን_ቀይር += 개수;
}
static void 수치(unsigned እሴት, char *ልኬት_ውሂብ, unsigned *개수) {
    char 숫자수[10]; unsigned 항목수 = 0;
    do { 숫자수[항목수++] = '0' + እሴት % 10; እሴት /= 10; } while (እሴት);
    while (항목수) ልኬት_ውሂብ[(*개수)++] = 숫자수[--항목수];
}
static void አቁም_ትልልፍ(void) {
    if (ውሂብ >= 0) ዝጋ_መረብ(ውሂብ); if (በእጅ_ግንኙነት >= 0) ዝጋ_መረብ(በእጅ_ግንኙነት);
    ውሂብ = በእጅ_ግንኙነት = -1; 수행작업 = 사용량 = 보낸수 = 실패여부 = 0;
}
static void ግንኙነት_አቋርጥ(void) {
    አቁም_ትልልፍ(); if (ቁጥጥር >= 0) ዝጋ_መረብ(ቁጥጥር); ቁጥጥር = -1;
    로그인됨 = ተጠቃሚ_እሺ = መስመር_መጠን_ቀይር = 줄오류 = መልስ_መጠን_ቀይር = 응답전송량 = ጨርሰህ_ውጣ_ፕሮግራም = 0;
}
int ፋይል_ትልልፍ_ቁጥጥር(int ተግባር) {
    if (ተግባር == 2) return 수신창구 >= 0;
    if (ተግባር == 0) { ግንኙነት_አቋርጥ(); if (수신창구 >= 0) ዝጋ_መረብ(수신창구); 수신창구 = -1; return 0; }
    if (ተግባር != 1) return -22; if (수신창구 >= 0) return 0;
    수신창구 = 통신끝점만들기(1); if (수신창구 < 0) return 수신창구;
    int 반환값 = 망주소묶기(수신창구, 망상태읽기(0,0), 21); if (!반환값) 반환값 = 연결기다리기(수신창구);
    if (반환값 < 0) { ዝጋ_መረብ(수신창구); 수신창구 = -1; } return 반환값;
}
static int መተላለፊያ(const char *ስም) {
    unsigned 개수 = 0; if (*ስም == '/') ስም++;
    if (!*ስም || 같은지(ስም, ".") || 같은지(ስም, "..")) return 0;
    ፋይል_ምዝግብ_ስም[개수++] = '/';
    while (*ስም) {
        unsigned char የቁምፊ_ኮድ = *ስም++;
        if (개수 >= 63 || የቁምፊ_ኮድ < 32 || የቁምፊ_ኮድ == 127 || የቁምፊ_ኮድ == '/' || የቁምፊ_ኮድ == '\\') return 0;
        ፋይል_ምዝግብ_ስም[개수++] = የቁምፊ_ኮድ;
    }
    ፋይል_ምዝግብ_ስም[개수] = 0; return 1;
}
static void ላክ_ዝርዝር(int 상세정보) {
    사용량 = 보낸수 = 0;
    for (int 순번 = 0; 순번 < 자바파일항목개수(); 순번++) {
        int 개수 = 자바파일항목길이(순번); if (개수 <= 0) continue;
        const char *앞부분 = 상세정보 == 2 ? "type=file;size=" : 상세정보 == 1 ? "-rw-rw-rw- 1 user user " : "";
        unsigned 항목수 = strlen(앞부분); memcpy(ትልልፍ_ዞን + 사용량, 앞부분, 항목수); 사용량 += 항목수;
        if (상세정보) 수치(자바파일항목크기(순번), (char *)ትልልፍ_ዞን, &사용량);
        const char *뒷부분 = 상세정보 == 2 ? "; " : 상세정보 == 1 ? " Jan 01 00:00 " : "";
        항목수 = strlen(뒷부분); memcpy(ትልልፍ_ዞን + 사용량, 뒷부분, 항목수); 사용량 += 항목수;
        for (int 안쪽순번 = 0; 안쪽순번 < 개수; 안쪽순번++) ትልልፍ_ዞን[사용량++] = 자바파일항목바이트(순번,안쪽순번);
        ትልልፍ_ዞን[사용량++] = '\r'; ትልልፍ_ዞን[사용량++] = '\n';
    }
}
static void አዘጋጅ_በእጅ_ግንኙነት(int 확장여부) {
    if (수행작업) { መልስ("450 Transfer in progress\r\n"); return; }
    አቁም_ትልልፍ(); በእጅ_ግንኙነት = 통신끝점만들기(1);
    if (በእጅ_ግንኙነት >= 0) 통신주소재사용(በእጅ_ግንኙነት);
    unsigned የወደብ_ቁጥር = 50000 + ቀጣይ_የወደብ_ቁጥር++ % 8;
    if (በእጅ_ግንኙነት < 0 || 망주소묶기(በእጅ_ግንኙነት, 망상태읽기(0,0), የወደብ_ቁጥር) || 연결기다리기(በእጅ_ግንኙነት)) {
        አቁም_ትልልፍ(); መልስ("425 Cannot open passive listener\r\n"); return;
    }
    char 응답자료[96]; const char *앞부분 = 확장여부 ? "229 Entering Extended Passive Mode (|||" : "227 Entering Passive Mode (";
    unsigned 개수 = strlen(앞부분); memcpy(응답자료, 앞부분, 개수);
    if (확장여부) { 수치(የወደብ_ቁጥር, 응답자료, &개수); 응답자료[개수++] = '|'; }
    else {
        uint32_t አድራሻ=망상태읽기(0,0);
        for (int በቦታ_አስቀመጠ_መረጃ_ጠቆመ=24;በቦታ_አስቀመጠ_መረጃ_ጠቆመ>=0;በቦታ_አስቀመጠ_መረጃ_ጠቆመ-=8) { 수치((አድራሻ>>በቦታ_አስቀመጠ_መረጃ_ጠቆመ)&255,응답자료,&개수);응답자료[개수++]=','; }
        수치(የወደብ_ቁጥር / 256, 응답자료, &개수); 응답자료[개수++] = ','; 수치(የወደብ_ቁጥር % 256, 응답자료, &개수);
    }
    응답자료[개수++] = ')'; 응답자료[개수++] = '\r'; 응답자료[개수++] = '\n'; 응답자료[개수] = 0; መልስ(응답자료);
}
static void ትእዛዝ(void) {
    መስመር[መስመር_መጠን_ቀይር] = 0;
    char *부가인수 = መስመር; while (*부가인수 && *부가인수 != ' ') { if (*부가인수 >= 'a' && *부가인수 <= 'z') *부가인수 -= 32; 부가인수++; }
    if (*부가인수) *부가인수++ = 0; while (*부가인수 == ' ') 부가인수++;
    if (같은지(መስመር, "QUIT")) { አቁም_ትልልፍ(); መልስ("221 Goodbye\r\n"); ጨርሰህ_ውጣ_ፕሮግራም = 1; return; }
    if (같은지(መስመር, "NOOP")) { መልስ("200 OK\r\n"); return; }
    if (같은지(መስመር, "SYST")) { መልስ("215 UNIX Type: L8\r\n"); return; }
    if (같은지(መስመር, "FEAT")) { መልስ("211-Features\r\n UTF8\r\n EPSV\r\n SIZE\r\n MLST type*;size*;\r\n211 End\r\n"); return; }
    if (같은지(መስመር, "USER")) { 로그인됨 = 0; ተጠቃሚ_እሺ = 같은지(부가인수, "anonymous") || 같은지(부가인수, "jkoros"); መልስ(ተጠቃሚ_እሺ ? "331 Password required\r\n" : "530 Unknown user\r\n"); return; }
    if (같은지(መስመር, "PASS")) { 로그인됨 = ተጠቃሚ_እሺ; መልስ(로그인됨 ? "230 Anonymous RAM workspace\r\n" : "530 Send USER first\r\n"); return; }
    if (!로그인됨) { መልስ("530 Login first\r\n"); return; }
    if (같은지(መስመር, "PWD")) መልስ("257 \"/\"\r\n");
    else if (같은지(መስመር, "CWD")) መልስ(같은지(부가인수, "/") || 같은지(부가인수, ".") ? "250 Root directory\r\n" : "550 Root files only\r\n");
    else if (같은지(መስመር, "TYPE")) መልስ(같은지(부가인수, "I") || 같은지(부가인수, "A") ? "200 Type set\r\n" : "504 Unsupported type\r\n");
    else if (같은지(መስመር, "OPTS")) መልስ(같은지(부가인수, "UTF8 ON") ? "200 UTF8 enabled\r\n" : "501 Unsupported option\r\n");
    else if (같은지(መስመር, "PASV")) አዘጋጅ_በእጅ_ግንኙነት(0);
    else if (같은지(መስመር, "EPSV")) { if (*부가인수 && !같은지(부가인수, "1")) መልስ("522 IPv4 only\r\n"); else አዘጋጅ_በእጅ_ግንኙነት(1); }
    else if (같은지(መስመር, "ABOR")) { አቁም_ትልልፍ(); መልስ("226 Transfer aborted\r\n"); }
    else if (같은지(መስመር, "DELE")) { መልስ(መተላለፊያ(부가인수) && pk_unlink(ፋይል_ምዝግብ_ስም) == 0 ? "250 Deleted\r\n" : "550 Cannot delete file\r\n"); }
    else if (같은지(መስመር, "LIST") || 같은지(መስመር, "NLST") || 같은지(መስመር, "MLSD")) {
        if (수행작업) { መልስ("450 Transfer in progress\r\n"); return; }
        if (በእጅ_ግንኙነት < 0 && ውሂብ < 0) { መልስ("425 Use PASV or EPSV\r\n"); return; }
        if (*부가인수 && !같은지(부가인수,"/") && !같은지(부가인수,".") && !같은지(부가인수,"-a") && !같은지(부가인수,"-l") && !같은지(부가인수,"-la")) { መልስ("550 Root listing only\r\n"); return; }
        ላክ_ዝርዝር(같은지(መስመር,"MLSD") ? 2 : 같은지(መስመር,"LIST") ? 1 : 0); 수행작업 = 2;
        መልስ("150 Opening directory listing\r\n");
    }
    else if (같은지(መስመር, "SIZE")) {
        if (!መተላለፊያ(부가인수)) { መልስ("550 Invalid filename\r\n"); return; }
        int ፋይል_እጀታ = pk_open(ፋይል_ምዝግብ_ስም, ተነባቢ_ብቻ_እሴት, 0); if (ፋይል_እጀታ < 0) { መልስ("550 File unavailable\r\n"); return; }
        int መጠን = pk_size(ፋይል_እጀታ); pk_close(ፋይል_እጀታ); char 응답자료[32] = "213 "; unsigned 개수 = 4;
        수치(መጠን, 응답자료, &개수); 응답자료[개수++] = '\r'; 응답자료[개수++] = '\n'; 응답자료[개수] = 0; መልስ(응답자료);
    } else if (같은지(መስመር, "STOR") || 같은지(መስመር, "RETR")) {
        if (수행작업) { መልስ("450 Transfer in progress\r\n"); return; }
        if (በእጅ_ግንኙነት < 0 && ውሂብ < 0) { መልስ("425 Use PASV or EPSV\r\n"); return; }
        if (!መተላለፊያ(부가인수)) { መልስ("550 Invalid filename\r\n"); return; }
        수행작업 = 같은지(መስመር, "STOR") ? 1 : 2; 사용량 = 보낸수 = 실패여부 = 0;
        memcpy(ትልልፍ_ስም, ፋይል_ምዝግብ_ስም, strlen(ፋይል_ምዝግብ_ስም) + 1);
        if (수행작업 == 2) {
            int ፋይል_እጀታ = pk_open(ፋይል_ምዝግብ_ስም, ተነባቢ_ብቻ_እሴት, 0);
            if (ፋይል_እጀታ < 0) { 수행작업 = 0; መልስ("550 File unavailable\r\n"); return; }
            int 개수 = pk_read(ፋይል_እጀታ, ትልልፍ_ዞን, sizeof(ትልልፍ_ዞን)); pk_close(ፋይል_እጀታ);
            if (개수 < 0) { 수행작업 = 0; መልስ("451 Read failed\r\n"); return; } 사용량 = 개수;
        }
        መልስ("150 Opening binary data connection\r\n");
    } else መልስ("502 Command not implemented\r\n");
}
void 파일전송살피기(void) {
    if (수신창구 < 0) return;
    int ገቢ_ግንኙነት = 망연결받기(수신창구);
    if (ገቢ_ግንኙነት >= 0) {
        if (ቁጥጥር >= 0) { 통신쓰기(ገቢ_ግንኙነት, "421 One session at a time\r\n", 27); ዝጋ_መረብ(ገቢ_ግንኙነት); }
        else { ቁጥጥር = ገቢ_ግንኙነት; ድርጊት = 보드밀리초(); መልስ("220 jkoros native ARM64 FTP ready\r\n"); }
    }
    if (ቁጥጥር < 0) return;
    if ((uint32_t)(보드밀리초() - ድርጊት) > 60000) { ግንኙነት_አቋርጥ(); return; }
    if (!ጨርሰህ_ውጣ_ፕሮግራም) for (unsigned 처리한도 = 0; 처리한도 < 256; 처리한도++) {
        unsigned char የቁምፊ_ኮድ; int 반환값 = 통신읽기(ቁጥጥር, &የቁምፊ_ኮድ, 1);
        if (반환값 == -11) break; if (반환값 <= 0) { ግንኙነት_አቋርጥ(); return; } ድርጊት = 보드밀리초();
        if (የቁምፊ_ኮድ == '\n') { if (줄오류) መልስ("500 Command too long or invalid\r\n"); else ትእዛዝ(); መስመር_መጠን_ቀይር = 줄오류 = 0; if (ጨርሰህ_ውጣ_ፕሮግራም) break; }
        else if (የቁምፊ_ኮድ != '\r') { if (!የቁምፊ_ኮድ || መስመር_መጠን_ቀይር >= sizeof(መስመር) - 1) 줄오류 = 1; else መስመር[መስመር_መጠን_ቀይር++] = የቁምፊ_ኮድ; }
    }
    if (በእጅ_ግንኙነት >= 0 && ውሂብ < 0) {
        int 반환값 = 망연결받기(በእጅ_ግንኙነት);
        if (반환값 >= 0) {
            if (상대통신주소(반환값) != 상대통신주소(ቁጥጥር)) ዝጋ_መረብ(반환값);
            else { ውሂብ = 반환값; ዝጋ_መረብ(በእጅ_ግንኙነት); በእጅ_ግንኙነት = -1; ድርጊት = 보드밀리초(); }
        }
    }
    if (수행작업 == 1 && ውሂብ >= 0) for (unsigned 처리한도 = 0; 처리한도 < 8; 처리한도++) {
        unsigned char ውሂብ_አግድ[512]; int 개수 = 통신읽기(ውሂብ, ውሂብ_አግድ, sizeof(ውሂብ_አግድ));
        if (개수 == -11) break;
        if (개수 < 0) { አቁም_ትልልፍ(); መልስ("426 Data connection failed\r\n"); break; }
        ድርጊት = 보드밀리초();
        if (개수 == 0) {
            int ልኬት = -1;
            if (!실패여부) {
                int ፋይል_እጀታ = pk_open(ትልልፍ_ስም, 쓰기전용 | 없으면만들기 | 내용비우기, 0600);
                if (ፋይል_እጀታ >= 0) { ልኬት = pk_write(ፋይል_እጀታ, ትልልፍ_ዞን, 사용량); pk_close(ፋይል_እጀታ); }
            }
            int 성공여부 = !실패여부 && ልኬት == (int)사용량; አቁም_ትልልፍ(); መልስ(성공여부 ? "226 Upload committed to RAM\r\n" : "552 File exceeds RAM limit or storage full\r\n"); break;
        }
        if ((unsigned)개수 > sizeof(ትልልፍ_ዞን) - 사용량) 실패여부 = 1;
        if (!실패여부) { memcpy(ትልልፍ_ዞን + 사용량, ውሂብ_አግድ, 개수); 사용량 += 개수; }
    }
    if (수행작업 == 2 && ውሂብ >= 0) {
        int 개수 = 통신쓰기(ውሂብ, ትልልፍ_ዞን + 보낸수, 사용량 - 보낸수);
        if (개수 >= 0) { 보낸수 += 개수; ድርጊት = 보드밀리초(); if (보낸수 == 사용량) { አቁም_ትልልፍ(); መልስ("226 Transfer complete\r\n"); } }
        else if (개수 != -11) { አቁም_ትልልፍ(); መልስ("426 Data connection failed\r\n"); }
    }
    if (응답전송량 < መልስ_መጠን_ቀይር) {
        int 개수 = 통신쓰기(ቁጥጥር, 응답모음 + 응답전송량, መልስ_መጠን_ቀይር - 응답전송량);
        if (개수 > 0) 응답전송량 += 개수; else if (개수 != -11) { ግንኙነት_አቋርጥ(); return; }
    }
    if (응답전송량 == መልስ_መጠን_ቀይር) { መልስ_መጠን_ቀይር = 응답전송량 = 0; if (ጨርሰህ_ውጣ_ፕሮግራም) ግንኙነት_አቋርጥ(); }
}

extern __typeof__(ፋይል_ትልልፍ_ቁጥጥር) ftp_control __attribute__((alias("ፋይል_ትልልፍ_ቁጥጥር")));
extern __typeof__(파일전송살피기) ftp_poll __attribute__((alias("파일전송살피기")));
