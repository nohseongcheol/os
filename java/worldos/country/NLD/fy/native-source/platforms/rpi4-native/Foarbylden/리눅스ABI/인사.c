/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long 번호, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=번호;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int lingtemaat(const char *Tekst) { int nûmer=0;while(Tekst[nûmer])nûmer++;return nûmer; }
static int Utkomst(const char *Tekst) { int nûmer=lingtemaat(Tekst);return 호출(64,1,(long)Tekst,nûmer,0)==nûmer; }
int main(int 인수수,char **Arguminten) {
    if(인수수!=2 || !Arguminten[0] || !Arguminten[1] || Arguminten[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char Ynhâld[]="LINUX ELF FILE IO\n";
    long 문서=호출(56,-100,(long)"linux.txt",578,0600);
    if(문서<0)return 5;
    if(호출(64,문서,(long)Ynhâld,sizeof(Ynhâld)-1,0)!=sizeof(Ynhâld)-1)return 6;
    if(호출(62,문서,0,0,0)!=0)return 7;
    char 읽은글[sizeof(Ynhâld)]={0};
    if(호출(63,문서,(long)읽은글,sizeof(Ynhâld)-1,0)!=sizeof(Ynhâld)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(Ynhâld);순번++)if(Ynhâld[순번]!=읽은글[순번])return 9;
    if(호출(57,문서,0,0,0))return 10;
    long tiid[2];if(호출(113,1,(long)tiid,0,0) || tiid[1]<0 || tiid[1]>=1000000000)return 11;
    if(!Utkomst("LINUX ARM64 ELF PASS\n") || !Utkomst(Arguminten[1]) || !Utkomst("\n"))return 12;
    return 0;
}
