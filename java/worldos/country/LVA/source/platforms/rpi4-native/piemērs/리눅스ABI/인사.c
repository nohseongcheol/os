/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long INDEX, long 가, long SECOND_operands, long 다, long 라) {
    register long reģistrs_nulle __asm__("x0")=가, 저장기일 __asm__("x1")=SECOND_operands;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=INDEX;
    __asm__ volatile("svc #0" : "+r"(reģistrs_nulle) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return reģistrs_nulle;
}
static int garums(const char *Teksts) { int numurs=0;while(Teksts[numurs])numurs++;return numurs; }
static int Izvade(const char *Teksts) { int numurs=garums(Teksts);return 호출(64,1,(long)Teksts,numurs,0)==numurs; }
int main(int arg_COUNT,char **Parametri) {
    if(arg_COUNT!=2 || !Parametri[0] || !Parametri[1] || Parametri[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char Saturs_VALUE[]="LINUX ELF FILE IO\n";
    long dokumentācija=호출(56,-100,(long)"linux.txt",578,0600);
    if(dokumentācija<0)return 5;
    if(호출(64,dokumentācija,(long)Saturs_VALUE,sizeof(Saturs_VALUE)-1,0)!=sizeof(Saturs_VALUE)-1)return 6;
    if(호출(62,dokumentācija,0,0,0)!=0)return 7;
    char 읽은글[sizeof(Saturs_VALUE)]={0};
    if(호출(63,dokumentācija,(long)읽은글,sizeof(Saturs_VALUE)-1,0)!=sizeof(Saturs_VALUE)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(Saturs_VALUE);순번++)if(Saturs_VALUE[순번]!=읽은글[순번])return 9;
    if(호출(57,dokumentācija,0,0,0))return 10;
    long TIME_VALUE[2];if(호출(113,1,(long)TIME_VALUE,0,0) || TIME_VALUE[1]<0 || TIME_VALUE[1]>=1000000000)return 11;
    if(!Izvade("LINUX ARM64 ELF PASS\n") || !Izvade(Parametri[1]) || !Izvade("\n"))return 12;
    return 0;
}
