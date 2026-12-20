/* kernel_WAARDE 전용 할당기와 wachtwoord_WAARDE 난수 공급. gebruikersruimte ELF의 libc와 별개이다. */
#include "cryptografie_steun.h"
#include "../naamgeving/koppelnamenVanMachinecode.h"
#include <string.h>
#include <bearssl_hash.h>
extern uintptr_t leesBordmilliseconden(void);
typedef struct Geheugen_blok { size_t tijdsduur_WAARDE; struct Geheugen_blok *Volgende_item; int gebruik_WAARDE; } Geheugen_blok;
static unsigned char Geheugen_Arena[2*1024*1024] __attribute__((aligned(16)));
static Geheugen_blok *waardeVanEersteFragment;
void *toewijzen_extern(size_t tijdsduur_WAARDE) {
    if (!tijdsduur_WAARDE || tijdsduur_WAARDE>sizeof(Geheugen_Arena)-64) return 0;
    tijdsduur_WAARDE=(tijdsduur_WAARDE+15)&~(size_t)15;
    if(!waardeVanEersteFragment){waardeVanEersteFragment=(void*)Geheugen_Arena;waardeVanEersteFragment->tijdsduur_WAARDE=sizeof(Geheugen_Arena)-32;}
    for(Geheugen_blok *fragmentwaarde=waardeVanEersteFragment;fragmentwaarde;fragmentwaarde=fragmentwaarde->Volgende_item)if(!fragmentwaarde->gebruik_WAARDE&&fragmentwaarde->tijdsduur_WAARDE>=tijdsduur_WAARDE){
        if(fragmentwaarde->tijdsduur_WAARDE>=tijdsduur_WAARDE+64){Geheugen_blok *nieuwFragment=(void*)((char*)fragmentwaarde+32+tijdsduur_WAARDE);
            nieuwFragment->tijdsduur_WAARDE=fragmentwaarde->tijdsduur_WAARDE-tijdsduur_WAARDE-32;nieuwFragment->Volgende_item=fragmentwaarde->Volgende_item;nieuwFragment->gebruik_WAARDE=0;fragmentwaarde->Volgende_item=nieuwFragment;fragmentwaarde->tijdsduur_WAARDE=tijdsduur_WAARDE;}
        fragmentwaarde->gebruik_WAARDE=1;return(char*)fragmentwaarde+32;
    }return 0;
}
void versie_extern(void *ADRES) {
    if(!ADRES)return;Geheugen_blok *fragmentwaarde=(void*)((char*)ADRES-32);
    volatile unsigned char *gewisteWaarde=ADRES;for(size_t rangindex=0;rangindex<fragmentwaarde->tijdsduur_WAARDE;rangindex++)gewisteWaarde[rangindex]=0;
    fragmentwaarde->gebruik_WAARDE=0;
    for(fragmentwaarde=waardeVanEersteFragment;fragmentwaarde&&fragmentwaarde->Volgende_item;){if(!fragmentwaarde->gebruik_WAARDE&&!fragmentwaarde->Volgende_item->gebruik_WAARDE){fragmentwaarde->tijdsduur_WAARDE+=32+fragmentwaarde->Volgende_item->tijdsduur_WAARDE;fragmentwaarde->Volgende_item=fragmentwaarde->Volgende_item->Volgende_item;}else fragmentwaarde=fragmentwaarde->Volgende_item;}
}
void *herverdeelOpAfstand(void *ADRES,size_t tijdsduur_WAARDE){
    if(!ADRES)return toewijzen_extern(tijdsduur_WAARDE);if(!tijdsduur_WAARDE){versie_extern(ADRES);return 0;}
    Geheugen_blok *fragmentwaarde=(void*)((char*)ADRES-32);void *nieuwAdres=toewijzen_extern(tijdsduur_WAARDE);
    if(nieuwAdres){memcpy(nieuwAdres,ADRES,tijdsduur_WAARDE<fragmentwaarde->tijdsduur_WAARDE?tijdsduur_WAARDE:fragmentwaarde->tijdsduur_WAARDE);versie_extern(ADRES);}return nieuwAdres;
}
int strcmp(const char *eersteOperand,const char *SECONDE_operand){while(*eersteOperand&&*eersteOperand==*SECONDE_operand){eersteOperand++;SECONDE_operand++;}return(unsigned char)*eersteOperand-(unsigned char)*SECONDE_operand;}
char *strchr(const char *Word_sms,int teken_WAARDE){for(;;Word_sms++){if(*Word_sms==(char)teken_WAARDE)return(char*)Word_sms;if(!*Word_sms)return 0;}}
char *strstr(const char *Word_sms,const char *gevondenResultaat){size_t tijdsduur_WAARDE=strlen(gevondenResultaat);for(;*Word_sms;Word_sms++)if(!strncmp(Word_sms,gevondenResultaat,tijdsduur_WAARDE))return(char*)Word_sms;return tijdsduur_WAARDE?0:(char*)Word_sms;}
char *strncpy(char *doel_WAARDE,const char *origineel,size_t tijdsduur_WAARDE){size_t rangindex=0;for(;rangindex<tijdsduur_WAARDE&&origineel[rangindex];rangindex++)doel_WAARDE[rangindex]=origineel[rangindex];for(;rangindex<tijdsduur_WAARDE;rangindex++)doel_WAARDE[rangindex]=0;return doel_WAARDE;}
char *strncat(char *doel_WAARDE,const char *origineel,size_t tijdsduur_WAARDE){char *einde=doel_WAARDE+strlen(doel_WAARDE);while(tijdsduur_WAARDE--&&*origineel)*einde++=*origineel++;*einde=0;return doel_WAARDE;}
int strncasecmp(const char *eersteOperand,const char *SECONDE_operand,size_t tijdsduur_WAARDE){while(tijdsduur_WAARDE--){unsigned eersteTeken=*eersteOperand++,SECONDE_teken=*SECONDE_operand++;if(eersteTeken>='A'&&eersteTeken<='Z')eersteTeken+=32;if(SECONDE_teken>='A'&&SECONDE_teken<='Z')SECONDE_teken+=32;if(eersteTeken!=SECONDE_teken)return(int)eersteTeken-(int)SECONDE_teken;if(!eersteTeken)break;}return 0;}
int strcasecmp(const char *eersteOperand,const char *SECONDE_operand){return strncasecmp(eersteOperand,SECONDE_operand,(size_t)-1);}
char *strtok_r(char *Word_sms,const char *scheidingsteken_WAARDE,char **Volgende_item){if(!Word_sms)Word_sms=*Volgende_item;while(*Word_sms&&strchr(scheidingsteken_WAARDE,*Word_sms))Word_sms++;if(!*Word_sms){*Volgende_item=Word_sms;return 0;}char *beginelement=Word_sms;while(*Word_sms&&!strchr(scheidingsteken_WAARDE,*Word_sms))Word_sms++;if(*Word_sms)*Word_sms++=0;*Volgende_item=Word_sms;return beginelement;}
unsigned long strtoul(const char *Word_sms, char **einde, int BASIS_WAARDE) {
    const char *broncode=Word_sms;unsigned long WAARDE=0;int negatieveWaarde=0,overloop_WAARDE=0;
    while(*Word_sms==' '||(*Word_sms>=9&&*Word_sms<=13))Word_sms++;
    if(*Word_sms=='-'||*Word_sms=='+')negatieveWaarde=*Word_sms++=='-';
    if((BASIS_WAARDE==0||BASIS_WAARDE==16)&&Word_sms[0]=='0'&&(Word_sms[1]=='x'||Word_sms[1]=='X')&&
       ((Word_sms[2]>='0'&&Word_sms[2]<='9')||(Word_sms[2]>='a'&&Word_sms[2]<='f')||(Word_sms[2]>='A'&&Word_sms[2]<='F'))) {BASIS_WAARDE=16;Word_sms+=2;}
    if(!BASIS_WAARDE)BASIS_WAARDE=*Word_sms=='0'?8:10;
    if(BASIS_WAARDE<2||BASIS_WAARDE>36){if(einde)*einde=(char*)broncode;return 0;}
    const char *beginelement=Word_sms;
    for(;;Word_sms++) {
        unsigned teken_WAARDE=(unsigned char)*Word_sms;
        unsigned nummer=teken_WAARDE>='0'&&teken_WAARDE<='9'?teken_WAARDE-'0':teken_WAARDE>='a'&&teken_WAARDE<='z'?teken_WAARDE-'a'+10:teken_WAARDE>='A'&&teken_WAARDE<='Z'?teken_WAARDE-'A'+10:36;
        if(nummer>=(unsigned)BASIS_WAARDE)break;
        if(WAARDE>(~0ul-nummer)/(unsigned)BASIS_WAARDE)overloop_WAARDE=1;
        if(!overloop_WAARDE)WAARDE=WAARDE*(unsigned)BASIS_WAARDE+nummer;
    }
    if(einde)*einde=(char*)(Word_sms==beginelement?broncode:Word_sms);
    return overloop_WAARDE?~0ul:negatieveWaarde?0ul-WAARDE:WAARDE;
}

/* RNG200: BCM2711 peripheral map, health errors cause fail-closed.
 * QEMU has no RNG200: the launcher supplies a fresh host CSPRNG seed at
 * reserved physical 0x01ff0000, outside both kernel BSS and EL0 arenas.
 * SHA256 key evolution supplies independent DRBG seeds; never a clock seed. */
static unsigned char testzaad[32];
static int seed_Status;
void extern_samenvatting(const void *gegevens, size_t tijdsduur_WAARDE, unsigned char resultaat[32]) {
    br_sha256_context context_WAARDE;
    br_sha256_init(&context_WAARDE); br_sha256_update(&context_WAARDE, gegevens, tijdsduur_WAARDE); br_sha256_out(&context_WAARDE, resultaat);
    memset(&context_WAARDE, 0, sizeof(context_WAARDE));
}
#define registersVanToevalsbron(positie) (*(volatile uint32_t*)(uintptr_t)(0xfe104000ul+(positie)))
int extern_willekeurig(unsigned char *doel_WAARDE,unsigned tijdsduur_WAARDE){
    if(!seed_Status){volatile unsigned char *gegevens=(void*)0x01ff0000ul;const char *markering_WAARDE="JKRENRG1";unsigned verschil=0;
        for(unsigned rangindex=0;rangindex<8;rangindex++)verschil|=gegevens[rangindex]^(unsigned char)markering_WAARDE[rangindex];
        if(!verschil){for(unsigned rangindex=0;rangindex<32;rangindex++)testzaad[rangindex]=gegevens[8+rangindex];for(unsigned rangindex=0;rangindex<40;rangindex++)gegevens[rangindex]=0;seed_Status=2;}
        else {seed_Status=1;registersVanToevalsbron(0)=(registersVanToevalsbron(0)&~0x1fffu)|1;}
    }
    if(seed_Status==2){while(tijdsduur_WAARDE){unsigned char Volgende_item[32],invoer_WAARDE[33];memcpy(invoer_WAARDE,testzaad,32);invoer_WAARDE[32]=0;extern_samenvatting(invoer_WAARDE,33,Volgende_item);
        invoer_WAARDE[32]=1;extern_samenvatting(invoer_WAARDE,33,testzaad);memset(invoer_WAARDE,0,33);
        unsigned nummer=tijdsduur_WAARDE<32?tijdsduur_WAARDE:32;memcpy(doel_WAARDE,Volgende_item,nummer);memset(Volgende_item,0,32);doel_WAARDE+=nummer;tijdsduur_WAARDE-=nummer;}return 0;}
    uintptr_t limietwaarde=leesBordmilliseconden()+1000;
    while(tijdsduur_WAARDE){if((registersVanToevalsbron(0x18)&0x80000020u)||leesBordmilliseconden()>limietwaarde)return -1;
        if(!(registersVanToevalsbron(0x24)&255))continue;uint32_t WAARDE=registersVanToevalsbron(0x20);
        for(unsigned rangindex=0;rangindex<4&&tijdsduur_WAARDE;rangindex++,tijdsduur_WAARDE--){*doel_WAARDE++=WAARDE&255;WAARDE>>=8;}}
    return 0;
}
