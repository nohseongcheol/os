/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long సూచీ, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=సూచీ;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int పొడవు_మూల్యం(const char *పాఠ్యము) { int 수=0;while(పాఠ్యము[수])수++;return 수; }
static int అవుట్పుట్(const char *పాఠ్యము) { int 수=పొడవు_మూల్యం(పాఠ్యము);return 호출(64,1,(long)పాఠ్యము,수,0)==수; }
int main(int 인수수,char **వాదనలు) {
    if(인수수!=2 || !వాదనలు[0] || !వాదనలు[1] || వాదనలు[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char విషయం_మూల్యం[]="LINUX ELF FILE IO\n";
    long పత్రికీకరణ=호출(56,-100,(long)"linux.txt",578,0600);
    if(పత్రికీకరణ<0)return 5;
    if(호출(64,పత్రికీకరణ,(long)విషయం_మూల్యం,sizeof(విషయం_మూల్యం)-1,0)!=sizeof(విషయం_మూల్యం)-1)return 6;
    if(호출(62,పత్రికీకరణ,0,0,0)!=0)return 7;
    char 읽은글[sizeof(విషయం_మూల్యం)]={0};
    if(호출(63,పత్రికీకరణ,(long)읽은글,sizeof(విషయం_మూల్యం)-1,0)!=sizeof(విషయం_మూల్యం)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(విషయం_మూల్యం);순번++)if(విషయం_మూల్యం[순번]!=읽은글[순번])return 9;
    if(호출(57,పత్రికీకరణ,0,0,0))return 10;
    long సమయం_మూల్యం[2];if(호출(113,1,(long)సమయం_మూల్యం,0,0) || సమయం_మూల్యం[1]<0 || సమయం_మూల్యం[1]>=1000000000)return 11;
    if(!అవుట్పుట్("LINUX ARM64 ELF PASS\n") || !అవుట్పుట్(వాదనలు[1]) || !అవుట్పుట్("\n"))return 12;
    return 0;
}
