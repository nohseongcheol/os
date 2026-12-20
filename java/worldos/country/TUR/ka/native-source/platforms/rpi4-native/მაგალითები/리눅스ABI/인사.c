/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long ინდექსი, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=ინდექსი;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int სიგრძე_მნიშვნელობა(const char *ტექსტი) { int 수=0;while(ტექსტი[수])수++;return 수; }
static int გამოტანა(const char *ტექსტი) { int 수=სიგრძე_მნიშვნელობა(ტექსტი);return 호출(64,1,(long)ტექსტი,수,0)==수; }
int main(int 인수수,char **არგუმენტები) {
    if(인수수!=2 || !არგუმენტები[0] || !არგუმენტები[1] || არგუმენტები[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char შიგთავსი_მნიშვნელობა[]="LINUX ELF FILE IO\n";
    long დოკუმენტაცია=호출(56,-100,(long)"linux.txt",578,0600);
    if(დოკუმენტაცია<0)return 5;
    if(호출(64,დოკუმენტაცია,(long)შიგთავსი_მნიშვნელობა,sizeof(შიგთავსი_მნიშვნელობა)-1,0)!=sizeof(შიგთავსი_მნიშვნელობა)-1)return 6;
    if(호출(62,დოკუმენტაცია,0,0,0)!=0)return 7;
    char 읽은글[sizeof(შიგთავსი_მნიშვნელობა)]={0};
    if(호출(63,დოკუმენტაცია,(long)읽은글,sizeof(შიგთავსი_მნიშვნელობა)-1,0)!=sizeof(შიგთავსი_მნიშვნელობა)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(შიგთავსი_მნიშვნელობა);순번++)if(შიგთავსი_მნიშვნელობა[순번]!=읽은글[순번])return 9;
    if(호출(57,დოკუმენტაცია,0,0,0))return 10;
    long დრო_მნიშვნელობა[2];if(호출(113,1,(long)დრო_მნიშვნელობა,0,0) || დრო_მნიშვნელობა[1]<0 || დრო_მნიშვნელობა[1]>=1000000000)return 11;
    if(!გამოტანა("LINUX ARM64 ELF PASS\n") || !გამოტანა(არგუმენტები[1]) || !გამოტანა("\n"))return 12;
    return 0;
}
