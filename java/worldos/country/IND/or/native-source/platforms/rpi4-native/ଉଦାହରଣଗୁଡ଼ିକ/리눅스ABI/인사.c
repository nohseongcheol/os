/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long ଅନୁକ୍ରମଣିକା, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=ଅନୁକ୍ରମଣିକା;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int ଦୈର୍ଘ୍ୟ_ମୂଲ୍ୟ(const char *ପାଠ୍ଯ) { int 수=0;while(ପାଠ୍ଯ[수])수++;return 수; }
static int ନିର୍ଗମ(const char *ପାଠ୍ଯ) { int 수=ଦୈର୍ଘ୍ୟ_ମୂଲ୍ୟ(ପାଠ୍ଯ);return 호출(64,1,(long)ପାଠ୍ଯ,수,0)==수; }
int main(int 인수수,char **ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ) {
    if(인수수!=2 || !ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ[0] || !ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ[1] || ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char ବିଷୟ_ମୂଲ୍ୟ[]="LINUX ELF FILE IO\n";
    long ଦଲିଲଗୁଡ଼ିକ=호출(56,-100,(long)"linux.txt",578,0600);
    if(ଦଲିଲଗୁଡ଼ିକ<0)return 5;
    if(호출(64,ଦଲିଲଗୁଡ଼ିକ,(long)ବିଷୟ_ମୂଲ୍ୟ,sizeof(ବିଷୟ_ମୂଲ୍ୟ)-1,0)!=sizeof(ବିଷୟ_ମୂଲ୍ୟ)-1)return 6;
    if(호출(62,ଦଲିଲଗୁଡ଼ିକ,0,0,0)!=0)return 7;
    char 읽은글[sizeof(ବିଷୟ_ମୂଲ୍ୟ)]={0};
    if(호출(63,ଦଲିଲଗୁଡ଼ିକ,(long)읽은글,sizeof(ବିଷୟ_ମୂଲ୍ୟ)-1,0)!=sizeof(ବିଷୟ_ମୂଲ୍ୟ)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(ବିଷୟ_ମୂଲ୍ୟ);순번++)if(ବିଷୟ_ମୂଲ୍ୟ[순번]!=읽은글[순번])return 9;
    if(호출(57,ଦଲିଲଗୁଡ଼ିକ,0,0,0))return 10;
    long ସମୟ_ମୂଲ୍ୟ[2];if(호출(113,1,(long)ସମୟ_ମୂଲ୍ୟ,0,0) || ସମୟ_ମୂଲ୍ୟ[1]<0 || ସମୟ_ମୂଲ୍ୟ[1]>=1000000000)return 11;
    if(!ନିର୍ଗମ("LINUX ARM64 ELF PASS\n") || !ନିର୍ଗମ(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ[1]) || !ନିର୍ଗମ("\n"))return 12;
    return 0;
}
