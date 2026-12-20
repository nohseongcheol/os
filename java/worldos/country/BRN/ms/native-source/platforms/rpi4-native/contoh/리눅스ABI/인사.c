/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long 호출(long INDEX, long 가, long 나, long 다, long 라) {
    register long 저장기영 __asm__("x0")=가, 저장기일 __asm__("x1")=나;
    register long 저장기이 __asm__("x2")=다, 저장기삼 __asm__("x3")=라;
    register long 저장기팔 __asm__("x8")=INDEX;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일),"r"(저장기이),"r"(저장기삼),"r"(저장기팔) : "memory","cc");
    return 저장기영;
}
static int kepanjangan_VALUE(const char *Teks) { int 수=0;while(Teks[수])수++;return 수; }
static int output(const char *Teks) { int 수=kepanjangan_VALUE(Teks);return 호출(64,1,(long)Teks,수,0)==수; }
int main(int argumen_COUNT,char **Argumen) {
    if(argumen_COUNT!=2 || !Argumen[0] || !Argumen[1] || Argumen[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long 미지원=호출(6,99,0,0,0);
    if(미지원!=-38 && 미지원!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(호출(64,1,0x80000,1,0)!=-14)return 4;
    const char Kandungan_VALUE[]="LINUX ELF FILE IO\n";
    long dokumentasi=호출(56,-100,(long)"linux.txt",578,0600);
    if(dokumentasi<0)return 5;
    if(호출(64,dokumentasi,(long)Kandungan_VALUE,sizeof(Kandungan_VALUE)-1,0)!=sizeof(Kandungan_VALUE)-1)return 6;
    if(호출(62,dokumentasi,0,0,0)!=0)return 7;
    char 읽은글[sizeof(Kandungan_VALUE)]={0};
    if(호출(63,dokumentasi,(long)읽은글,sizeof(Kandungan_VALUE)-1,0)!=sizeof(Kandungan_VALUE)-1)return 8;
    for(unsigned 순번=0;순번<sizeof(Kandungan_VALUE);순번++)if(Kandungan_VALUE[순번]!=읽은글[순번])return 9;
    if(호출(57,dokumentasi,0,0,0))return 10;
    long nilai_masa[2];if(호출(113,1,(long)nilai_masa,0,0) || nilai_masa[1]<0 || nilai_masa[1]>=1000000000)return 11;
    if(!output("LINUX ARM64 ELF PASS\n") || !output(Argumen[1]) || !output("\n"))return 12;
    return 0;
}
