#include "../naamgeving/koppelnamenVanMachinecode.h"
#include "roepAan.h"
#include "libtcc.h"
#include "stdio.h"
#include <string.h>
#include <stdint.h>
extern const unsigned char *C_uitvoer(size_t *);
extern const char *bronVoorJavaVoorafcompiler(const char *);
typedef struct { unsigned char id_WAARDE[16];uint16_t TYPE_gebied,machine_TYPE;uint32_t versienummer;uint64_t beginpunt,app_header_VERSCHUIVING,sectiekop_VERSCHUIVING;uint32_t configuratie_BITS;uint16_t Grootte,app_header_formaat_wijzigen,app_header_AANTAL,sectiekop_formaat_wijzigen,sectiekop_AANTAL,sectie_naam_tabel; } header_WAARDE;
typedef struct {uint32_t TYPE_gebied,configuratie_BITS;uint64_t VERSCHUIVING_WAARDE,ADRES,fysiekAdres,grootteVanBestandssegment,grootteVanGeheugensegment,uitlijnen_grens;} segment_WAARDE;
static unsigned char kopie[16384];
static int publiceren_invoer(const char *Naam){
    size_t item_AANTAL;const unsigned char*oorspronkelijkeGegevens=C_uitvoer(&item_AANTAL);if(item_AANTAL<sizeof(header_WAARDE))return -1;
    header_WAARDE uitvoerbaar_header;memcpy(&uitvoerbaar_header,oorspronkelijkeGegevens,sizeof(uitvoerbaar_header));
    if(uitvoerbaar_header.TYPE_gebied!=2||uitvoerbaar_header.machine_TYPE!=183||uitvoerbaar_header.app_header_formaat_wijzigen!=sizeof(segment_WAARDE)||!uitvoerbaar_header.app_header_AANTAL||uitvoerbaar_header.app_header_AANTAL>16||uitvoerbaar_header.app_header_VERSCHUIVING>item_AANTAL||uitvoerbaar_header.app_header_AANTAL*sizeof(segment_WAARDE)>item_AANTAL-uitvoerbaar_header.app_header_VERSCHUIVING)return -1;
    uitvoerbaar_header.app_header_VERSCHUIVING=sizeof(uitvoerbaar_header);uitvoerbaar_header.sectiekop_VERSCHUIVING=uitvoerbaar_header.sectiekop_AANTAL=uitvoerbaar_header.sectiekop_formaat_wijzigen=uitvoerbaar_header.sectie_naam_tabel=0;memcpy(kopie,&uitvoerbaar_header,sizeof(uitvoerbaar_header));
    size_t hulpinformatie=sizeof(uitvoerbaar_header)+uitvoerbaar_header.app_header_AANTAL*sizeof(segment_WAARDE),Volgende_item=4096;unsigned char page_Lijst[3072]={0};int geldig_beginpunt=0;
    for(unsigned rangindex=0;rangindex<uitvoerbaar_header.app_header_AANTAL;rangindex++){
        segment_WAARDE gegevens_functie;header_WAARDE origineel;memcpy(&origineel,oorspronkelijkeGegevens,sizeof(origineel));memcpy(&gegevens_functie,oorspronkelijkeGegevens+origineel.app_header_VERSCHUIVING+rangindex*sizeof(gegevens_functie),sizeof(gegevens_functie));
        if(gegevens_functie.VERSCHUIVING_WAARDE>item_AANTAL||gegevens_functie.grootteVanBestandssegment>item_AANTAL-gegevens_functie.VERSCHUIVING_WAARDE||gegevens_functie.grootteVanBestandssegment>gegevens_functie.grootteVanGeheugensegment)return -1;
        if(gegevens_functie.TYPE_gebied==1){
            if((gegevens_functie.configuratie_BITS&~7u)||!(gegevens_functie.configuratie_BITS&4)||(gegevens_functie.configuratie_BITS&3)==3||gegevens_functie.ADRES<0x02000000||gegevens_functie.ADRES>0x02c00000||gegevens_functie.grootteVanGeheugensegment>0x02c00000-gegevens_functie.ADRES)return -1;
            if((gegevens_functie.configuratie_BITS&1)&&uitvoerbaar_header.beginpunt>=gegevens_functie.ADRES&&uitvoerbaar_header.beginpunt-gegevens_functie.ADRES<gegevens_functie.grootteVanBestandssegment&&!(uitvoerbaar_header.beginpunt&3))geldig_beginpunt=1;
            size_t voorafgaandeWaarde=gegevens_functie.ADRES&4095,bytewaarden=gegevens_functie.grootteVanBestandssegment?voorafgaandeWaarde+gegevens_functie.grootteVanBestandssegment:0;
            if(Volgende_item>sizeof(kopie)||bytewaarden>sizeof(kopie)-Volgende_item){printf("cc: ELF load data needs %u bytes; file limit is %u\n",(unsigned)(Volgende_item+bytewaarden),(unsigned)sizeof(kopie));return -1;}
            if(bytewaarden)memcpy(kopie+Volgende_item+voorafgaandeWaarde,oorspronkelijkeGegevens+gegevens_functie.VERSCHUIVING_WAARDE,gegevens_functie.grootteVanBestandssegment);
            gegevens_functie.ADRES-=voorafgaandeWaarde;gegevens_functie.fysiekAdres=gegevens_functie.ADRES;gegevens_functie.grootteVanGeheugensegment+=voorafgaandeWaarde;gegevens_functie.grootteVanBestandssegment=bytewaarden;gegevens_functie.VERSCHUIVING_WAARDE=Volgende_item;gegevens_functie.uitlijnen_grens=4096;
            for(uint64_t page_WAARDE=gegevens_functie.ADRES;page_WAARDE<gegevens_functie.ADRES+gegevens_functie.grootteVanGeheugensegment;page_WAARDE+=4096){unsigned ZOEKEN_INDEX=(page_WAARDE-0x02000000)/4096;if(ZOEKEN_INDEX>=sizeof(page_Lijst)||page_Lijst[ZOEKEN_INDEX]){printf("cc: ELF load segments overlap or leave user memory\n");return -1;}page_Lijst[ZOEKEN_INDEX]=1;}
            Volgende_item+=(bytewaarden+4095)&~(size_t)4095;
        }else if(gegevens_functie.TYPE_gebied==4){if(gegevens_functie.grootteVanBestandssegment>4096-hulpinformatie)return -1;memcpy(kopie+hulpinformatie,oorspronkelijkeGegevens+gegevens_functie.VERSCHUIVING_WAARDE,gegevens_functie.grootteVanBestandssegment);gegevens_functie.VERSCHUIVING_WAARDE=hulpinformatie;hulpinformatie+=gegevens_functie.grootteVanBestandssegment;}
        else if(gegevens_functie.TYPE_gebied!=0&&gegevens_functie.TYPE_gebied!=6&&gegevens_functie.TYPE_gebied!=0x6474e551)return -1;
        memcpy(kopie+uitvoerbaar_header.app_header_VERSCHUIVING+rangindex*sizeof(gegevens_functie),&gegevens_functie,sizeof(gegevens_functie));
    }
    if(!geldig_beginpunt)return -1;
    intptr_t bestandsingang=doeGebruikersaanroep(3,(uintptr_t)Naam,577,0600,0,0,0);if(bestandsingang<0){printf("cc: cannot create output file, error %d\n",(int)bestandsingang);return -1;}
    intptr_t geschreven=doeGebruikersaanroep(1,bestandsingang,(uintptr_t)kopie,Volgende_item,0,0,0);doeGebruikersaanroep(4,bestandsingang,0,0,0,0,0);return geschreven==(intptr_t)Volgende_item?0:-1;
}
int START_gebruiker_app(int methode_MODUS){
    char invoer[256],geselecteerdeVermelding[256],uitvoer[256]="a.elf";
    int argumentaantal=doeGebruikersaanroep(15,UINTPTR_MAX,0,0,0,0,0);
    if(argumentaantal!=1&&argumentaantal!=3){printf(methode_MODUS?"Usage: jaot FILE.class|FILE.jar [-o FILE.elf]\n":"Usage: cc FILE.c [-o FILE.elf] (TinyCC/native ABI)\n");return 2;}
    if(doeGebruikersaanroep(15,0,(uintptr_t)invoer,sizeof(invoer),0,0,0)<0)return 2;
    if(argumentaantal==1&&(!strcmp(invoer,"--version")||!strcmp(invoer,"-version"))){printf(methode_MODUS?"jkoros jaot 0.1: static Java subset -> native ARM64 ELF\n":"jkoros TinyCC ARM64: freestanding C, native ABI v1\n");return 0;}
    if(argumentaantal==3){doeGebruikersaanroep(15,1,(uintptr_t)geselecteerdeVermelding,sizeof(geselecteerdeVermelding),0,0,0);if(strcmp(geselecteerdeVermelding,"-o")||doeGebruikersaanroep(15,2,(uintptr_t)uitvoer,sizeof(uitvoer),0,0,0)<0)return 2;}
    if(!strcmp(invoer,uitvoer)){printf("cc: input and output must differ\n");return 2;}
    TCCState*tekenreeks_gegevens=tcc_new();if(!tekenreeks_gegevens)return 1;
    tcc_undefine_symbol(tekenreeks_gegevens,"__linux__");tcc_undefine_symbol(tekenreeks_gegevens,"__linux");tcc_undefine_symbol(tekenreeks_gegevens,"linux");
    tcc_undefine_symbol(tekenreeks_gegevens,"__unix__");tcc_undefine_symbol(tekenreeks_gegevens,"__unix");tcc_undefine_symbol(tekenreeks_gegevens,"unix");
    tcc_undefine_symbol(tekenreeks_gegevens,"__STDC_HOSTED__");tcc_define_symbol(tekenreeks_gegevens,"__STDC_HOSTED__","0");tcc_define_symbol(tekenreeks_gegevens,"__JKOROS__","1");
    tcc_set_options(tekenreeks_gegevens,"-nostdlib -nostdinc -static -Wl,-Ttext=0x02000000,-section-alignment=0x1000");
    tcc_add_include_path(tekenreeks_gegevens,"/sdk/include");
    int teruggegevenWaarde=tcc_set_output_type(tekenreeks_gegevens,TCC_OUTPUT_EXE);
    if(!teruggegevenWaarde){if(methode_MODUS){const char*oorspronkelijkeGegevens=bronVoorJavaVoorafcompiler(invoer);teruggegevenWaarde=oorspronkelijkeGegevens?tcc_compile_string(tekenreeks_gegevens,oorspronkelijkeGegevens):-1;}else teruggegevenWaarde=tcc_add_file(tekenreeks_gegevens,invoer);}
    if(!teruggegevenWaarde)teruggegevenWaarde=tcc_add_file(tekenreeks_gegevens,"/sdk/lib/start.o");
    if(!teruggegevenWaarde)teruggegevenWaarde=tcc_add_file(tekenreeks_gegevens,"/sdk/lib/crt.o");
    if(!teruggegevenWaarde&&methode_MODUS)teruggegevenWaarde=tcc_add_file(tekenreeks_gegevens,"/sdk/lib/aot-runtime.o");
    if(!teruggegevenWaarde)teruggegevenWaarde=tcc_add_file(tekenreeks_gegevens,"/sdk/lib/libposix-kor-user.a");
    if(!teruggegevenWaarde)teruggegevenWaarde=tcc_output_file(tekenreeks_gegevens,"/@cc-output");
    if(!teruggegevenWaarde)teruggegevenWaarde=publiceren_invoer(uitvoer);
    tcc_delete(tekenreeks_gegevens);
    if(teruggegevenWaarde){printf("cc: failed; output requires native ABI and <=16384 bytes\n");return 1;}
    printf(methode_MODUS?"AOT compiled native ARM64 ELF: %s\n":"Compiled native ARM64 ELF: %s\n",uitvoer);return 0;
}
