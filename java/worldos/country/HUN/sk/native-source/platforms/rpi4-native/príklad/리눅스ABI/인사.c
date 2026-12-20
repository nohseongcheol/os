/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long INDEX, long 가, long SECOND_operand, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=SECOND_operand;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=INDEX;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int dĺžka_VALUE(const char *Spracovanie_textu) { int číslo=0;while(Spracovanie_textu[číslo])číslo++;return číslo; }
static int Výstup(const char *Spracovanie_textu) { int číslo=dĺžka_VALUE(Spracovanie_textu);return 호출(64,1,(long)Spracovanie_textu,číslo,0)==číslo; }
int main(int argument_COUNT,char **Argumenty) {
    if(argument_COUNT!=2 || !Argumenty[0] || !Argumenty[1] || Argumenty[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char obsah_VALUE[]="LINUX ELF FILE IO\n";
    long dokumentácia=호출(56,-100,(long)"linux.txt",578,0600);
    if(dokumentácia<0)return 5;
    if(호출(64,dokumentácia,(long)obsah_VALUE,sizeof(obsah_VALUE)-1,0)!=sizeof(obsah_VALUE)-1)return 6;
    if(호출(62,dokumentácia,0,0,0)!=0)return 7;
    char 읽은글[sizeof(obsah_VALUE)]={0};
    if(호출(63,dokumentácia,(long)읽은글,sizeof(obsah_VALUE)-1,0)!=sizeof(obsah_VALUE)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(obsah_VALUE);순번++)if(obsah_VALUE[순번]!=읽은글[순번])return 9;
    if(호출(57,dokumentácia,0,0,0))return 10;
    long čas_VALUE[2];if(호출(113,1,(long)čas_VALUE,0,0) || čas_VALUE[1]<0 || čas_VALUE[1]>=1000000000)return 11;
    if(!Výstup("LINUX ARM64 ELF PASS\n") || !Výstup(Argumenty[1]) || !Výstup("\n"))return 12;
    return 0;
}
