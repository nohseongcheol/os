/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long indekso, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=indekso;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int longo(const char *Teksto) { int nombro=0;while(Teksto[nombro])nombro++;return nombro; }
static int Eligo(const char *Teksto) { int nombro=longo(Teksto);return 호출(64,1,(long)Teksto,nombro,0)==nombro; }
int main(int 인수수,char **Argumentoj) {
    if(인수수!=2 || !Argumentoj[0] || !Argumentoj[1] || Argumentoj[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char enhavo[]="LINUX ELF FILE IO\n";
    long dokumentaro=호출(56,-100,(long)"linux.txt",578,0600);
    if(dokumentaro<0)return 5;
    if(호출(64,dokumentaro,(long)enhavo,sizeof(enhavo)-1,0)!=sizeof(enhavo)-1)return 6;
    if(호출(62,dokumentaro,0,0,0)!=0)return 7;
    char 읽은글[sizeof(enhavo)]={0};
    if(호출(63,dokumentaro,(long)읽은글,sizeof(enhavo)-1,0)!=sizeof(enhavo)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(enhavo);순번++)if(enhavo[순번]!=읽은글[순번])return 9;
    if(호출(57,dokumentaro,0,0,0))return 10;
    long Horo[2];if(호출(113,1,(long)Horo,0,0) || Horo[1]<0 || Horo[1]>=1000000000)return 11;
    if(!Eligo("LINUX ARM64 ELF PASS\n") || !Eligo(Argumentoj[1]) || !Eligo("\n"))return 12;
    return 0;
}
