/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long 번호, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=번호;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int dłujkosć(const char *글) { int numer=0;while(글[numer])numer++;return numer; }
static int Wudaśe(const char *글) { int numer=dłujkosć(글);return 호출(64,1,(long)글,numer,0)==numer; }
int main(int 인수수,char **인수) {
    if(인수수!=2 || !인수[0] || !인수[1] || 인수[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char Wopśimjeśe[]="LINUX ELF FILE IO\n";
    long 문서=호출(56,-100,(long)"linux.txt",578,0600);
    if(문서<0)return 5;
    if(호출(64,문서,(long)Wopśimjeśe,sizeof(Wopśimjeśe)-1,0)!=sizeof(Wopśimjeśe)-1)return 6;
    if(호출(62,문서,0,0,0)!=0)return 7;
    char 읽은글[sizeof(Wopśimjeśe)]={0};
    if(호출(63,문서,(long)읽은글,sizeof(Wopśimjeśe)-1,0)!=sizeof(Wopśimjeśe)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(Wopśimjeśe);순번++)if(Wopśimjeśe[순번]!=읽은글[순번])return 9;
    if(호출(57,문서,0,0,0))return 10;
    long cas[2];if(호출(113,1,(long)cas,0,0) || cas[1]<0 || cas[1]>=1000000000)return 11;
    if(!Wudaśe("LINUX ARM64 ELF PASS\n") || !Wudaśe(인수[1]) || !Wudaśe("\n"))return 12;
    return 0;
}
