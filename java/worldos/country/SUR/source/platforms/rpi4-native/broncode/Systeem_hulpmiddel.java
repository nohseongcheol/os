// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** werkelijk_gegevens kernel_WAARDE 상태를 읽는 IPv4·ICMP·voerTaakUit·Geheugen_WAARDE·RAM opslagplaats_wortel 관리 opdracht. */
public final class Systeem_hulpmiddel {
    static int ADRES_WAARDE;
    static boolean gelijkeTekst(int INDEX, String Word_sms) { return Opdrachtvertolker.gelijkeTekst(INDEX, Word_sms); }
    static int item_AANTAL() { return Opdrachtvertolker.token_AANTAL; }
    static void fout_WAARDE(String LEESMIJ_eb81d7d9) { Opdrachtvertolker.resultaat=2; TerminalInEnUitvoer.Schrijven(LEESMIJ_eb81d7d9); TerminalInEnUitvoer.Tekens(10); }
    static void fout(int WAARDE) { Opdrachtvertolker.fout(WAARDE); }
    static void nummer_invoer(String Naam, int WAARDE) { TerminalInEnUitvoer.Schrijven(Naam); TerminalInEnUitvoer.nummer(WAARDE); TerminalInEnUitvoer.Tekens(10); }
    static int cijfer_WAARDE(int INDEX, int capaciteitslimiet) {
        if (INDEX>=item_AANTAL() || Opdrachtvertolker.tijdsduur_WAARDE[INDEX]==0) return -1;
        int WAARDE=0;
        for (int rangindex=0; rangindex<Opdrachtvertolker.tijdsduur_WAARDE[INDEX]; rangindex++) {
            int teken_WAARDE=Opdrachtvertolker.token_WAARDE[Opdrachtvertolker.vertrekpunt[INDEX]+rangindex]-'0';
            if (teken_WAARDE<0 || teken_WAARDE>9 || WAARDE>(capaciteitslimiet-teken_WAARDE)/10) return -1;
            WAARDE=WAARDE*10+teken_WAARDE;
        }
        return WAARDE<=capaciteitslimiet?WAARDE:-1;
    }
    static boolean leesAdres(int INDEX) {
        if (INDEX>=item_AANTAL()) return false;
        int WAARDE=0, chunk_WAARDE=0, cijfer_AANTAL=0, punt_AANTAL=0;
        for (int rangindex=0; rangindex<Opdrachtvertolker.tijdsduur_WAARDE[INDEX]; rangindex++) {
            int teken_WAARDE=Opdrachtvertolker.token_WAARDE[Opdrachtvertolker.vertrekpunt[INDEX]+rangindex];
            if (teken_WAARDE=='.') { if (cijfer_AANTAL==0 || ++punt_AANTAL>3) return false; WAARDE=(WAARDE<<8)|chunk_WAARDE; chunk_WAARDE=cijfer_AANTAL=0; }
            else { if (teken_WAARDE<'0' || teken_WAARDE>'9' || ++cijfer_AANTAL>3) return false; chunk_WAARDE=chunk_WAARDE*10+teken_WAARDE-'0'; if(chunk_WAARDE>255)return false; }
        }
        if (punt_AANTAL!=3 || cijfer_AANTAL==0) return false;
        ADRES_WAARDE=(WAARDE<<8)|chunk_WAARDE; return true;
    }
    static void schrijven_ADRES(int WAARDE) {
        TerminalInEnUitvoer.nummer((WAARDE>>>24)&255); TerminalInEnUitvoer.Tekens('.'); TerminalInEnUitvoer.nummer((WAARDE>>>16)&255); TerminalInEnUitvoer.Tekens('.');
        TerminalInEnUitvoer.nummer((WAARDE>>>8)&255); TerminalInEnUitvoer.Tekens('.'); TerminalInEnUitvoer.nummer(WAARDE&255);
    }
    static void weergeven_net_status() {
        TerminalInEnUitvoer.Schrijven(Bord.net_status(20,0)!=0?"en0: ":"sl0: "); TerminalInEnUitvoer.Schrijven(Bord.net_status(3,0)!=0?"UP":"DOWN");
        TerminalInEnUitvoer.Schrijven(Bord.net_status(20,0)!=0?" IPv4 GENET mtu 1500":" IPv4 SLIP mtu 1500");
        TerminalInEnUitvoer.Schrijven(Bord.net_status(21,0)!=0?" LINK UP\n  inet ":" LINK DOWN\n  inet "); schrijven_ADRES(Bord.net_status(0,0));
        TerminalInEnUitvoer.Schrijven(" netmask "); schrijven_ADRES(Bord.net_status(1,0)); TerminalInEnUitvoer.Schrijven(" gateway "); schrijven_ADRES(Bord.net_status(2,0)); TerminalInEnUitvoer.Tekens(10);
        TerminalInEnUitvoer.Schrijven("  RX packets "); TerminalInEnUitvoer.nummer(Bord.net_status(4,0)); TerminalInEnUitvoer.Schrijven(" bytes "); TerminalInEnUitvoer.nummer(Bord.net_status(6,0));
        TerminalInEnUitvoer.Schrijven(" TX packets "); TerminalInEnUitvoer.nummer(Bord.net_status(5,0)); TerminalInEnUitvoer.Schrijven(" bytes "); TerminalInEnUitvoer.nummer(Bord.net_status(7,0)); TerminalInEnUitvoer.Tekens(10);
        nummer_invoer("  dropped ",Bord.net_status(8,0));
    }
    static void set_ADRES(int starten) {
        if (item_AANTAL()!=starten+3 || !leesAdres(starten)) { fout_WAARDE("사용법: ipconfig set ADRES 주소가림 gateway_WAARDE"); return; }
        int ADRES=ADRES_WAARDE;
        if(!leesAdres(starten+1)){fout_WAARDE("Invalid IPv4 netmask");return;} int masker_WAARDE=ADRES_WAARDE;
        if(!leesAdres(starten+2)){fout_WAARDE("Invalid IPv4 gateway");return;}
        int resultaat=Bord.net_Instellingen(0,ADRES,masker_WAARDE,ADRES_WAARDE);
        if(resultaat<0) { fout(resultaat); if(resultaat==-16)TerminalInEnUitvoer.Schrijven("Close sockets and stop ftpd before changing address.\n"); }
        else { TerminalInEnUitvoer.Schrijven("IPv4 configuration applied (until reboot)\n"); weergeven_net_status(); }
    }
    static void net_opdracht(boolean IP_adres) {
        if (item_AANTAL()==1 || item_AANTAL()==2 && (gelijkeTekst(1,"show") || gelijkeTekst(1,"addr") || gelijkeTekst(1,"address") || gelijkeTekst(1,"sl0") || gelijkeTekst(1,"en0")) || item_AANTAL()==3 && (gelijkeTekst(1,"addr") || gelijkeTekst(1,"address")) && gelijkeTekst(2,"show")) { weergeven_net_status();return; }
        if (IP_adres && gelijkeTekst(1,"route") && (item_AANTAL()==2 || item_AANTAL()==3&&gelijkeTekst(2,"show"))) { weergeven_pad();return; }
        if (gelijkeTekst(1,"set")) { set_ADRES(2);return; }
        if (item_AANTAL()==2 && (gelijkeTekst(1,"up") || gelijkeTekst(1,"down"))) { Bord.net_Instellingen(gelijkeTekst(1,"up")?1:2,0,0,0);weergeven_net_status();return; }
        if (IP_adres && item_AANTAL()==6 && gelijkeTekst(1,"link") && gelijkeTekst(2,"set") && gelijkeTekst(3,"dev") && (gelijkeTekst(4,"sl0")||gelijkeTekst(4,"en0")) && (gelijkeTekst(5,"up") || gelijkeTekst(5,"down"))) { Bord.net_Instellingen(gelijkeTekst(5,"up")?1:2,0,0,0);weergeven_net_status();return; }
        fout_WAARDE("사용법: ip [addr show|route show|set ADRES 주소가림 gateway_WAARDE|link set dev sl0 up|down]");
    }
    static void weergeven_pad() {
        TerminalInEnUitvoer.Schrijven("Destination Netmask Gateway Interface\n");
        schrijven_ADRES(Bord.net_status(0,0)&Bord.net_status(1,0));TerminalInEnUitvoer.Tekens(' ');schrijven_ADRES(Bord.net_status(1,0));TerminalInEnUitvoer.Schrijven(Bord.net_status(20,0)!=0?" 0.0.0.0 en0\n":" 0.0.0.0 sl0\n");
        if (Bord.net_status(2,0)!=0) {TerminalInEnUitvoer.Schrijven("0.0.0.0 0.0.0.0 ");schrijven_ADRES(Bord.net_status(2,0));TerminalInEnUitvoer.Schrijven(Bord.net_status(20,0)!=0?" en0\n":" sl0\n");}
    }
    static void weergeven_net() {
        TerminalInEnUitvoer.Schrijven("Proto Local Remote State Queued\n");
        for(int INDEX=0;INDEX<32;INDEX++) {
            int TYPE_gebied=Bord.net_status(10,INDEX);if(TYPE_gebied==0)continue;
            TerminalInEnUitvoer.Schrijven(TYPE_gebied==1?"TCP ":"UDP ");schrijven_ADRES(Bord.net_status(16,INDEX));TerminalInEnUitvoer.Tekens(':');TerminalInEnUitvoer.nummer(Bord.net_status(11,INDEX));TerminalInEnUitvoer.Tekens(' ');
            schrijven_ADRES(Bord.net_status(12,INDEX));TerminalInEnUitvoer.Tekens(':');TerminalInEnUitvoer.nummer(Bord.net_status(13,INDEX));TerminalInEnUitvoer.Tekens(' ');
            int Status_WAARDE=Bord.net_status(14,INDEX);TerminalInEnUitvoer.Schrijven(TYPE_gebied==2?"DATAGRAM":Status_WAARDE==1?"LISTEN":Status_WAARDE==2?"ESTABLISHED":Status_WAARDE==3?"CLOSE_WAIT":Status_WAARDE==4?"ERROR":"UNCONNECTED");
            TerminalInEnUitvoer.Tekens(' ');TerminalInEnUitvoer.nummer(Bord.net_status(15,INDEX));TerminalInEnUitvoer.Tekens(10);
        }
        TerminalInEnUitvoer.Schrijven("TCP queue: bytes; UDP queue: datagrams. IPv4 endpoints.\n");
    }
    static boolean wachtstatus(int milliseconde) {
        int starten=Bord.milliseconde();
        while(Bord.milliseconde()-starten<milliseconde) {
            if(ShellInEnUitvoer.informatie_interactief()!=0){int teken_WAARDE=Bord.leesSerieel();if(teken_WAARDE==3 || teken_WAARDE=='q' || teken_WAARDE=='Q' || teken_WAARDE==27 || teken_WAARDE==-4096)return false;}
            Bord.RENDEMENT_CPU();
        }
        return true;
    }
    static void test_reactie() {
        int herhaling_AANTAL=4, limietwaarde=1000, doel=-1;
        for(int plaatsingsindex=1;plaatsingsindex<item_AANTAL();plaatsingsindex++) {
            if(gelijkeTekst(plaatsingsindex,"-c")){herhaling_AANTAL=cijfer_WAARDE(++plaatsingsindex,100);if(herhaling_AANTAL<1){fout_WAARDE("ping: -c 1..100");return;}}
            else if(gelijkeTekst(plaatsingsindex,"-W")){limietwaarde=cijfer_WAARDE(++plaatsingsindex,10);if(limietwaarde<1){fout_WAARDE("ping: -W 1..10 seconds");return;}limietwaarde*=1000;}
            else if(doel<0)doel=plaatsingsindex;else{fout_WAARDE("사용법: ping [-c herhaling_AANTAL] [-W seconde] IPv4");return;}
        }
        if(doel<0 || !leesAdres(doel)){fout_WAARDE("ping: an IPv4 address is required (DNS is not configured)");return;}
        int ADRES=ADRES_WAARDE, verzondenAantal=0, OPBRENGST_AANTAL=0, opgeteldeWaarde=0, ondergrens=100000, bovengrens=0;
        TerminalInEnUitvoer.Schrijven("PING ");schrijven_ADRES(ADRES);TerminalInEnUitvoer.Schrijven(" 32 ICMP bytes\n");
        boolean gaDoorMetVerwerking=true;
        for(int order_WAARDE=1;order_WAARDE<=herhaling_AANTAL && gaDoorMetVerwerking;order_WAARDE++) {
            int verwerkteWaarde=Bord.e_mailen_reactie(ADRES,order_WAARDE);
            if(verwerkteWaarde<0){fout(verwerkteWaarde);break;}verzondenAantal++;
            int starten=Bord.milliseconde();
            while(Bord.leesAntwoord(0)==-11 && Bord.milliseconde()-starten<limietwaarde)if(!wachtstatus(1)){gaDoorMetVerwerking=false;break;}
            if(!gaDoorMetVerwerking)break;
            if(Bord.leesAntwoord(0)==0){
                int TIJD_WAARDE=Bord.leesAntwoord(1);OPBRENGST_AANTAL++;opgeteldeWaarde+=TIJD_WAARDE;if(TIJD_WAARDE<ondergrens)ondergrens=TIJD_WAARDE;if(TIJD_WAARDE>bovengrens)bovengrens=TIJD_WAARDE;
                TerminalInEnUitvoer.Schrijven("32 bytes from ");schrijven_ADRES(ADRES);TerminalInEnUitvoer.Schrijven(" seq=");TerminalInEnUitvoer.nummer(order_WAARDE);TerminalInEnUitvoer.Schrijven(" ttl=");TerminalInEnUitvoer.nummer(Bord.leesAntwoord(2));TerminalInEnUitvoer.Schrijven(" time=");TerminalInEnUitvoer.nummer(TIJD_WAARDE);TerminalInEnUitvoer.Schrijven(" ms\n");
            }else{TerminalInEnUitvoer.Schrijven("Request timeout seq=");TerminalInEnUitvoer.nummer(order_WAARDE);TerminalInEnUitvoer.Tekens(10);}
            if(order_WAARDE<herhaling_AANTAL)gaDoorMetVerwerking=wachtstatus(200);
        }
        TerminalInEnUitvoer.nummer(verzondenAantal);TerminalInEnUitvoer.Schrijven(" transmitted, ");TerminalInEnUitvoer.nummer(OPBRENGST_AANTAL);TerminalInEnUitvoer.Schrijven(" received, ");TerminalInEnUitvoer.nummer(verzondenAantal==0?100:(verzondenAantal-OPBRENGST_AANTAL)*100/verzondenAantal);TerminalInEnUitvoer.Schrijven("% packet loss\n");
        if(OPBRENGST_AANTAL>0){TerminalInEnUitvoer.Schrijven("rtt min/avg/max = ");TerminalInEnUitvoer.nummer(ondergrens);TerminalInEnUitvoer.Tekens('/');TerminalInEnUitvoer.nummer(opgeteldeWaarde/OPBRENGST_AANTAL);TerminalInEnUitvoer.Tekens('/');TerminalInEnUitvoer.nummer(bovengrens);TerminalInEnUitvoer.Schrijven(" ms\n");}
        Opdrachtvertolker.resultaat=gaDoorMetVerwerking?(OPBRENGST_AANTAL==0?1:0):130;
    }
    static void weergeven_Activiteit() { TerminalInEnUitvoer.Schrijven("up ");TerminalInEnUitvoer.nummer(Bord.milliseconde()/1000);TerminalInEnUitvoer.Schrijven(" seconds\n"); }
    static void weergeven_Geheugen() {
        nummer_invoer("ARM RAM KiB (firmware): ",Bord.query_Systeem(0,0));
        nummer_invoer("Kernel image+BSS+stack KiB: ",Bord.query_Systeem(1,0));
        int totaal_capaciteit=Bord.query_Systeem(2,0), gebruikteCapaciteit=Bord.query_Systeem(3,0);
        TerminalInEnUitvoer.Schrijven("AOT heap KiB total/used/free: ");TerminalInEnUitvoer.nummer(totaal_capaciteit);TerminalInEnUitvoer.Tekens('/');TerminalInEnUitvoer.nummer(gebruikteCapaciteit);TerminalInEnUitvoer.Tekens('/');TerminalInEnUitvoer.nummer(totaal_capaciteit-gebruikteCapaciteit);TerminalInEnUitvoer.Tekens(10);
        nummer_invoer("Framebuffer KiB: ",Bord.query_Systeem(4,0));
        nummer_invoer("EL0 arena+session reserve KiB: ",Bord.query_Systeem(5,0));
        int gekoppeldeWaarde=0;for(int INDEX=0;INDEX<4;INDEX++)gekoppeldeWaarde+=Bord.query_Systeem(22,INDEX);
        nummer_invoer("EL0 mapped KiB: ",gekoppeldeWaarde);
        TerminalInEnUitvoer.Schrijven("Heap is part of kernel BSS; reserved pools are not host free RAM.\n");
    }
    static void weergeven_Tasks() {
        TerminalInEnUitvoer.Schrijven("PID SLOT STATE MAPPED_KiB RUN_ms AGE_ms COMMAND\n");
        TerminalInEnUitvoer.Schrijven("1 - RUN - - ");TerminalInEnUitvoer.nummer(Bord.milliseconde());TerminalInEnUitvoer.Schrijven(" kernel/shell\n");
        for(int INDEX=1;INDEX<3;INDEX++)if(Bord.taak_Status(INDEX)>0){TerminalInEnUitvoer.nummer(INDEX+1);TerminalInEnUitvoer.Schrijven(" - READY 64 - - kernel-task\n");}
        for(int INDEX=0;INDEX<4;INDEX++){
            int Status_WAARDE=Bord.query_Systeem(20,INDEX);if(Status_WAARDE==0)continue;
            TerminalInEnUitvoer.nummer(Bord.query_Systeem(21,INDEX));TerminalInEnUitvoer.Tekens(' ');TerminalInEnUitvoer.nummer(INDEX);TerminalInEnUitvoer.Schrijven(Status_WAARDE==1?" RUN ":" SUSPENDED ");
            TerminalInEnUitvoer.nummer(Bord.query_Systeem(22,INDEX));TerminalInEnUitvoer.Tekens(' ');TerminalInEnUitvoer.nummer(Bord.query_Systeem(24,INDEX));TerminalInEnUitvoer.Tekens(' ');TerminalInEnUitvoer.nummer(Bord.query_Systeem(23,INDEX));TerminalInEnUitvoer.Tekens(' ');
            for(int plaatsingsindex=0;plaatsingsindex<288;plaatsingsindex++){int byte_WAARDE=Bord.query_Systeem(25,INDEX+plaatsingsindex*4);if(byte_WAARDE==0)break;Bord.schrijfSerieel(byte_WAARDE);}TerminalInEnUitvoer.Tekens(10);
        }
    }
    static void weergeven_Opslag() {
        int sleuf_AANTAL=0, gegevens_AANTAL=0;
        for(int INDEX=0;INDEX<GeheugenBestanden.Bestand_AANTAL;INDEX++)if(GeheugenBestanden.lengteVanNaam[INDEX]>0 || GeheugenBestanden.verwijzen_AANTAL[INDEX]>0){sleuf_AANTAL++;gegevens_AANTAL+=GeheugenBestanden.tijdsduur_WAARDE[INDEX];}
        TerminalInEnUitvoer.Schrijven("Filesystem Total Reserved Available Data Files Mount\nramfs ");TerminalInEnUitvoer.nummer(GeheugenBestanden.Bestand_AANTAL*16384);TerminalInEnUitvoer.Tekens(' ');TerminalInEnUitvoer.nummer(sleuf_AANTAL*16384);TerminalInEnUitvoer.Tekens(' ');TerminalInEnUitvoer.nummer((GeheugenBestanden.Bestand_AANTAL-sleuf_AANTAL)*16384);TerminalInEnUitvoer.Tekens(' ');TerminalInEnUitvoer.nummer(gegevens_AANTAL);TerminalInEnUitvoer.Tekens(' ');TerminalInEnUitvoer.nummer(sleuf_AANTAL);TerminalInEnUitvoer.Tekens('/');TerminalInEnUitvoer.nummer(GeheugenBestanden.Bestand_AANTAL);TerminalInEnUitvoer.Schrijven(" /\nBytes; each occupied slot reserves 16384 bytes. RAM only, not persistent disk.\n");
    }
    static void weergeven_status() {
        int herhaling_AANTAL=ShellInEnUitvoer.informatie_interactief()!=0?0:1;
        if(item_AANTAL()>1){if(item_AANTAL()!=3 || !gelijkeTekst(1,"-n") || (herhaling_AANTAL=cijfer_WAARDE(2,1000))<1){fout_WAARDE("사용법: top [-n 1..1000]; q/Ctrl+C로 sluiten_app");return;}}
        for(int REEKS_WAARDE=0;herhaling_AANTAL==0 || REEKS_WAARDE<herhaling_AANTAL;REEKS_WAARDE++){
            if(ShellInEnUitvoer.informatie_interactief()!=0 && herhaling_AANTAL==0)TerminalInEnUitvoer.Schrijven("\u001b[2J\u001b[H");
            weergeven_Activiteit();weergeven_Geheugen();weergeven_Tasks();
            if(herhaling_AANTAL!=0 && REEKS_WAARDE+1>=herhaling_AANTAL)break;
            if(!wachtstatus(1000))break;
        }
    }
    static String Standard_Word(int INDEX) {
        if(INDEX==0)return "ipconfig";if(INDEX==1)return "ip";if(INDEX==2)return "ping";if(INDEX==3)return "route";if(INDEX==4)return "netstat";
        if(INDEX==5)return "ps";if(INDEX==6)return "top";if(INDEX==7)return "free";if(INDEX==8)return "df";if(INDEX==9)return "uptime";if(INDEX==10)return "poweroff";return "help";
    }
    static void hulp_tonen() {
        TerminalInEnUitvoer.Schrijven("--- Network / system commands ---\n");
        for(int INDEX=0;INDEX<12;INDEX++){TerminalInEnUitvoer.Schrijven(Standard_Word(INDEX));TerminalInEnUitvoer.Schrijven(" / ");TerminalInEnUitvoer.Schrijven(Systeemopdrachten.Word_sms(INDEX));TerminalInEnUitvoer.Schrijven(" : ");TerminalInEnUitvoer.Schrijven(Systeemopdrachten.Beschrijving(INDEX));TerminalInEnUitvoer.Tekens(10);}
        TerminalInEnUitvoer.Schrijven("ipconfig set ADDRESS NETMASK GATEWAY | ip addr show | ip route show\n");
        TerminalInEnUitvoer.Schrijven("ip link set dev sl0 up|down | ping -c 4 -W 1 IPv4 | top -n 1\n");
        TerminalInEnUitvoer.Schrijven("ifconfig: ipconfig alias; ss: netstat alias. --network enables external QEMU SLIP.\n");
    }
    static boolean Uitvoeren_opdracht() {
        int opdracht=-1;
        for(int INDEX=0;INDEX<12;INDEX++)if(gelijkeTekst(0,Standard_Word(INDEX)) || gelijkeTekst(0,Systeemopdrachten.Word_sms(INDEX)))opdracht=INDEX;
        if(gelijkeTekst(0,"ifconfig"))opdracht=0;if(gelijkeTekst(0,"ss"))opdracht=4;
        if(opdracht<0)return false;
        if(opdracht==11){if(gelijkeTekst(1,"net") || gelijkeTekst(1,"system"))hulp_tonen();else if(gelijkeTekst(1,"ko") || gelijkeTekst(1,"input"))Opdrachtvertolker.HangulHulp();else Opdrachtvertolker.hulp_tonen();return true;}
        if(opdracht==0 || opdracht==1)net_opdracht(opdracht==1);
        else if(opdracht==2)test_reactie();
        else if(opdracht==6)weergeven_status();
        else if(item_AANTAL()!=1){fout_WAARDE("This command takes no arguments; help system");}
        else if(opdracht==3)weergeven_pad();else if(opdracht==4)weergeven_net();else if(opdracht==5)weergeven_Tasks();else if(opdracht==7)weergeven_Geheugen();else if(opdracht==8)weergeven_Opslag();else if(opdracht==9)weergeven_Activiteit();
        else if(opdracht==10)Bord.schakelUit();
        return true;
    }
}
