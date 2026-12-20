/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long INDEX, long 가, long SECOND_operand, long 다, long 라) {
    register long register_nič __asm__("x0")=가, 저장기일 __asm__("x1")=SECOND_operand;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=INDEX;
    __asm__ volatile("svc #0" : "+r"(register_nič) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return register_nič;
}
static int dolžina(const char *Besedilo) { int 수=0;while(Besedilo[수])수++;return 수; }
static int Izpis(const char *Besedilo) { int 수=dolžina(Besedilo);return 호출(64,1,(long)Besedilo,수,0)==수; }
int main(int argument_COUNT,char **Argumenti) {
    if(argument_COUNT!=2 || !Argumenti[0] || !Argumenti[1] || Argumenti[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char vsebina_VALUE[]="LINUX ELF FILE IO\n";
    long dokumentacija=호출(56,-100,(long)"linux.txt",578,0600);
    if(dokumentacija<0)return 5;
    if(호출(64,dokumentacija,(long)vsebina_VALUE,sizeof(vsebina_VALUE)-1,0)!=sizeof(vsebina_VALUE)-1)return 6;
    if(호출(62,dokumentacija,0,0,0)!=0)return 7;
    char 읽은글[sizeof(vsebina_VALUE)]={0};
    if(호출(63,dokumentacija,(long)읽은글,sizeof(vsebina_VALUE)-1,0)!=sizeof(vsebina_VALUE)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(vsebina_VALUE);순번++)if(vsebina_VALUE[순번]!=읽은글[순번])return 9;
    if(호출(57,dokumentacija,0,0,0))return 10;
    long čas_VALUE[2];if(호출(113,1,(long)čas_VALUE,0,0) || čas_VALUE[1]<0 || čas_VALUE[1]>=1000000000)return 11;
    if(!Izpis("LINUX ARM64 ELF PASS\n") || !Izpis(Argumenti[1]) || !Izpis("\n"))return 12;
    return 0;
}
