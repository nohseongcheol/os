/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long ইনডেক্স, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=ইনডেক্স;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int দৈর্ঘ্য_মান(const char *টেক্সট) { int 수=0;while(টেক্সট[수])수++;return 수; }
static int নিৰ্গম(const char *টেক্সট) { int 수=দৈর্ঘ্য_মান(টেক্সট);return 호출(64,1,(long)টেক্সট,수,0)==수; }
int main(int 인수수,char **তৰ্কসমূহ) {
    if(인수수!=2 || !তৰ্কসমূহ[0] || !তৰ্কসমূহ[1] || তৰ্কসমূহ[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char সামগ্ৰী_মান[]="LINUX ELF FILE IO\n";
    long আলেখ্যন=호출(56,-100,(long)"linux.txt",578,0600);
    if(আলেখ্যন<0)return 5;
    if(호출(64,আলেখ্যন,(long)সামগ্ৰী_মান,sizeof(সামগ্ৰী_মান)-1,0)!=sizeof(সামগ্ৰী_মান)-1)return 6;
    if(호출(62,আলেখ্যন,0,0,0)!=0)return 7;
    char 읽은글[sizeof(সামগ্ৰী_মান)]={0};
    if(호출(63,আলেখ্যন,(long)읽은글,sizeof(সামগ্ৰী_মান)-1,0)!=sizeof(সামগ্ৰী_মান)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(সামগ্ৰী_মান);순번++)if(সামগ্ৰী_মান[순번]!=읽은글[순번])return 9;
    if(호출(57,আলেখ্যন,0,0,0))return 10;
    long সময়[2];if(호출(113,1,(long)সময়,0,0) || সময়[1]<0 || সময়[1]>=1000000000)return 11;
    if(!নিৰ্গম("LINUX ARM64 ELF PASS\n") || !নিৰ্গম(তৰ্কসমূহ[1]) || !নিৰ্গম("\n"))return 12;
    return 0;
}
