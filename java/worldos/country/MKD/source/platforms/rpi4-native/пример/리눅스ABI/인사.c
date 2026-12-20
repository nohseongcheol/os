/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long INDEX, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=INDEX;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int должина_VALUE(const char *Текст) { int 수=0;while(Текст[수])수++;return 수; }
static int излезен_податок(const char *Текст) { int 수=должина_VALUE(Текст);return 호출(64,1,(long)Текст,수,0)==수; }
int main(int аргумент_COUNT,char **Аргументи) {
    if(аргумент_COUNT!=2 || !Аргументи[0] || !Аргументи[1] || Аргументи[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char Содржина_VALUE[]="LINUX ELF FILE IO\n";
    long документација=호출(56,-100,(long)"linux.txt",578,0600);
    if(документација<0)return 5;
    if(호출(64,документација,(long)Содржина_VALUE,sizeof(Содржина_VALUE)-1,0)!=sizeof(Содржина_VALUE)-1)return 6;
    if(호출(62,документација,0,0,0)!=0)return 7;
    char 읽은글[sizeof(Содржина_VALUE)]={0};
    if(호출(63,документација,(long)읽은글,sizeof(Содржина_VALUE)-1,0)!=sizeof(Содржина_VALUE)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(Содржина_VALUE);순번++)if(Содржина_VALUE[순번]!=읽은글[순번])return 9;
    if(호출(57,документација,0,0,0))return 10;
    long TIME_VALUE[2];if(호출(113,1,(long)TIME_VALUE,0,0) || TIME_VALUE[1]<0 || TIME_VALUE[1]>=1000000000)return 11;
    if(!излезен_податок("LINUX ARM64 ELF PASS\n") || !излезен_податок(Аргументи[1]) || !излезен_податок("\n"))return 12;
    return 0;
}
