/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long roepAan(long INDEX, long eersteOperand, long SECONDE_operand, long derdeOperand, long vierdeOperand) {
    register long register_nul __asm__("x0")=eersteOperand, registerEen __asm__("x1")=SECONDE_operand;
    register long registerTwee __asm__("x2")=derdeOperand, registerDrie __asm__("x3")=vierdeOperand;
    register long registerAcht __asm__("x8")=INDEX;
    __asm__ volatile("svc #0" : "+r"(register_nul) : "r"(registerEen),"r"(registerTwee),"r"(registerDrie),"r"(registerAcht) : "memory","cc");
    return register_nul;
}
static int tijdsduur_WAARDE(const char *tekst) { int nummer=0;while(tekst[nummer])nummer++;return nummer; }
static int tekstuitvoer(const char *tekst) { int nummer=tijdsduur_WAARDE(tekst);return roepAan(64,1,(long)tekst,nummer,0)==nummer; }
int main(int argument_AANTAL,char **argumenten) {
    if(argument_AANTAL!=2 || !argumenten[0] || !argumenten[1] || argumenten[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long wordtNietOndersteund=roepAan(6,99,0,0,0);
    if(wordtNietOndersteund!=-38 && wordtNietOndersteund!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(roepAan(64,1,0x80000,1,0)!=-14)return 4;
    const char Inhoud_WAARDE[]="LINUX ELF FILE IO\n";
    long Guides=roepAan(56,-100,(long)"linux.txt",578,0600);
    if(Guides<0)return 5;
    if(roepAan(64,Guides,(long)Inhoud_WAARDE,sizeof(Inhoud_WAARDE)-1,0)!=sizeof(Inhoud_WAARDE)-1)return 6;
    if(roepAan(62,Guides,0,0,0)!=0)return 7;
    char leesTekstwaarde[sizeof(Inhoud_WAARDE)]={0};
    if(roepAan(63,Guides,(long)leesTekstwaarde,sizeof(Inhoud_WAARDE)-1,0)!=sizeof(Inhoud_WAARDE)-1)return 8;
    for(unsigned rangindex=0;rangindex<sizeof(Inhoud_WAARDE);rangindex++)if(Inhoud_WAARDE[rangindex]!=leesTekstwaarde[rangindex])return 9;
    if(roepAan(57,Guides,0,0,0))return 10;
    long TIJD_WAARDE[2];if(roepAan(113,1,(long)TIJD_WAARDE,0,0) || TIJD_WAARDE[1]<0 || TIJD_WAARDE[1]>=1000000000)return 11;
    if(!tekstuitvoer("LINUX ARM64 ELF PASS\n") || !tekstuitvoer(argumenten[1]) || !tekstuitvoer("\n"))return 12;
    return 0;
}
