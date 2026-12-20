// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** fiili_veri çekirdek_değer 상태를 읽는 IPv4·ICMP·göreviYap·Bellek_değer·RAM depo_kök 관리 komut. */
public final class Sistem_araç {
    static int ADRES_değer;
    static boolean eşitMetin(int Dizin, String Word_SMS) { return KomutYorumlayıcı.eşitMetin(Dizin, Word_SMS); }
    static int öğe_BAĞ_DEĞ_SAY() { return KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY; }
    static void hata_değer(String BeniOku) { KomutYorumlayıcı.sonuç=2; UçbirimGirdiÇıktısı.Yazma(BeniOku); UçbirimGirdiÇıktısı.Karakterler(10); }
    static void hata(int değer) { KomutYorumlayıcı.hata(değer); }
    static void sayıGirdisi(String İsim, int değer) { UçbirimGirdiÇıktısı.Yazma(İsim); UçbirimGirdiÇıktısı.sayı(değer); UçbirimGirdiÇıktısı.Karakterler(10); }
    static int rakam_değer(int Dizin, int kapasiteSınırı) {
        if (Dizin>=öğe_BAĞ_DEĞ_SAY() || KomutYorumlayıcı.süre_değer[Dizin]==0) return -1;
        int değer=0;
        for (int sıraDizini=0; sıraDizini<KomutYorumlayıcı.süre_değer[Dizin]; sıraDizini++) {
            int karakter_değer=KomutYorumlayıcı.belirteç_değer[KomutYorumlayıcı.başlangıçNoktası[Dizin]+sıraDizini]-'0';
            if (karakter_değer<0 || karakter_değer>9 || değer>(kapasiteSınırı-karakter_değer)/10) return -1;
            değer=değer*10+karakter_değer;
        }
        return değer<=kapasiteSınırı?değer:-1;
    }
    static boolean adresiOku(int Dizin) {
        if (Dizin>=öğe_BAĞ_DEĞ_SAY()) return false;
        int değer=0, öbek_değer=0, rakam_BAĞ_DEĞ_SAY=0, puan_BAĞ_DEĞ_SAY=0;
        for (int sıraDizini=0; sıraDizini<KomutYorumlayıcı.süre_değer[Dizin]; sıraDizini++) {
            int karakter_değer=KomutYorumlayıcı.belirteç_değer[KomutYorumlayıcı.başlangıçNoktası[Dizin]+sıraDizini];
            if (karakter_değer=='.') { if (rakam_BAĞ_DEĞ_SAY==0 || ++puan_BAĞ_DEĞ_SAY>3) return false; değer=(değer<<8)|öbek_değer; öbek_değer=rakam_BAĞ_DEĞ_SAY=0; }
            else { if (karakter_değer<'0' || karakter_değer>'9' || ++rakam_BAĞ_DEĞ_SAY>3) return false; öbek_değer=öbek_değer*10+karakter_değer-'0'; if(öbek_değer>255)return false; }
        }
        if (puan_BAĞ_DEĞ_SAY!=3 || rakam_BAĞ_DEĞ_SAY==0) return false;
        ADRES_değer=(değer<<8)|öbek_değer; return true;
    }
    static void yazma_ADRES(int değer) {
        UçbirimGirdiÇıktısı.sayı((değer>>>24)&255); UçbirimGirdiÇıktısı.Karakterler('.'); UçbirimGirdiÇıktısı.sayı((değer>>>16)&255); UçbirimGirdiÇıktısı.Karakterler('.');
        UçbirimGirdiÇıktısı.sayı((değer>>>8)&255); UçbirimGirdiÇıktısı.Karakterler('.'); UçbirimGirdiÇıktısı.sayı(değer&255);
    }
    static void şov_ağ_Durum() {
        UçbirimGirdiÇıktısı.Yazma(Pano.ağ_Durum(20,0)!=0?"en0: ":"sl0: "); UçbirimGirdiÇıktısı.Yazma(Pano.ağ_Durum(3,0)!=0?"UP":"DOWN");
        UçbirimGirdiÇıktısı.Yazma(Pano.ağ_Durum(20,0)!=0?" IPv4 GENET mtu 1500":" IPv4 SLIP mtu 1500");
        UçbirimGirdiÇıktısı.Yazma(Pano.ağ_Durum(21,0)!=0?" LINK UP\n  inet ":" LINK DOWN\n  inet "); yazma_ADRES(Pano.ağ_Durum(0,0));
        UçbirimGirdiÇıktısı.Yazma(" netmask "); yazma_ADRES(Pano.ağ_Durum(1,0)); UçbirimGirdiÇıktısı.Yazma(" gateway "); yazma_ADRES(Pano.ağ_Durum(2,0)); UçbirimGirdiÇıktısı.Karakterler(10);
        UçbirimGirdiÇıktısı.Yazma("  RX packets "); UçbirimGirdiÇıktısı.sayı(Pano.ağ_Durum(4,0)); UçbirimGirdiÇıktısı.Yazma(" bytes "); UçbirimGirdiÇıktısı.sayı(Pano.ağ_Durum(6,0));
        UçbirimGirdiÇıktısı.Yazma(" TX packets "); UçbirimGirdiÇıktısı.sayı(Pano.ağ_Durum(5,0)); UçbirimGirdiÇıktısı.Yazma(" bytes "); UçbirimGirdiÇıktısı.sayı(Pano.ağ_Durum(7,0)); UçbirimGirdiÇıktısı.Karakterler(10);
        sayıGirdisi("  dropped ",Pano.ağ_Durum(8,0));
    }
    static void küme_ADRES(int çalıştır) {
        if (öğe_BAĞ_DEĞ_SAY()!=çalıştır+3 || !adresiOku(çalıştır)) { hata_değer("사용법: ipconfig set ADRES 주소가림 ağ_geçidi_değer"); return; }
        int ADRES=ADRES_değer;
        if(!adresiOku(çalıştır+1)){hata_değer("Invalid IPv4 netmask");return;} int maske_değer=ADRES_değer;
        if(!adresiOku(çalıştır+2)){hata_değer("Invalid IPv4 gateway");return;}
        int sonuç=Pano.ağ_Ayarlar(0,ADRES,maske_değer,ADRES_değer);
        if(sonuç<0) { hata(sonuç); if(sonuç==-16)UçbirimGirdiÇıktısı.Yazma("Close sockets and stop ftpd before changing address.\n"); }
        else { UçbirimGirdiÇıktısı.Yazma("IPv4 configuration applied (until reboot)\n"); şov_ağ_Durum(); }
    }
    static void ağ_komut(boolean IP_adresi) {
        if (öğe_BAĞ_DEĞ_SAY()==1 || öğe_BAĞ_DEĞ_SAY()==2 && (eşitMetin(1,"show") || eşitMetin(1,"addr") || eşitMetin(1,"address") || eşitMetin(1,"sl0") || eşitMetin(1,"en0")) || öğe_BAĞ_DEĞ_SAY()==3 && (eşitMetin(1,"addr") || eşitMetin(1,"address")) && eşitMetin(2,"show")) { şov_ağ_Durum();return; }
        if (IP_adresi && eşitMetin(1,"route") && (öğe_BAĞ_DEĞ_SAY()==2 || öğe_BAĞ_DEĞ_SAY()==3&&eşitMetin(2,"show"))) { şov_yol();return; }
        if (eşitMetin(1,"set")) { küme_ADRES(2);return; }
        if (öğe_BAĞ_DEĞ_SAY()==2 && (eşitMetin(1,"up") || eşitMetin(1,"down"))) { Pano.ağ_Ayarlar(eşitMetin(1,"up")?1:2,0,0,0);şov_ağ_Durum();return; }
        if (IP_adresi && öğe_BAĞ_DEĞ_SAY()==6 && eşitMetin(1,"link") && eşitMetin(2,"set") && eşitMetin(3,"dev") && (eşitMetin(4,"sl0")||eşitMetin(4,"en0")) && (eşitMetin(5,"up") || eşitMetin(5,"down"))) { Pano.ağ_Ayarlar(eşitMetin(5,"up")?1:2,0,0,0);şov_ağ_Durum();return; }
        hata_değer("사용법: ip [addr show|route show|set ADRES 주소가림 ağ_geçidi_değer|link set dev sl0 up|down]");
    }
    static void şov_yol() {
        UçbirimGirdiÇıktısı.Yazma("Destination Netmask Gateway Interface\n");
        yazma_ADRES(Pano.ağ_Durum(0,0)&Pano.ağ_Durum(1,0));UçbirimGirdiÇıktısı.Karakterler(' ');yazma_ADRES(Pano.ağ_Durum(1,0));UçbirimGirdiÇıktısı.Yazma(Pano.ağ_Durum(20,0)!=0?" 0.0.0.0 en0\n":" 0.0.0.0 sl0\n");
        if (Pano.ağ_Durum(2,0)!=0) {UçbirimGirdiÇıktısı.Yazma("0.0.0.0 0.0.0.0 ");yazma_ADRES(Pano.ağ_Durum(2,0));UçbirimGirdiÇıktısı.Yazma(Pano.ağ_Durum(20,0)!=0?" en0\n":" sl0\n");}
    }
    static void şov_ağ() {
        UçbirimGirdiÇıktısı.Yazma("Proto Local Remote State Queued\n");
        for(int Dizin=0;Dizin<32;Dizin++) {
            int TÜR_alan=Pano.ağ_Durum(10,Dizin);if(TÜR_alan==0)continue;
            UçbirimGirdiÇıktısı.Yazma(TÜR_alan==1?"TCP ":"UDP ");yazma_ADRES(Pano.ağ_Durum(16,Dizin));UçbirimGirdiÇıktısı.Karakterler(':');UçbirimGirdiÇıktısı.sayı(Pano.ağ_Durum(11,Dizin));UçbirimGirdiÇıktısı.Karakterler(' ');
            yazma_ADRES(Pano.ağ_Durum(12,Dizin));UçbirimGirdiÇıktısı.Karakterler(':');UçbirimGirdiÇıktısı.sayı(Pano.ağ_Durum(13,Dizin));UçbirimGirdiÇıktısı.Karakterler(' ');
            int Durum_değer=Pano.ağ_Durum(14,Dizin);UçbirimGirdiÇıktısı.Yazma(TÜR_alan==2?"DATAGRAM":Durum_değer==1?"LISTEN":Durum_değer==2?"ESTABLISHED":Durum_değer==3?"CLOSE_WAIT":Durum_değer==4?"ERROR":"UNCONNECTED");
            UçbirimGirdiÇıktısı.Karakterler(' ');UçbirimGirdiÇıktısı.sayı(Pano.ağ_Durum(15,Dizin));UçbirimGirdiÇıktısı.Karakterler(10);
        }
        UçbirimGirdiÇıktısı.Yazma("TCP queue: bytes; UDP queue: datagrams. IPv4 endpoints.\n");
    }
    static boolean bekleme_durumu(int milisaniye) {
        int çalıştır=Pano.milisaniye();
        while(Pano.milisaniye()-çalıştır<milisaniye) {
            if(KabukGirdiÇıktısı.bilgi_teknolojisi_devralmak()!=0){int karakter_değer=Pano.seriOku();if(karakter_değer==3 || karakter_değer=='q' || karakter_değer=='Q' || karakter_değer==27 || karakter_değer==-4096)return false;}
            Pano.ÖDEME_CPU();
        }
        return true;
    }
    static void test_cevap() {
        int yinelemeSayısı=4, sınırDeğeri=1000, hedef=-1;
        for(int konum_dizini=1;konum_dizini<öğe_BAĞ_DEĞ_SAY();konum_dizini++) {
            if(eşitMetin(konum_dizini,"-c")){yinelemeSayısı=rakam_değer(++konum_dizini,100);if(yinelemeSayısı<1){hata_değer("ping: -c 1..100");return;}}
            else if(eşitMetin(konum_dizini,"-W")){sınırDeğeri=rakam_değer(++konum_dizini,10);if(sınırDeğeri<1){hata_değer("ping: -W 1..10 seconds");return;}sınırDeğeri*=1000;}
            else if(hedef<0)hedef=konum_dizini;else{hata_değer("사용법: ping [-c yinelemeSayısı] [-W saniye] IPv4");return;}
        }
        if(hedef<0 || !adresiOku(hedef)){hata_değer("ping: an IPv4 address is required (DNS is not configured)");return;}
        int ADRES=ADRES_değer, gönderimSayısı=0, GETİRİ_BAĞ_DEĞ_SAY=0, birikimliDeğer=0, altSınır=100000, üstSınır=0;
        UçbirimGirdiÇıktısı.Yazma("PING ");yazma_ADRES(ADRES);UçbirimGirdiÇıktısı.Yazma(" 32 ICMP bytes\n");
        boolean işlemeyiSürdür=true;
        for(int düzen_değer=1;düzen_değer<=yinelemeSayısı && işlemeyiSürdür;düzen_değer++) {
            int işlenenDeğer=Pano.göndermek_cevap(ADRES,düzen_değer);
            if(işlenenDeğer<0){hata(işlenenDeğer);break;}gönderimSayısı++;
            int çalıştır=Pano.milisaniye();
            while(Pano.yanıtıOku(0)==-11 && Pano.milisaniye()-çalıştır<sınırDeğeri)if(!bekleme_durumu(1)){işlemeyiSürdür=false;break;}
            if(!işlemeyiSürdür)break;
            if(Pano.yanıtıOku(0)==0){
                int zaman_değeri=Pano.yanıtıOku(1);GETİRİ_BAĞ_DEĞ_SAY++;birikimliDeğer+=zaman_değeri;if(zaman_değeri<altSınır)altSınır=zaman_değeri;if(zaman_değeri>üstSınır)üstSınır=zaman_değeri;
                UçbirimGirdiÇıktısı.Yazma("32 bytes from ");yazma_ADRES(ADRES);UçbirimGirdiÇıktısı.Yazma(" seq=");UçbirimGirdiÇıktısı.sayı(düzen_değer);UçbirimGirdiÇıktısı.Yazma(" ttl=");UçbirimGirdiÇıktısı.sayı(Pano.yanıtıOku(2));UçbirimGirdiÇıktısı.Yazma(" time=");UçbirimGirdiÇıktısı.sayı(zaman_değeri);UçbirimGirdiÇıktısı.Yazma(" ms\n");
            }else{UçbirimGirdiÇıktısı.Yazma("Request timeout seq=");UçbirimGirdiÇıktısı.sayı(düzen_değer);UçbirimGirdiÇıktısı.Karakterler(10);}
            if(düzen_değer<yinelemeSayısı)işlemeyiSürdür=bekleme_durumu(200);
        }
        UçbirimGirdiÇıktısı.sayı(gönderimSayısı);UçbirimGirdiÇıktısı.Yazma(" transmitted, ");UçbirimGirdiÇıktısı.sayı(GETİRİ_BAĞ_DEĞ_SAY);UçbirimGirdiÇıktısı.Yazma(" received, ");UçbirimGirdiÇıktısı.sayı(gönderimSayısı==0?100:(gönderimSayısı-GETİRİ_BAĞ_DEĞ_SAY)*100/gönderimSayısı);UçbirimGirdiÇıktısı.Yazma("% packet loss\n");
        if(GETİRİ_BAĞ_DEĞ_SAY>0){UçbirimGirdiÇıktısı.Yazma("rtt min/avg/max = ");UçbirimGirdiÇıktısı.sayı(altSınır);UçbirimGirdiÇıktısı.Karakterler('/');UçbirimGirdiÇıktısı.sayı(birikimliDeğer/GETİRİ_BAĞ_DEĞ_SAY);UçbirimGirdiÇıktısı.Karakterler('/');UçbirimGirdiÇıktısı.sayı(üstSınır);UçbirimGirdiÇıktısı.Yazma(" ms\n");}
        KomutYorumlayıcı.sonuç=işlemeyiSürdür?(GETİRİ_BAĞ_DEĞ_SAY==0?1:0):130;
    }
    static void şov_Etkinlik() { UçbirimGirdiÇıktısı.Yazma("up ");UçbirimGirdiÇıktısı.sayı(Pano.milisaniye()/1000);UçbirimGirdiÇıktısı.Yazma(" seconds\n"); }
    static void şov_Bellek() {
        sayıGirdisi("ARM RAM KiB (firmware): ",Pano.sorgu_Sistem(0,0));
        sayıGirdisi("Kernel image+BSS+stack KiB: ",Pano.sorgu_Sistem(1,0));
        int toplam_kapasite=Pano.sorgu_Sistem(2,0), kullanılanKapasite=Pano.sorgu_Sistem(3,0);
        UçbirimGirdiÇıktısı.Yazma("AOT heap KiB total/used/free: ");UçbirimGirdiÇıktısı.sayı(toplam_kapasite);UçbirimGirdiÇıktısı.Karakterler('/');UçbirimGirdiÇıktısı.sayı(kullanılanKapasite);UçbirimGirdiÇıktısı.Karakterler('/');UçbirimGirdiÇıktısı.sayı(toplam_kapasite-kullanılanKapasite);UçbirimGirdiÇıktısı.Karakterler(10);
        sayıGirdisi("Framebuffer KiB: ",Pano.sorgu_Sistem(4,0));
        sayıGirdisi("EL0 arena+session reserve KiB: ",Pano.sorgu_Sistem(5,0));
        int eşlenenDeğer=0;for(int Dizin=0;Dizin<4;Dizin++)eşlenenDeğer+=Pano.sorgu_Sistem(22,Dizin);
        sayıGirdisi("EL0 mapped KiB: ",eşlenenDeğer);
        UçbirimGirdiÇıktısı.Yazma("Heap is part of kernel BSS; reserved pools are not host free RAM.\n");
    }
    static void şov_Tasks() {
        UçbirimGirdiÇıktısı.Yazma("PID SLOT STATE MAPPED_KiB RUN_ms AGE_ms COMMAND\n");
        UçbirimGirdiÇıktısı.Yazma("1 - RUN - - ");UçbirimGirdiÇıktısı.sayı(Pano.milisaniye());UçbirimGirdiÇıktısı.Yazma(" kernel/shell\n");
        for(int Dizin=1;Dizin<3;Dizin++)if(Pano.Görev_Durum(Dizin)>0){UçbirimGirdiÇıktısı.sayı(Dizin+1);UçbirimGirdiÇıktısı.Yazma(" - READY 64 - - kernel-task\n");}
        for(int Dizin=0;Dizin<4;Dizin++){
            int Durum_değer=Pano.sorgu_Sistem(20,Dizin);if(Durum_değer==0)continue;
            UçbirimGirdiÇıktısı.sayı(Pano.sorgu_Sistem(21,Dizin));UçbirimGirdiÇıktısı.Karakterler(' ');UçbirimGirdiÇıktısı.sayı(Dizin);UçbirimGirdiÇıktısı.Yazma(Durum_değer==1?" RUN ":" SUSPENDED ");
            UçbirimGirdiÇıktısı.sayı(Pano.sorgu_Sistem(22,Dizin));UçbirimGirdiÇıktısı.Karakterler(' ');UçbirimGirdiÇıktısı.sayı(Pano.sorgu_Sistem(24,Dizin));UçbirimGirdiÇıktısı.Karakterler(' ');UçbirimGirdiÇıktısı.sayı(Pano.sorgu_Sistem(23,Dizin));UçbirimGirdiÇıktısı.Karakterler(' ');
            for(int konum_dizini=0;konum_dizini<288;konum_dizini++){int bayt_değer=Pano.sorgu_Sistem(25,Dizin+konum_dizini*4);if(bayt_değer==0)break;Pano.seriYaz(bayt_değer);}UçbirimGirdiÇıktısı.Karakterler(10);
        }
    }
    static void şov_Depolama() {
        int yuva_BAĞ_DEĞ_SAY=0, veri_BAĞ_DEĞ_SAY=0;
        for(int Dizin=0;Dizin<BellekDosyaları.Dosya_BAĞ_DEĞ_SAY;Dizin++)if(BellekDosyaları.adUzunluğu[Dizin]>0 || BellekDosyaları.Başvuru_BAĞ_DEĞ_SAY[Dizin]>0){yuva_BAĞ_DEĞ_SAY++;veri_BAĞ_DEĞ_SAY+=BellekDosyaları.süre_değer[Dizin];}
        UçbirimGirdiÇıktısı.Yazma("Filesystem Total Reserved Available Data Files Mount\nramfs ");UçbirimGirdiÇıktısı.sayı(BellekDosyaları.Dosya_BAĞ_DEĞ_SAY*16384);UçbirimGirdiÇıktısı.Karakterler(' ');UçbirimGirdiÇıktısı.sayı(yuva_BAĞ_DEĞ_SAY*16384);UçbirimGirdiÇıktısı.Karakterler(' ');UçbirimGirdiÇıktısı.sayı((BellekDosyaları.Dosya_BAĞ_DEĞ_SAY-yuva_BAĞ_DEĞ_SAY)*16384);UçbirimGirdiÇıktısı.Karakterler(' ');UçbirimGirdiÇıktısı.sayı(veri_BAĞ_DEĞ_SAY);UçbirimGirdiÇıktısı.Karakterler(' ');UçbirimGirdiÇıktısı.sayı(yuva_BAĞ_DEĞ_SAY);UçbirimGirdiÇıktısı.Karakterler('/');UçbirimGirdiÇıktısı.sayı(BellekDosyaları.Dosya_BAĞ_DEĞ_SAY);UçbirimGirdiÇıktısı.Yazma(" /\nBytes; each occupied slot reserves 16384 bytes. RAM only, not persistent disk.\n");
    }
    static void şov_Durum_bf9821b5() {
        int yinelemeSayısı=KabukGirdiÇıktısı.bilgi_teknolojisi_devralmak()!=0?0:1;
        if(öğe_BAĞ_DEĞ_SAY()>1){if(öğe_BAĞ_DEĞ_SAY()!=3 || !eşitMetin(1,"-n") || (yinelemeSayısı=rakam_değer(2,1000))<1){hata_değer("사용법: top [-n 1..1000]; q/Ctrl+C로 çıkış_program");return;}}
        for(int dizi_değer=0;yinelemeSayısı==0 || dizi_değer<yinelemeSayısı;dizi_değer++){
            if(KabukGirdiÇıktısı.bilgi_teknolojisi_devralmak()!=0 && yinelemeSayısı==0)UçbirimGirdiÇıktısı.Yazma("\u001b[2J\u001b[H");
            şov_Etkinlik();şov_Bellek();şov_Tasks();
            if(yinelemeSayısı!=0 && dizi_değer+1>=yinelemeSayısı)break;
            if(!bekleme_durumu(1000))break;
        }
    }
    static String Standart_Word(int Dizin) {
        if(Dizin==0)return "ipconfig";if(Dizin==1)return "ip";if(Dizin==2)return "ping";if(Dizin==3)return "route";if(Dizin==4)return "netstat";
        if(Dizin==5)return "ps";if(Dizin==6)return "top";if(Dizin==7)return "free";if(Dizin==8)return "df";if(Dizin==9)return "uptime";if(Dizin==10)return "poweroff";return "help";
    }
    static void yardım_göster() {
        UçbirimGirdiÇıktısı.Yazma("--- Network / system commands ---\n");
        for(int Dizin=0;Dizin<12;Dizin++){UçbirimGirdiÇıktısı.Yazma(Standart_Word(Dizin));UçbirimGirdiÇıktısı.Yazma(" / ");UçbirimGirdiÇıktısı.Yazma(SistemKomutları.Word_SMS(Dizin));UçbirimGirdiÇıktısı.Yazma(" : ");UçbirimGirdiÇıktısı.Yazma(SistemKomutları.Açıklama(Dizin));UçbirimGirdiÇıktısı.Karakterler(10);}
        UçbirimGirdiÇıktısı.Yazma("ipconfig set ADDRESS NETMASK GATEWAY | ip addr show | ip route show\n");
        UçbirimGirdiÇıktısı.Yazma("ip link set dev sl0 up|down | ping -c 4 -W 1 IPv4 | top -n 1\n");
        UçbirimGirdiÇıktısı.Yazma("ifconfig: ipconfig alias; ss: netstat alias. --network enables external QEMU SLIP.\n");
    }
    static boolean yürütmek_komut() {
        int komut=-1;
        for(int Dizin=0;Dizin<12;Dizin++)if(eşitMetin(0,Standart_Word(Dizin)) || eşitMetin(0,SistemKomutları.Word_SMS(Dizin)))komut=Dizin;
        if(eşitMetin(0,"ifconfig"))komut=0;if(eşitMetin(0,"ss"))komut=4;
        if(komut<0)return false;
        if(komut==11){if(eşitMetin(1,"net") || eşitMetin(1,"system"))yardım_göster();else if(eşitMetin(1,"ko") || eşitMetin(1,"input"))KomutYorumlayıcı.hangılYardımı();else KomutYorumlayıcı.yardım_göster();return true;}
        if(komut==0 || komut==1)ağ_komut(komut==1);
        else if(komut==2)test_cevap();
        else if(komut==6)şov_Durum_bf9821b5();
        else if(öğe_BAĞ_DEĞ_SAY()!=1){hata_değer("This command takes no arguments; help system");}
        else if(komut==3)şov_yol();else if(komut==4)şov_ağ();else if(komut==5)şov_Tasks();else if(komut==7)şov_Bellek();else if(komut==8)şov_Depolama();else if(komut==9)şov_Etkinlik();
        else if(komut==10)Pano.gücüKapat();
        return true;
    }
}
