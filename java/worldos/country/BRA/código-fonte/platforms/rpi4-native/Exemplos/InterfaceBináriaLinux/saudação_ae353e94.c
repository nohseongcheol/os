/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long invocarRotina(long ÍNDICE, long primeiroOperando, long SEGUNDO_operando, long terceiroOperando, long quartoOperando) {
    register long registro_zero __asm__("x0")=primeiroOperando, primeiroRegistro __asm__("x1")=SEGUNDO_operando;
    register long segundoRegistro __asm__("x2")=terceiroOperando, terceiroRegistro __asm__("x3")=quartoOperando;
    register long oitavoRegistro __asm__("x8")=ÍNDICE;
    __asm__ volatile("svc #0" : "+r"(registro_zero) : "r"(primeiroRegistro),"r"(segundoRegistro),"r"(terceiroRegistro),"r"(oitavoRegistro) : "memory","cc");
    return registro_zero;
}
static int duração_VALOR(const char *texto) { int número=0;while(texto[número])número++;return número; }
static int saídaTexto(const char *texto) { int número=duração_VALOR(texto);return invocarRotina(64,1,(long)texto,número,0)==número; }
int main(int argumento_CONT_NÚM,char **argumentos) {
    if(argumento_CONT_NÚM!=2 || !argumentos[0] || !argumentos[1] || argumentos[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long nãoSuportado=invocarRotina(6,99,0,0,0);
    if(nãoSuportado!=-38 && nãoSuportado!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(invocarRotina(64,1,0x80000,1,0)!=-14)return 4;
    const char Conteúdo_VALOR[]="LINUX ELF FILE IO\n";
    long Documentação=invocarRotina(56,-100,(long)"linux.txt",578,0600);
    if(Documentação<0)return 5;
    if(invocarRotina(64,Documentação,(long)Conteúdo_VALOR,sizeof(Conteúdo_VALOR)-1,0)!=sizeof(Conteúdo_VALOR)-1)return 6;
    if(invocarRotina(62,Documentação,0,0,0)!=0)return 7;
    char leitura_SMS_VALOR[sizeof(Conteúdo_VALOR)]={0};
    if(invocarRotina(63,Documentação,(long)leitura_SMS_VALOR,sizeof(Conteúdo_VALOR)-1,0)!=sizeof(Conteúdo_VALOR)-1)return 8;
    for(unsigned índiceOrdinal=0;índiceOrdinal<sizeof(Conteúdo_VALOR);índiceOrdinal++)if(Conteúdo_VALOR[índiceOrdinal]!=leitura_SMS_VALOR[índiceOrdinal])return 9;
    if(invocarRotina(57,Documentação,0,0,0))return 10;
    long valor_temporal[2];if(invocarRotina(113,1,(long)valor_temporal,0,0) || valor_temporal[1]<0 || valor_temporal[1]>=1000000000)return 11;
    if(!saídaTexto("LINUX ARM64 ELF PASS\n") || !saídaTexto(argumentos[1]) || !saídaTexto("\n"))return 12;
    return 0;
}
