/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long INDEX, long 가, long SECOND_operandas, long 다, long 라) {
    register long registras_nulis __asm__("x0")=가, 저장기일 __asm__("x1")=SECOND_operandas;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=INDEX;
    __asm__ volatile("svc #0" : "+r"(registras_nulis) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return registras_nulis;
}
static int ilgis(const char *Tekstas) { int numeris=0;while(Tekstas[numeris])numeris++;return numeris; }
static int Išvestis(const char *Tekstas) { int numeris=ilgis(Tekstas);return 호출(64,1,(long)Tekstas,numeris,0)==numeris; }
int main(int argumentas_COUNT,char **Argumentai) {
    if(argumentas_COUNT!=2 || !Argumentai[0] || !Argumentai[1] || Argumentai[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char Turinys_VALUE[]="LINUX ELF FILE IO\n";
    long dokumentacija=호출(56,-100,(long)"linux.txt",578,0600);
    if(dokumentacija<0)return 5;
    if(호출(64,dokumentacija,(long)Turinys_VALUE,sizeof(Turinys_VALUE)-1,0)!=sizeof(Turinys_VALUE)-1)return 6;
    if(호출(62,dokumentacija,0,0,0)!=0)return 7;
    char 읽은글[sizeof(Turinys_VALUE)]={0};
    if(호출(63,dokumentacija,(long)읽은글,sizeof(Turinys_VALUE)-1,0)!=sizeof(Turinys_VALUE)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(Turinys_VALUE);순번++)if(Turinys_VALUE[순번]!=읽은글[순번])return 9;
    if(호출(57,dokumentacija,0,0,0))return 10;
    long TIME_VALUE[2];if(호출(113,1,(long)TIME_VALUE,0,0) || TIME_VALUE[1]<0 || TIME_VALUE[1]>=1000000000)return 11;
    if(!Išvestis("LINUX ARM64 ELF PASS\n") || !Išvestis(Argumentai[1]) || !Išvestis("\n"))return 12;
    return 0;
}
