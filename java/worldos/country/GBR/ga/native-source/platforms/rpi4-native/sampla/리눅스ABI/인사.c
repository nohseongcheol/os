/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long INDEX, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=INDEX;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int fad_VALUE(const char *Téacs) { int 수=0;while(Téacs[수])수++;return 수; }
static int Aschur(const char *Téacs) { int 수=fad_VALUE(Téacs);return 호출(64,1,(long)Téacs,수,0)==수; }
int main(int argóint_COUNT,char **Argóintí) {
    if(argóint_COUNT!=2 || !Argóintí[0] || !Argóintí[1] || Argóintí[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char Inneachar_VALUE[]="LINUX ELF FILE IO\n";
    long Doiciméadú=호출(56,-100,(long)"linux.txt",578,0600);
    if(Doiciméadú<0)return 5;
    if(호출(64,Doiciméadú,(long)Inneachar_VALUE,sizeof(Inneachar_VALUE)-1,0)!=sizeof(Inneachar_VALUE)-1)return 6;
    if(호출(62,Doiciméadú,0,0,0)!=0)return 7;
    char 읽은글[sizeof(Inneachar_VALUE)]={0};
    if(호출(63,Doiciméadú,(long)읽은글,sizeof(Inneachar_VALUE)-1,0)!=sizeof(Inneachar_VALUE)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(Inneachar_VALUE);순번++)if(Inneachar_VALUE[순번]!=읽은글[순번])return 9;
    if(호출(57,Doiciméadú,0,0,0))return 10;
    long TIME_VALUE[2];if(호출(113,1,(long)TIME_VALUE,0,0) || TIME_VALUE[1]<0 || TIME_VALUE[1]>=1000000000)return 11;
    if(!Aschur("LINUX ARM64 ELF PASS\n") || !Aschur(Argóintí[1]) || !Aschur("\n"))return 12;
    return 0;
}
