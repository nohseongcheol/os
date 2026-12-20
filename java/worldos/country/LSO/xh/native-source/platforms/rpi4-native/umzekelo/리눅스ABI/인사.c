/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long indeksa, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=indeksa;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int ubude_ixabiso(const char *Umbhalo) { int inamba=0;while(Umbhalo[inamba])inamba++;return inamba; }
static int 출력(const char *Umbhalo) { int inamba=ubude_ixabiso(Umbhalo);return 호출(64,1,(long)Umbhalo,inamba,0)==inamba; }
int main(int 인수수,char **인수) {
    if(인수수!=2 || !인수[0] || !인수[1] || 인수[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char Isiqulatho_ixabiso[]="LINUX ELF FILE IO\n";
    long 문서=호출(56,-100,(long)"linux.txt",578,0600);
    if(문서<0)return 5;
    if(호출(64,문서,(long)Isiqulatho_ixabiso,sizeof(Isiqulatho_ixabiso)-1,0)!=sizeof(Isiqulatho_ixabiso)-1)return 6;
    if(호출(62,문서,0,0,0)!=0)return 7;
    char 읽은글[sizeof(Isiqulatho_ixabiso)]={0};
    if(호출(63,문서,(long)읽은글,sizeof(Isiqulatho_ixabiso)-1,0)!=sizeof(Isiqulatho_ixabiso)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(Isiqulatho_ixabiso);순번++)if(Isiqulatho_ixabiso[순번]!=읽은글[순번])return 9;
    if(호출(57,문서,0,0,0))return 10;
    long ixesha[2];if(호출(113,1,(long)ixesha,0,0) || ixesha[1]<0 || ixesha[1]>=1000000000)return 11;
    if(!출력("LINUX ARM64 ELF PASS\n") || !출력(인수[1]) || !출력("\n"))return 12;
    return 0;
}
