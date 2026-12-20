/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long invocaRoutine(long INDICE, long primoOperando, long SECONDO_operando, long terzoOperando, long quartoOperando) {
    register long registro_zero __asm__("x0")=primoOperando, primoRegistro __asm__("x1")=SECONDO_operando;
    register long secondoRegistro __asm__("x2")=terzoOperando, terzoRegistro __asm__("x3")=quartoOperando;
    register long ottavoRegistro __asm__("x8")=INDICE;
    __asm__ volatile("svc #0" : "+r"(registro_zero) : "r"(primoRegistro),"r"(secondoRegistro),"r"(terzoRegistro),"r"(ottavoRegistro) : "memory","cc");
    return registro_zero;
}
static int durata_VALORE(const char *testo) { int numero=0;while(testo[numero])numero++;return numero; }
static int uscitaTesto(const char *testo) { int numero=durata_VALORE(testo);return invocaRoutine(64,1,(long)testo,numero,0)==numero; }
int main(int argomento_CONTA_NUMERI,char **argomenti) {
    if(argomento_CONTA_NUMERI!=2 || !argomenti[0] || !argomenti[1] || argomenti[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long nonSupportato=invocaRoutine(6,99,0,0,0);
    if(nonSupportato!=-38 && nonSupportato!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(invocaRoutine(64,1,0x80000,1,0)!=-14)return 4;
    const char Contenuto_VALORE[]="LINUX ELF FILE IO\n";
    long Guides=invocaRoutine(56,-100,(long)"linux.txt",578,0600);
    if(Guides<0)return 5;
    if(invocaRoutine(64,Guides,(long)Contenuto_VALORE,sizeof(Contenuto_VALORE)-1,0)!=sizeof(Contenuto_VALORE)-1)return 6;
    if(invocaRoutine(62,Guides,0,0,0)!=0)return 7;
    char testoLetto[sizeof(Contenuto_VALORE)]={0};
    if(invocaRoutine(63,Guides,(long)testoLetto,sizeof(Contenuto_VALORE)-1,0)!=sizeof(Contenuto_VALORE)-1)return 8;
    for(unsigned indiceOrdinale=0;indiceOrdinale<sizeof(Contenuto_VALORE);indiceOrdinale++)if(Contenuto_VALORE[indiceOrdinale]!=testoLetto[indiceOrdinale])return 9;
    if(invocaRoutine(57,Guides,0,0,0))return 10;
    long valore[2];if(invocaRoutine(113,1,(long)valore,0,0) || valore[1]<0 || valore[1]>=1000000000)return 11;
    if(!uscitaTesto("LINUX ARM64 ELF PASS\n") || !uscitaTesto(argomenti[1]) || !uscitaTesto("\n"))return 12;
    return 0;
}
