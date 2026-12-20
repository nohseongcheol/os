/* vi-style UTF-8 editor, a protected EL0 program using only JKOROS syscalls. */
#include "çağrıYap.h"
#include "Dosya_ABI.h"
#define Düzenleyici_kapasite 16384
static unsigned char metin[Düzenleyici_kapasite],geri_alma_veri[Düzenleyici_kapasite],kopyalananVeri[Düzenleyici_kapasite],KR_veri[1024];
static int süre_değer,Dizin_değer,tepeGirdisi,sol,değişmişMi,Ekle,geri_alma_süre,üstTaraf,geri_alma_Değişiklikler,geriAlınabilir,örnek_süre,kullanılanKapasite,SÜTUNSAY=68,SATIR_BAĞ_DEĞ_SAY=19;
static char Dosya_girdi_ad[64],komut[128],BUL_girdi[128];
static const char *uyarı_SMS="NORMAL  i:insert  :w:save  :q:quit";
static unsigned Beklemede_tuş;
static int yardım_alan,Durum_RESİM,Durum_sıra;
static void boşaltmak(void){if(kullanılanKapasite){kullanıcıÇağrısı(1,1,(uintptr_t)KR_veri,kullanılanKapasite,0,0,0);kullanılanKapasite=0;}}
static void bayt_veri(unsigned kod_noktası){if(Durum_RESİM){if((kod_noktası&192)!=128){Durum_sıra+=kod_noktası>=196?2:1;}if(Durum_sıra>=SÜTUNSAY)return;}if(kullanılanKapasite==(int)sizeof(KR_veri))boşaltmak();KR_veri[kullanılanKapasite++]=kod_noktası;}
static void metinÜret(const char *dize_veri){while(*dize_veri)bayt_veri((unsigned char)*dize_veri++);}
static void sayısalDeğer(unsigned öğe_BAĞ_DEĞ_SAY){char SANİYE_değer[12];int sıraDizini=0;do{SANİYE_değer[sıraDizini++]='0'+öğe_BAĞ_DEĞ_SAY%10;öğe_BAĞ_DEĞ_SAY/=10;}while(öğe_BAĞ_DEĞ_SAY);while(sıraDizini)bayt_veri(SANİYE_değer[--sıraDizini]);}
static void taşımak_değer_83b651b8(int SATIR_konum,int SÜTUN_konum){metinÜret("\033[");sayısalDeğer(SATIR_konum);bayt_veri(';');sayısalDeğer(SÜTUN_konum);bayt_veri('H');}
static int Önceki(int veri_konum){if(veri_konum){veri_konum--;while(veri_konum>0&&(metin[veri_konum]&192)==128)veri_konum--;}return veri_konum;}
static int Sonraki_öğe(int veri_konum){if(veri_konum<süre_değer){veri_konum++;while(veri_konum<süre_değer&&(metin[veri_konum]&192)==128)veri_konum++;}return veri_konum;}
static int çalıştır(int veri_konum){while(veri_konum>0&&metin[veri_konum-1]!='\n')veri_konum--;return veri_konum;}
static int Bitiş_Ofset(int veri_konum){while(veri_konum<süre_değer&&metin[veri_konum]!='\n')veri_konum++;return veri_konum;}
static int genişliği(unsigned kod_noktası){return kod_noktası>=196?2:1;}
static int SÜTUN(int veri_konum){int kod_noktası=0;for(int sıraDizini=çalıştır(veri_konum);sıraDizini<veri_konum;sıraDizini=Sonraki_öğe(sıraDizini))kod_noktası+=metin[sıraDizini]=='\t'?4-kod_noktası%4:genişliği(metin[sıraDizini]);return kod_noktası;}
static void denetim_noktası(void){for(int sıraDizini=0;sıraDizini<süre_değer;sıraDizini++)geri_alma_veri[sıraDizini]=metin[sıraDizini];geri_alma_süre=süre_değer;üstTaraf=Dizin_değer;geri_alma_Değişiklikler=değişmişMi;geriAlınabilir=1;}
static void baytlarıTemizle(int çıkışKonumu,int varışKonumu){denetim_noktası();for(int sıraDizini=varışKonumu;sıraDizini<süre_değer;sıraDizini++)metin[çıkışKonumu+sıraDizini-varışKonumu]=metin[sıraDizini];süre_değer-=varışKonumu-çıkışKonumu;Dizin_değer=çıkışKonumu;değişmişMi=1;}
static int Ekleme_değer(const unsigned char *dize_veri,int öğe_BAĞ_DEĞ_SAY){if(öğe_BAĞ_DEĞ_SAY>Düzenleyici_kapasite-süre_değer){uyarı_SMS="File full (16384 bytes)";return 0;}denetim_noktası();for(int sıraDizini=süre_değer-1;sıraDizini>=Dizin_değer;sıraDizini--)metin[sıraDizini+öğe_BAĞ_DEĞ_SAY]=metin[sıraDizini];for(int sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++)metin[Dizin_değer+sıraDizini]=dize_veri[sıraDizini];süre_değer+=öğe_BAĞ_DEĞ_SAY;Dizin_değer+=öğe_BAĞ_DEĞ_SAY;değişmişMi=1;return 1;}
static void Dikey(int fark){int SÜTUN_konum=SÜTUN(Dizin_değer),veri_konum=çalıştır(Dizin_değer);if(fark<0){if(!veri_konum)return;veri_konum=çalıştır(veri_konum-1);}else{veri_konum=Bitiş_Ofset(veri_konum);if(veri_konum==süre_değer)return;veri_konum++;}int kod_noktası=0;while(veri_konum<süre_değer&&metin[veri_konum]!='\n'&&kod_noktası<SÜTUN_konum){kod_noktası+=metin[veri_konum]=='\t'?4-kod_noktası%4:genişliği(metin[veri_konum]);veri_konum=Sonraki_öğe(veri_konum);}Dizin_değer=veri_konum;}
static void ekranıÇiz(void){
    if(Dizin_değer>süre_değer)Dizin_değer=süre_değer;if(tepeGirdisi>Dizin_değer)tepeGirdisi=çalıştır(Dizin_değer);tepeGirdisi=çalıştır(tepeGirdisi);
    int SATIR_konum=0;for(int sıraDizini=tepeGirdisi;sıraDizini<Dizin_değer;sıraDizini++)if(metin[sıraDizini]=='\n')SATIR_konum++;
    while(SATIR_konum>=SATIR_BAĞ_DEĞ_SAY-1){tepeGirdisi=Bitiş_Ofset(tepeGirdisi);if(tepeGirdisi<süre_değer)tepeGirdisi++;SATIR_konum--;}
    int SÜTUN_konum=SÜTUN(Dizin_değer);if(SÜTUN_konum<sol)sol=SÜTUN_konum;if(SÜTUN_konum-sol>=SÜTUNSAY-1)sol=SÜTUN_konum-SÜTUNSAY+2;
    metinÜret("\033[?25l");int veri_konum=tepeGirdisi;
    for(int dönenDeğer=0;dönenDeğer<SATIR_BAĞ_DEĞ_SAY-1;dönenDeğer++){
        taşımak_değer_83b651b8(dönenDeğer+1,1);metinÜret("\033[0m\033[2K");int kod_noktası=0,boyandıMı=0;
        if(veri_konum>=süre_değer&&dönenDeğer>SATIR_konum){metinÜret("\033[90m~\033[0m");continue;}
        while(veri_konum<süre_değer&&metin[veri_konum]!='\n'){
            int Sonraki_Ofset=Sonraki_öğe(veri_konum),istenenGenişlikDeğeri=metin[veri_konum]=='\t'?4-kod_noktası%4:genişliği(metin[veri_konum]);
            if(kod_noktası>=sol&&kod_noktası-sol+istenenGenişlikDeğeri<SÜTUNSAY){
                if(metin[veri_konum]=='\t'){for(int içSıra=0;içSıra<istenenGenişlikDeğeri;içSıra++)bayt_veri(' ');}else if(metin[veri_konum]<32||metin[veri_konum]==127){bayt_veri('?');}else for(int içSıra=veri_konum;içSıra<Sonraki_Ofset;içSıra++)bayt_veri(metin[içSıra]);boyandıMı+=istenenGenişlikDeğeri;
            }kod_noktası+=istenenGenişlikDeğeri;veri_konum=Sonraki_Ofset;
        }
        (void)boyandıMı;if(veri_konum<süre_değer)veri_konum++;
    }
    taşımak_değer_83b651b8(SATIR_BAĞ_DEĞ_SAY,1);metinÜret("\033[7m\033[2K");Durum_RESİM=1;Durum_sıra=0;metinÜret(Ekle?"INSERT ":"NORMAL ");
    int adBaytları=0;while(Dosya_girdi_ad[adBaytları]&&adBaytları<30)bayt_veri(Dosya_girdi_ad[adBaytları++]);metinÜret(değişmişMi?" [+] ":" ");
    metinÜret("L");int girdi_satırı=1;for(int sıraDizini=0;sıraDizini<Dizin_değer;sıraDizini++)if(metin[sıraDizini]=='\n')girdi_satırı++;sayısalDeğer(girdi_satırı);metinÜret(" ");
    // A second status is printed only when it fits; command/message is ASCII.
    if(uyarı_SMS){int öğe_BAĞ_DEĞ_SAY=0;metinÜret(" | ");while(uyarı_SMS[öğe_BAĞ_DEĞ_SAY]&&öğe_BAĞ_DEĞ_SAY<20)bayt_veri(uyarı_SMS[öğe_BAĞ_DEĞ_SAY++]);}
    Durum_RESİM=0;metinÜret("\033[0m");taşımak_değer_83b651b8(SATIR_konum+1,SÜTUN_konum-sol+1);metinÜret("\033[?25h");boşaltmak();
}
static int basılanDeğer(void){
    if(Beklemede_tuş){int üçüncüDizin=Beklemede_tuş;Beklemede_tuş=0;return üçüncüDizin;}
    for(;;){
        int üçüncüDizin=kullanıcıÇağrısı(16,1,0,0,0,0,0);
        unsigned Boyut=kullanıcıÇağrısı(16,3,0,0,0,0,0);
        if(SÜTUNSAY!=(int)(Boyut&65535)||SATIR_BAĞ_DEĞ_SAY!=(int)(Boyut>>16)){
            SÜTUNSAY=Boyut&65535;SATIR_BAĞ_DEĞ_SAY=Boyut>>16;ekranıÇiz();
            if(yardım_alan){taşımak_değer_83b651b8(SATIR_BAĞ_DEĞ_SAY,1);metinÜret("\033[0m\033[2K");bayt_veri(yardım_alan);metinÜret(komut);boşaltmak();}
        }
        if(üçüncüDizin>=0)return üçüncüDizin;
    }
}
static int kaçışlı(void){
    unsigned geçerli_konum=kullanıcıÇağrısı(7,0,0,0,0,0,0);int üçüncüDizin=-1;
    while((unsigned)kullanıcıÇağrısı(7,0,0,0,0,0,0)-geçerli_konum<100){üçüncüDizin=kullanıcıÇağrısı(16,1,0,0,0,0,0);if(üçüncüDizin>=0)break;}
    if(üçüncüDizin<0)return 27;if(üçüncüDizin!='['&&üçüncüDizin!='O'){Beklemede_tuş=üçüncüDizin;return 27;}
    int öğe_BAĞ_DEĞ_SAY=0;for(int sıraDizini=0;sıraDizini<12;sıraDizini++){üçüncüDizin=basılanDeğer();if(üçüncüDizin>='0'&&üçüncüDizin<='9'){öğe_BAĞ_DEĞ_SAY=öğe_BAĞ_DEĞ_SAY*10+üçüncüDizin-'0';continue;}if(üçüncüDizin=='A')return 1001;if(üçüncüDizin=='B')return 1002;if(üçüncüDizin=='C')return 1003;if(üçüncüDizin=='D')return 1004;if(üçüncüDizin=='H')return 1005;if(üçüncüDizin=='F')return 1006;if(üçüncüDizin=='~')return öğe_BAĞ_DEĞ_SAY==3?1007:öğe_BAĞ_DEĞ_SAY==5?1008:öğe_BAĞ_DEĞ_SAY==6?1009:öğe_BAĞ_DEĞ_SAY==1?1005:öğe_BAĞ_DEĞ_SAY==4?1006:27;return 27;}return 27;
}
static int depo_değer(void){
    int dosya_tanıtıcısı=açık_Dosya(Dosya_girdi_ad,R_W|YoksaOluştur|kesmek_içindekiler,0600);if(dosya_tanıtıcısı<0){uyarı_SMS="Cannot open for save";return 0;}
    intptr_t öğe_BAĞ_DEĞ_SAY=yazma_Dosya_veri(dosya_tanıtıcısı,metin,süre_değer);Kapat_Dosya(dosya_tanıtıcısı);if(öğe_BAĞ_DEĞ_SAY!=süre_değer){uyarı_SMS="Write failed";return 0;}değişmişMi=0;uyarı_SMS="Saved (RAM)";return 1;
}
static int eşitMi(const char *ilkDeğer,const char *SANİYE_değer){while(*ilkDeğer&&*ilkDeğer==*SANİYE_değer){ilkDeğer++;SANİYE_değer++;}return *ilkDeğer==*SANİYE_değer;}
static void BUL_Sonraki(void){int öğe_BAĞ_DEĞ_SAY=0;while(BUL_girdi[öğe_BAĞ_DEĞ_SAY])öğe_BAĞ_DEĞ_SAY++;if(!öğe_BAĞ_DEĞ_SAY){uyarı_SMS="No search pattern";return;}for(int sıraDizini=1;sıraDizini<=süre_değer;sıraDizini++){int veri_konum=(Dizin_değer+sıraDizini)%(süre_değer?süre_değer:1),içSıra=0;while(içSıra<öğe_BAĞ_DEĞ_SAY&&veri_konum+içSıra<süre_değer&&metin[veri_konum+içSıra]==(unsigned char)BUL_girdi[içSıra])içSıra++;if(içSıra==öğe_BAĞ_DEĞ_SAY){Dizin_değer=veri_konum;uyarı_SMS="Match";return;}}uyarı_SMS="Pattern not found";}
static int istem(int alan_değer){
    int öğe_BAĞ_DEĞ_SAY=0;komut[0]=0;
    for(;;){taşımak_değer_83b651b8(SATIR_BAĞ_DEĞ_SAY,1);metinÜret("\033[0m\033[2K");bayt_veri(alan_değer);metinÜret(komut);boşaltmak();yardım_alan=alan_değer;int üçüncüDizin=basılanDeğer();yardım_alan=0;
        if(üçüncüDizin==27||üçüncüDizin==3)return 0;if(üçüncüDizin==13||üçüncüDizin==10)break;
        if(üçüncüDizin==127||üçüncüDizin==8){if(öğe_BAĞ_DEĞ_SAY){öğe_BAĞ_DEĞ_SAY--;while(öğe_BAĞ_DEĞ_SAY>0&&((unsigned char)komut[öğe_BAĞ_DEĞ_SAY]&192)==128)öğe_BAĞ_DEĞ_SAY--;komut[öğe_BAĞ_DEĞ_SAY]=0;}continue;}
        if(üçüncüDizin>=32&&üçüncüDizin<256&&öğe_BAĞ_DEĞ_SAY<120){komut[öğe_BAĞ_DEĞ_SAY++]=üçüncüDizin;komut[öğe_BAĞ_DEĞ_SAY]=0;}
    }
    if(alan_değer=='/'){for(int sıraDizini=0;sıraDizini<=öğe_BAĞ_DEĞ_SAY;sıraDizini++)BUL_girdi[sıraDizini]=komut[sıraDizini];BUL_Sonraki();return 0;}
    if(eşitMi(komut,"q!"))return 1;
    if(eşitMi(komut,"q")){if(!değişmişMi)return 1;uyarı_SMS="Unsaved: :w or :q!";return 0;}
    if(eşitMi(komut,"wq")||eşitMi(komut,"x"))return depo_değer();
    if(eşitMi(komut,"w")){depo_değer();return 0;}
    if(komut[0]=='w'&&komut[1]==' '){int sıraDizini=2;while(komut[sıraDizini]==' ')sıraDizini++;int Boyut=öğe_BAĞ_DEĞ_SAY-sıraDizini;if(Boyut<1||Boyut>63){uyarı_SMS="Invalid file name";return 0;}for(int içSıra=0;içSıra<Boyut;içSıra++)Dosya_girdi_ad[içSıra]=komut[sıraDizini+içSıra];Dosya_girdi_ad[Boyut]=0;depo_değer();return 0;}
    int girdi_satırı=0;for(int sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++){if(komut[sıraDizini]<'0'||komut[sıraDizini]>'9'){girdi_satırı=0;break;}girdi_satırı=girdi_satırı*10+komut[sıraDizini]-'0';if(girdi_satırı>16384){girdi_satırı=0;break;}}
    if(girdi_satırı){Dizin_değer=0;while(--girdi_satırı&&Dizin_değer<süre_değer){Dizin_değer=Bitiş_Ofset(Dizin_değer);if(Dizin_değer<süre_değer)Dizin_değer++;}return 0;}
    uyarı_SMS="Unknown vi command";return 0;
}
int Start_kullanıcı_program(int yokSayılanDeğer){
    (void)yokSayılanDeğer;if(kullanıcı_bağımsız_değişken_BAĞ_DEĞ_SAY()!=1||kullanıcı_bağımsız_değişken(0,Dosya_girdi_ad,sizeof(Dosya_girdi_ad))<0){metinÜret("Usage: vi FILE\n");boşaltmak();return 2;}
    int dosya_tanıtıcısı=açık_Dosya(Dosya_girdi_ad,salt_okunur_değer,0);
    if(dosya_tanıtıcısı>=0){int öğe_BAĞ_DEĞ_SAY=dosya_boyutu(dosya_tanıtıcısı);if(öğe_BAĞ_DEĞ_SAY<0||öğe_BAĞ_DEĞ_SAY>Düzenleyici_kapasite){Kapat_Dosya(dosya_tanıtıcısı);return 1;}süre_değer=dosyaVerisiniOku(dosya_tanıtıcısı,metin,öğe_BAĞ_DEĞ_SAY);Kapat_Dosya(dosya_tanıtıcısı);if(süre_değer!=öğe_BAĞ_DEĞ_SAY)return 1;for(int sıraDizini=0;sıraDizini<süre_değer;sıraDizini++)if(!metin[sıraDizini]){metinÜret("vi: NUL byte in text file\n");boşaltmak();return 1;}}
    else if(hata_numarası!=2){metinÜret("vi: cannot read file\n");boşaltmak();return 1;}
    int solukRenk=kullanıcıÇağrısı(16,0,0,0,0,0,0);if(solukRenk<0){metinÜret("vi: use a standalone interactive command\n");boşaltmak();return 1;}SÜTUNSAY=solukRenk&65535;SATIR_BAĞ_DEĞ_SAY=(unsigned)solukRenk>>16;
    metinÜret("\033[2J\033[H");boşaltmak();
    int satır_aralığı_parça=0,çıkış_program=0;
    while(!çıkış_program){ekranıÇiz();int üçüncüDizin=basılanDeğer();if(üçüncüDizin==27)üçüncüDizin=kaçışlı();uyarı_SMS=0;
        if(üçüncüDizin==1001){Dikey(-1);continue;}if(üçüncüDizin==1002){Dikey(1);continue;}if(üçüncüDizin==1003){Dizin_değer=Sonraki_öğe(Dizin_değer);continue;}if(üçüncüDizin==1004){Dizin_değer=Önceki(Dizin_değer);continue;}
        if(üçüncüDizin==1005){Dizin_değer=çalıştır(Dizin_değer);continue;}if(üçüncüDizin==1006){Dizin_değer=Bitiş_Ofset(Dizin_değer);continue;}
        if(üçüncüDizin==1008||üçüncüDizin==1009){for(int sıraDizini=0;sıraDizini<SATIR_BAĞ_DEĞ_SAY-2;sıraDizini++)Dikey(üçüncüDizin==1008?-1:1);continue;}
        if(Ekle){
            if(üçüncüDizin==27||üçüncüDizin==3){Ekle=0;continue;}
            if(üçüncüDizin==127||üçüncüDizin==8){if(Dizin_değer)baytlarıTemizle(Önceki(Dizin_değer),Dizin_değer);continue;}
            if(üçüncüDizin==1007){if(Dizin_değer<süre_değer)baytlarıTemizle(Dizin_değer,Sonraki_öğe(Dizin_değer));continue;}
            if(üçüncüDizin==13)üçüncüDizin=10;if(üçüncüDizin==10||üçüncüDizin==9||(üçüncüDizin>=32&&üçüncüDizin<256)){
                unsigned char SANİYE_değer[4];SANİYE_değer[0]=üçüncüDizin;int öğe_BAĞ_DEĞ_SAY=üçüncüDizin<128?1:üçüncüDizin>=0xc2&&üçüncüDizin<0xe0?2:üçüncüDizin<0xf0?3:üçüncüDizin<=0xf4?4:0;
                if(!öğe_BAĞ_DEĞ_SAY){uyarı_SMS="Invalid UTF-8";continue;}int geçerli=1;for(int sıraDizini=1;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++){int kod_noktası=basılanDeğer();if(kod_noktası<128||kod_noktası>191){Beklemede_tuş=kod_noktası;geçerli=0;break;}SANİYE_değer[sıraDizini]=kod_noktası;}
                if(geçerli)Ekleme_değer(SANİYE_değer,öğe_BAĞ_DEĞ_SAY);
            }continue;
        }
        if(satır_aralığı_parça){int veri_konum=satır_aralığı_parça;satır_aralığı_parça=0;if(veri_konum=='g'&&üçüncüDizin=='g'){Dizin_değer=0;continue;}if(veri_konum=='Z'&&üçüncüDizin=='Z'){çıkış_program=depo_değer();continue;}if((veri_konum=='d'&&üçüncüDizin=='d')||(veri_konum=='y'&&üçüncüDizin=='y')){int ilkDeğer=çalıştır(Dizin_değer),SANİYE_değer=Bitiş_Ofset(Dizin_değer);if(SANİYE_değer<süre_değer)SANİYE_değer++;örnek_süre=SANİYE_değer-ilkDeğer;for(int sıraDizini=0;sıraDizini<örnek_süre;sıraDizini++)kopyalananVeri[sıraDizini]=metin[ilkDeğer+sıraDizini];if(veri_konum=='d')baytlarıTemizle(ilkDeğer,SANİYE_değer);continue;}}
        if(üçüncüDizin=='i'){Ekle=1;continue;}if(üçüncüDizin=='a'){if(Dizin_değer<Bitiş_Ofset(Dizin_değer))Dizin_değer=Sonraki_öğe(Dizin_değer);Ekle=1;continue;}
        if(üçüncüDizin=='I'){Dizin_değer=çalıştır(Dizin_değer);Ekle=1;continue;}if(üçüncüDizin=='A'){Dizin_değer=Bitiş_Ofset(Dizin_değer);Ekle=1;continue;}
        if(üçüncüDizin=='o'||üçüncüDizin=='O'){unsigned char hat_Bitiş='\n';Dizin_değer=üçüncüDizin=='o'?Bitiş_Ofset(Dizin_değer):çalıştır(Dizin_değer);if(Ekleme_değer(&hat_Bitiş,1)){if(üçüncüDizin=='O')Dizin_değer--;Ekle=1;}continue;}
        if(üçüncüDizin=='h'){Dizin_değer=Önceki(Dizin_değer);continue;}if(üçüncüDizin=='l'){Dizin_değer=Sonraki_öğe(Dizin_değer);continue;}if(üçüncüDizin=='j'){Dikey(1);continue;}if(üçüncüDizin=='k'){Dikey(-1);continue;}
        if(üçüncüDizin=='0'){Dizin_değer=çalıştır(Dizin_değer);continue;}if(üçüncüDizin=='$'){Dizin_değer=Bitiş_Ofset(Dizin_değer);continue;}if(üçüncüDizin=='G'){Dizin_değer=çalıştır(süre_değer);continue;}
        if(üçüncüDizin=='g'||üçüncüDizin=='d'||üçüncüDizin=='y'||üçüncüDizin=='Z'){satır_aralığı_parça=üçüncüDizin;continue;}
        if(üçüncüDizin=='x'||üçüncüDizin==1007){if(Dizin_değer<süre_değer)baytlarıTemizle(Dizin_değer,Sonraki_öğe(Dizin_değer));continue;}
        if(üçüncüDizin=='p'&&örnek_süre){Dizin_değer=Bitiş_Ofset(Dizin_değer);if(Dizin_değer<süre_değer)Dizin_değer++;Ekleme_değer(kopyalananVeri,örnek_süre);continue;}
        if(üçüncüDizin=='u'&&geriAlınabilir){for(int sıraDizini=0;sıraDizini<Düzenleyici_kapasite;sıraDizini++){unsigned char SANİYE_değer=metin[sıraDizini];metin[sıraDizini]=geri_alma_veri[sıraDizini];geri_alma_veri[sıraDizini]=SANİYE_değer;}int öğe_BAĞ_DEĞ_SAY=süre_değer;süre_değer=geri_alma_süre;geri_alma_süre=öğe_BAĞ_DEĞ_SAY;öğe_BAĞ_DEĞ_SAY=Dizin_değer;Dizin_değer=üstTaraf;üstTaraf=öğe_BAĞ_DEĞ_SAY;öğe_BAĞ_DEĞ_SAY=değişmişMi;değişmişMi=geri_alma_Değişiklikler;geri_alma_Değişiklikler=öğe_BAĞ_DEĞ_SAY;continue;}
        if(üçüncüDizin==':'||üçüncüDizin=='/'){çıkış_program=istem(üçüncüDizin);continue;}if(üçüncüDizin=='n'){BUL_Sonraki();continue;}
    }
    metinÜret("\033[0m\033[?25h\033[2J\033[H");boşaltmak();kullanıcıÇağrısı(16,2,0,0,0,0,0);return 0;
}
