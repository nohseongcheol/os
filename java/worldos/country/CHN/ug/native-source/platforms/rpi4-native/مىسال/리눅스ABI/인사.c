/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long ئىندېكس, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=ئىندېكس;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int ئۇزۇنلۇق_قىممىتى(const char *تېكىست) { int سان=0;while(تېكىست[سان])سان++;return سان; }
static int چىقار(const char *تېكىست) { int سان=ئۇزۇنلۇق_قىممىتى(تېكىست);return 호출(64,1,(long)تېكىست,سان,0)==سان; }
int main(int 인수수,char **ئۆزگەرگۈچىلەر) {
    if(인수수!=2 || !ئۆزگەرگۈچىلەر[0] || !ئۆزگەرگۈچىلەر[1] || ئۆزگەرگۈچىلەر[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char مەزمۇن_قىممىتى[]="LINUX ELF FILE IO\n";
    long 문서=호출(56,-100,(long)"linux.txt",578,0600);
    if(문서<0)return 5;
    if(호출(64,문서,(long)مەزمۇن_قىممىتى,sizeof(مەزمۇن_قىممىتى)-1,0)!=sizeof(مەزمۇن_قىممىتى)-1)return 6;
    if(호출(62,문서,0,0,0)!=0)return 7;
    char 읽은글[sizeof(مەزمۇن_قىممىتى)]={0};
    if(호출(63,문서,(long)읽은글,sizeof(مەزمۇن_قىممىتى)-1,0)!=sizeof(مەزمۇن_قىممىتى)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(مەزمۇن_قىممىتى);순번++)if(مەزمۇن_قىممىتى[순번]!=읽은글[순번])return 9;
    if(호출(57,문서,0,0,0))return 10;
    long زامان[2];if(호출(113,1,(long)زامان,0,0) || زامان[1]<0 || زامان[1]>=1000000000)return 11;
    if(!چىقار("LINUX ARM64 ELF PASS\n") || !چىقار(ئۆزگەرگۈچىلەر[1]) || !چىقار("\n"))return 12;
    return 0;
}
