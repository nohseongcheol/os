/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long çağrıYap(long Dizin, long birinciİşlenen, long SANİYE_işlenen, long üçüncüİşlenen, long dördüncüİşlenen) {
    register long yazmaç_sıfır __asm__("x0")=birinciİşlenen, birinciYazmaç __asm__("x1")=SANİYE_işlenen;
    register long ikinciYazmaç __asm__("x2")=üçüncüİşlenen, üçüncüYazmaç __asm__("x3")=dördüncüİşlenen;
    register long sekizinciYazmaç __asm__("x8")=Dizin;
    __asm__ volatile("svc #0" : "+r"(yazmaç_sıfır) : "r"(birinciYazmaç),"r"(ikinciYazmaç),"r"(üçüncüYazmaç),"r"(sekizinciYazmaç) : "memory","cc");
    return yazmaç_sıfır;
}
static int süre_değer(const char *metin) { int sayı=0;while(metin[sayı])sayı++;return sayı; }
static int metinÇıktısı(const char *metin) { int sayı=süre_değer(metin);return çağrıYap(64,1,(long)metin,sayı,0)==sayı; }
int main(int bağımsız_değişken_BAĞ_DEĞ_SAY,char **bağımsız_değişkenler) {
    if(bağımsız_değişken_BAĞ_DEĞ_SAY!=2 || !bağımsız_değişkenler[0] || !bağımsız_değişkenler[1] || bağımsız_değişkenler[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long desteklenmiyor=çağrıYap(6,99,0,0,0);
    if(desteklenmiyor!=-38 && desteklenmiyor!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(çağrıYap(64,1,0x80000,1,0)!=-14)return 4;
    const char içerik_değer[]="LINUX ELF FILE IO\n";
    long Belgeler=çağrıYap(56,-100,(long)"linux.txt",578,0600);
    if(Belgeler<0)return 5;
    if(çağrıYap(64,Belgeler,(long)içerik_değer,sizeof(içerik_değer)-1,0)!=sizeof(içerik_değer)-1)return 6;
    if(çağrıYap(62,Belgeler,0,0,0)!=0)return 7;
    char metinDeğeriniOku[sizeof(içerik_değer)]={0};
    if(çağrıYap(63,Belgeler,(long)metinDeğeriniOku,sizeof(içerik_değer)-1,0)!=sizeof(içerik_değer)-1)return 8;
    for(unsigned sıraDizini=0;sıraDizini<sizeof(içerik_değer);sıraDizini++)if(içerik_değer[sıraDizini]!=metinDeğeriniOku[sıraDizini])return 9;
    if(çağrıYap(57,Belgeler,0,0,0))return 10;
    long zaman_değeri[2];if(çağrıYap(113,1,(long)zaman_değeri,0,0) || zaman_değeri[1]<0 || zaman_değeri[1]>=1000000000)return 11;
    if(!metinÇıktısı("LINUX ARM64 ELF PASS\n") || !metinÇıktısı(bağımsız_değişkenler[1]) || !metinÇıktısı("\n"))return 12;
    return 0;
}
