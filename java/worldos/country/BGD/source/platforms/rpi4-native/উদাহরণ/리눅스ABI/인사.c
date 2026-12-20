/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long সূচি, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=সূচি;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int দৈর্ঘ্য_মান(const char *পাঠ) { int 수=0;while(পাঠ[수])수++;return 수; }
static int নির্গম(const char *পাঠ) { int 수=দৈর্ঘ্য_মান(পাঠ);return 호출(64,1,(long)পাঠ,수,0)==수; }
int main(int 인수수,char **আর্গুমেন্ট_তালিকা) {
    if(인수수!=2 || !আর্গুমেন্ট_তালিকা[0] || !আর্গুমেন্ট_তালিকা[1] || আর্গুমেন্ট_তালিকা[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char সামগ্রি_মান[]="LINUX ELF FILE IO\n";
    long নথিপত্র=호출(56,-100,(long)"linux.txt",578,0600);
    if(নথিপত্র<0)return 5;
    if(호출(64,নথিপত্র,(long)সামগ্রি_মান,sizeof(সামগ্রি_মান)-1,0)!=sizeof(সামগ্রি_মান)-1)return 6;
    if(호출(62,নথিপত্র,0,0,0)!=0)return 7;
    char 읽은글[sizeof(সামগ্রি_মান)]={0};
    if(호출(63,নথিপত্র,(long)읽은글,sizeof(সামগ্রি_মান)-1,0)!=sizeof(সামগ্রি_মান)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(সামগ্রি_মান);순번++)if(সামগ্রি_মান[순번]!=읽은글[순번])return 9;
    if(호출(57,নথিপত্র,0,0,0))return 10;
    long সময়_মান[2];if(호출(113,1,(long)সময়_মান,0,0) || সময়_মান[1]<0 || সময়_মান[1]>=1000000000)return 11;
    if(!নির্গম("LINUX ARM64 ELF PASS\n") || !নির্গম(আর্গুমেন্ট_তালিকা[1]) || !নির্গম("\n"))return 12;
    return 0;
}
