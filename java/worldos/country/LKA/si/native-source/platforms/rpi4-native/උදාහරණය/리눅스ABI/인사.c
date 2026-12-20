/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long සූචිය, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=සූචිය;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int දිග_අගය(const char *පෙළ) { int අංක=0;while(පෙළ[අංක])අංක++;return අංක; }
static int 출력(const char *පෙළ) { int අංක=දිග_අගය(පෙළ);return 호출(64,1,(long)පෙළ,අංක,0)==අංක; }
int main(int 인수수,char **විස්තාරක) {
    if(인수수!=2 || !විස්තාරක[0] || !විස්තාරක[1] || විස්තාරක[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char අන්තර්ගතය_අගය[]="LINUX ELF FILE IO\n";
    long 문서=호출(56,-100,(long)"linux.txt",578,0600);
    if(문서<0)return 5;
    if(호출(64,문서,(long)අන්තර්ගතය_අගය,sizeof(අන්තර්ගතය_අගය)-1,0)!=sizeof(අන්තර්ගතය_අගය)-1)return 6;
    if(호출(62,문서,0,0,0)!=0)return 7;
    char 읽은글[sizeof(අන්තර්ගතය_අගය)]={0};
    if(호출(63,문서,(long)읽은글,sizeof(අන්තර්ගතය_අගය)-1,0)!=sizeof(අන්තර්ගතය_අගය)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(අන්තර්ගතය_අගය);순번++)if(අන්තර්ගතය_අගය[순번]!=읽은글[순번])return 9;
    if(호출(57,문서,0,0,0))return 10;
    long කල[2];if(호출(113,1,(long)කල,0,0) || කල[1]<0 || කල[1]>=1000000000)return 11;
    if(!출력("LINUX ARM64 ELF PASS\n") || !출력(විස්තාරක[1]) || !출력("\n"))return 12;
    return 0;
}
