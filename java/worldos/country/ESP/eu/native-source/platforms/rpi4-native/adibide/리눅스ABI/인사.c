/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long INDIZE, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=INDIZE;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int luzera_balio(const char *Testua) { int 수=0;while(Testua[수])수++;return 수; }
static int Irteera(const char *Testua) { int 수=luzera_balio(Testua);return 호출(64,1,(long)Testua,수,0)==수; }
int main(int arg_ZENBATU,char **Argumentuak) {
    if(arg_ZENBATU!=2 || !Argumentuak[0] || !Argumentuak[1] || Argumentuak[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char eduki_balio[]="LINUX ELF FILE IO\n";
    long Dokumentazioa=호출(56,-100,(long)"linux.txt",578,0600);
    if(Dokumentazioa<0)return 5;
    if(호출(64,Dokumentazioa,(long)eduki_balio,sizeof(eduki_balio)-1,0)!=sizeof(eduki_balio)-1)return 6;
    if(호출(62,Dokumentazioa,0,0,0)!=0)return 7;
    char 읽은글[sizeof(eduki_balio)]={0};
    if(호출(63,Dokumentazioa,(long)읽은글,sizeof(eduki_balio)-1,0)!=sizeof(eduki_balio)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(eduki_balio);순번++)if(eduki_balio[순번]!=읽은글[순번])return 9;
    if(호출(57,Dokumentazioa,0,0,0))return 10;
    long ordua_balio[2];if(호출(113,1,(long)ordua_balio,0,0) || ordua_balio[1]<0 || ordua_balio[1]>=1000000000)return 11;
    if(!Irteera("LINUX ARM64 ELF PASS\n") || !Irteera(Argumentuak[1]) || !Irteera("\n"))return 12;
    return 0;
}
