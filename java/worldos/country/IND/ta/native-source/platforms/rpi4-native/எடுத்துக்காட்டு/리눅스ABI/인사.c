/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long அடைவு, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=அடைவு;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int நீளம்_மதிப்பு(const char *உரை) { int 수=0;while(உரை[수])수++;return 수; }
static int வெளியீட்டு_இடம்(const char *உரை) { int 수=நீளம்_மதிப்பு(உரை);return 호출(64,1,(long)உரை,수,0)==수; }
int main(int 인수수,char **செயலுருபுகள்) {
    if(인수수!=2 || !செயலுருபுகள்[0] || !செயலுருபுகள்[1] || செயலுருபுகள்[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char உள்ளடக்கம்_மதிப்பு[]="LINUX ELF FILE IO\n";
    long ஆவணமாக்கம்=호출(56,-100,(long)"linux.txt",578,0600);
    if(ஆவணமாக்கம்<0)return 5;
    if(호출(64,ஆவணமாக்கம்,(long)உள்ளடக்கம்_மதிப்பு,sizeof(உள்ளடக்கம்_மதிப்பு)-1,0)!=sizeof(உள்ளடக்கம்_மதிப்பு)-1)return 6;
    if(호출(62,ஆவணமாக்கம்,0,0,0)!=0)return 7;
    char 읽은글[sizeof(உள்ளடக்கம்_மதிப்பு)]={0};
    if(호출(63,ஆவணமாக்கம்,(long)읽은글,sizeof(உள்ளடக்கம்_மதிப்பு)-1,0)!=sizeof(உள்ளடக்கம்_மதிப்பு)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(உள்ளடக்கம்_மதிப்பு);순번++)if(உள்ளடக்கம்_மதிப்பு[순번]!=읽은글[순번])return 9;
    if(호출(57,ஆவணமாக்கம்,0,0,0))return 10;
    long நேர_மதிப்பு[2];if(호출(113,1,(long)நேர_மதிப்பு,0,0) || நேர_மதிப்பு[1]<0 || நேர_மதிப்பு[1]>=1000000000)return 11;
    if(!வெளியீட்டு_இடம்("LINUX ARM64 ELF PASS\n") || !வெளியீட்டு_இடம்(செயலுருபுகள்[1]) || !வெளியீட்டு_இடம்("\n"))return 12;
    return 0;
}
