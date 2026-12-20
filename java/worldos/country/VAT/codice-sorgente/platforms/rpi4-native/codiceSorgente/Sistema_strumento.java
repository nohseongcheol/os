// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** effettivo_dati kernel_VALORE 상태를 읽는 IPv4·ICMP·Attività·Memoria_VALORE·RAM radice_del_repository 관리 comando. */
public final class Sistema_strumento {
    static int e_mail_VALORE;
    static boolean testoDiUguaglianza(int INDICE, String Word_SMS) { return InterpreteComandi.testoDiUguaglianza(INDICE, Word_SMS); }
    static int articolo_CONTA_NUMERI() { return InterpreteComandi.token_CONTA_NUMERI; }
    static void errore_VALORE(String README_eb81d7d9) { InterpreteComandi.risultato=2; IngressoUscitaTerminale.Scrittura(README_eb81d7d9); IngressoUscitaTerminale.Caratteri(10); }
    static void errore(int VALORE) { InterpreteComandi.errore(VALORE); }
    static void numero_voce(String Nome, int VALORE) { IngressoUscitaTerminale.Scrittura(Nome); IngressoUscitaTerminale.numero(VALORE); IngressoUscitaTerminale.Caratteri(10); }
    static int cifra_VALORE(int INDICE, int limiteDiCapacità) {
        if (INDICE>=articolo_CONTA_NUMERI() || InterpreteComandi.durata_VALORE[INDICE]==0) return -1;
        int VALORE=0;
        for (int indiceOrdinale=0; indiceOrdinale<InterpreteComandi.durata_VALORE[INDICE]; indiceOrdinale++) {
            int carattere_VALORE=InterpreteComandi.token_VALORE[InterpreteComandi.puntoIniziale[INDICE]+indiceOrdinale]-'0';
            if (carattere_VALORE<0 || carattere_VALORE>9 || VALORE>(limiteDiCapacità-carattere_VALORE)/10) return -1;
            VALORE=VALORE*10+carattere_VALORE;
        }
        return VALORE<=limiteDiCapacità?VALORE:-1;
    }
    static boolean leggiIndirizzo(int INDICE) {
        if (INDICE>=articolo_CONTA_NUMERI()) return false;
        int VALORE=0, blocco_VALORE=0, cifra_CONTA_NUMERI=0, p_CONTA_NUMERI=0;
        for (int indiceOrdinale=0; indiceOrdinale<InterpreteComandi.durata_VALORE[INDICE]; indiceOrdinale++) {
            int carattere_VALORE=InterpreteComandi.token_VALORE[InterpreteComandi.puntoIniziale[INDICE]+indiceOrdinale];
            if (carattere_VALORE=='.') { if (cifra_CONTA_NUMERI==0 || ++p_CONTA_NUMERI>3) return false; VALORE=(VALORE<<8)|blocco_VALORE; blocco_VALORE=cifra_CONTA_NUMERI=0; }
            else { if (carattere_VALORE<'0' || carattere_VALORE>'9' || ++cifra_CONTA_NUMERI>3) return false; blocco_VALORE=blocco_VALORE*10+carattere_VALORE-'0'; if(blocco_VALORE>255)return false; }
        }
        if (p_CONTA_NUMERI!=3 || cifra_CONTA_NUMERI==0) return false;
        e_mail_VALORE=(VALORE<<8)|blocco_VALORE; return true;
    }
    static void scrivere_e_mail(int VALORE) {
        IngressoUscitaTerminale.numero((VALORE>>>24)&255); IngressoUscitaTerminale.Caratteri('.'); IngressoUscitaTerminale.numero((VALORE>>>16)&255); IngressoUscitaTerminale.Caratteri('.');
        IngressoUscitaTerminale.numero((VALORE>>>8)&255); IngressoUscitaTerminale.Caratteri('.'); IngressoUscitaTerminale.numero(VALORE&255);
    }
    static void mostrare_rete_stato() {
        IngressoUscitaTerminale.Scrittura(scheda.rete_stato(20,0)!=0?"en0: ":"sl0: "); IngressoUscitaTerminale.Scrittura(scheda.rete_stato(3,0)!=0?"UP":"DOWN");
        IngressoUscitaTerminale.Scrittura(scheda.rete_stato(20,0)!=0?" IPv4 GENET mtu 1500":" IPv4 SLIP mtu 1500");
        IngressoUscitaTerminale.Scrittura(scheda.rete_stato(21,0)!=0?" LINK UP\n  inet ":" LINK DOWN\n  inet "); scrivere_e_mail(scheda.rete_stato(0,0));
        IngressoUscitaTerminale.Scrittura(" netmask "); scrivere_e_mail(scheda.rete_stato(1,0)); IngressoUscitaTerminale.Scrittura(" gateway "); scrivere_e_mail(scheda.rete_stato(2,0)); IngressoUscitaTerminale.Caratteri(10);
        IngressoUscitaTerminale.Scrittura("  RX packets "); IngressoUscitaTerminale.numero(scheda.rete_stato(4,0)); IngressoUscitaTerminale.Scrittura(" bytes "); IngressoUscitaTerminale.numero(scheda.rete_stato(6,0));
        IngressoUscitaTerminale.Scrittura(" TX packets "); IngressoUscitaTerminale.numero(scheda.rete_stato(5,0)); IngressoUscitaTerminale.Scrittura(" bytes "); IngressoUscitaTerminale.numero(scheda.rete_stato(7,0)); IngressoUscitaTerminale.Caratteri(10);
        numero_voce("  dropped ",scheda.rete_stato(8,0));
    }
    static void set_e_mail(int avvia) {
        if (articolo_CONTA_NUMERI()!=avvia+3 || !leggiIndirizzo(avvia)) { errore_VALORE("사용법: ipconfig set e_mail 주소가림 gateway_VALORE"); return; }
        int e_mail=e_mail_VALORE;
        if(!leggiIndirizzo(avvia+1)){errore_VALORE("Invalid IPv4 netmask");return;} int maschera_VALORE=e_mail_VALORE;
        if(!leggiIndirizzo(avvia+2)){errore_VALORE("Invalid IPv4 gateway");return;}
        int risultato=scheda.rete_Impostazioni(0,e_mail,maschera_VALORE,e_mail_VALORE);
        if(risultato<0) { errore(risultato); if(risultato==-16)IngressoUscitaTerminale.Scrittura("Close sockets and stop ftpd before changing address.\n"); }
        else { IngressoUscitaTerminale.Scrittura("IPv4 configuration applied (until reboot)\n"); mostrare_rete_stato(); }
    }
    static void rete_comando(boolean indirizzo_IP) {
        if (articolo_CONTA_NUMERI()==1 || articolo_CONTA_NUMERI()==2 && (testoDiUguaglianza(1,"show") || testoDiUguaglianza(1,"addr") || testoDiUguaglianza(1,"address") || testoDiUguaglianza(1,"sl0") || testoDiUguaglianza(1,"en0")) || articolo_CONTA_NUMERI()==3 && (testoDiUguaglianza(1,"addr") || testoDiUguaglianza(1,"address")) && testoDiUguaglianza(2,"show")) { mostrare_rete_stato();return; }
        if (indirizzo_IP && testoDiUguaglianza(1,"route") && (articolo_CONTA_NUMERI()==2 || articolo_CONTA_NUMERI()==3&&testoDiUguaglianza(2,"show"))) { mostrare_percorso();return; }
        if (testoDiUguaglianza(1,"set")) { set_e_mail(2);return; }
        if (articolo_CONTA_NUMERI()==2 && (testoDiUguaglianza(1,"up") || testoDiUguaglianza(1,"down"))) { scheda.rete_Impostazioni(testoDiUguaglianza(1,"up")?1:2,0,0,0);mostrare_rete_stato();return; }
        if (indirizzo_IP && articolo_CONTA_NUMERI()==6 && testoDiUguaglianza(1,"link") && testoDiUguaglianza(2,"set") && testoDiUguaglianza(3,"dev") && (testoDiUguaglianza(4,"sl0")||testoDiUguaglianza(4,"en0")) && (testoDiUguaglianza(5,"up") || testoDiUguaglianza(5,"down"))) { scheda.rete_Impostazioni(testoDiUguaglianza(5,"up")?1:2,0,0,0);mostrare_rete_stato();return; }
        errore_VALORE("사용법: ip [addr show|route show|set e_mail 주소가림 gateway_VALORE|link set dev sl0 up|down]");
    }
    static void mostrare_percorso() {
        IngressoUscitaTerminale.Scrittura("Destination Netmask Gateway Interface\n");
        scrivere_e_mail(scheda.rete_stato(0,0)&scheda.rete_stato(1,0));IngressoUscitaTerminale.Caratteri(' ');scrivere_e_mail(scheda.rete_stato(1,0));IngressoUscitaTerminale.Scrittura(scheda.rete_stato(20,0)!=0?" 0.0.0.0 en0\n":" 0.0.0.0 sl0\n");
        if (scheda.rete_stato(2,0)!=0) {IngressoUscitaTerminale.Scrittura("0.0.0.0 0.0.0.0 ");scrivere_e_mail(scheda.rete_stato(2,0));IngressoUscitaTerminale.Scrittura(scheda.rete_stato(20,0)!=0?" en0\n":" sl0\n");}
    }
    static void mostrare_rete() {
        IngressoUscitaTerminale.Scrittura("Proto Local Remote State Queued\n");
        for(int INDICE=0;INDICE<32;INDICE++) {
            int TIPO_area=scheda.rete_stato(10,INDICE);if(TIPO_area==0)continue;
            IngressoUscitaTerminale.Scrittura(TIPO_area==1?"TCP ":"UDP ");scrivere_e_mail(scheda.rete_stato(16,INDICE));IngressoUscitaTerminale.Caratteri(':');IngressoUscitaTerminale.numero(scheda.rete_stato(11,INDICE));IngressoUscitaTerminale.Caratteri(' ');
            scrivere_e_mail(scheda.rete_stato(12,INDICE));IngressoUscitaTerminale.Caratteri(':');IngressoUscitaTerminale.numero(scheda.rete_stato(13,INDICE));IngressoUscitaTerminale.Caratteri(' ');
            int Stato_VALORE=scheda.rete_stato(14,INDICE);IngressoUscitaTerminale.Scrittura(TIPO_area==2?"DATAGRAM":Stato_VALORE==1?"LISTEN":Stato_VALORE==2?"ESTABLISHED":Stato_VALORE==3?"CLOSE_WAIT":Stato_VALORE==4?"ERROR":"UNCONNECTED");
            IngressoUscitaTerminale.Caratteri(' ');IngressoUscitaTerminale.numero(scheda.rete_stato(15,INDICE));IngressoUscitaTerminale.Caratteri(10);
        }
        IngressoUscitaTerminale.Scrittura("TCP queue: bytes; UDP queue: datagrams. IPv4 endpoints.\n");
    }
    static boolean stato_di_attesa(int millisecondo) {
        int avvia=scheda.millisecondo();
        while(scheda.millisecondo()-avvia<millisecondo) {
            if(IngressoUscitaShell.reparto_IT_interattivo()!=0){int carattere_VALORE=scheda.leggiDallaPortaSeriale();if(carattere_VALORE==3 || carattere_VALORE=='q' || carattere_VALORE=='Q' || carattere_VALORE==27 || carattere_VALORE==-4096)return false;}
            scheda.REND_CPU();
        }
        return true;
    }
    static void test_risposta() {
        int ripetizione_CONTA_NUMERI=4, valoreLimite=1000, target=-1;
        for(int funzione_INDICE=1;funzione_INDICE<articolo_CONTA_NUMERI();funzione_INDICE++) {
            if(testoDiUguaglianza(funzione_INDICE,"-c")){ripetizione_CONTA_NUMERI=cifra_VALORE(++funzione_INDICE,100);if(ripetizione_CONTA_NUMERI<1){errore_VALORE("ping: -c 1..100");return;}}
            else if(testoDiUguaglianza(funzione_INDICE,"-W")){valoreLimite=cifra_VALORE(++funzione_INDICE,10);if(valoreLimite<1){errore_VALORE("ping: -W 1..10 seconds");return;}valoreLimite*=1000;}
            else if(target<0)target=funzione_INDICE;else{errore_VALORE("사용법: ping [-c ripetizione_CONTA_NUMERI] [-W secondiDellOrologio] IPv4");return;}
        }
        if(target<0 || !leggiIndirizzo(target)){errore_VALORE("ping: an IPv4 address is required (DNS is not configured)");return;}
        int e_mail=e_mail_VALORE, quantitàInviata=0, RICEV_SCAD_CONTA_NUMERI=0, valoreAccumulato=0, limiteInferiore=100000, limiteSuperiore=0;
        IngressoUscitaTerminale.Scrittura("PING ");scrivere_e_mail(e_mail);IngressoUscitaTerminale.Scrittura(" 32 ICMP bytes\n");
        boolean continuaElaborazione=true;
        for(int ordine_VALORE=1;ordine_VALORE<=ripetizione_CONTA_NUMERI && continuaElaborazione;ordine_VALORE++) {
            int valoreElaborato=scheda.inviare_risposta(e_mail,ordine_VALORE);
            if(valoreElaborato<0){errore(valoreElaborato);break;}quantitàInviata++;
            int avvia=scheda.millisecondo();
            while(scheda.leggiRisposta(0)==-11 && scheda.millisecondo()-avvia<valoreLimite)if(!stato_di_attesa(1)){continuaElaborazione=false;break;}
            if(!continuaElaborazione)break;
            if(scheda.leggiRisposta(0)==0){
                int valore=scheda.leggiRisposta(1);RICEV_SCAD_CONTA_NUMERI++;valoreAccumulato+=valore;if(valore<limiteInferiore)limiteInferiore=valore;if(valore>limiteSuperiore)limiteSuperiore=valore;
                IngressoUscitaTerminale.Scrittura("32 bytes from ");scrivere_e_mail(e_mail);IngressoUscitaTerminale.Scrittura(" seq=");IngressoUscitaTerminale.numero(ordine_VALORE);IngressoUscitaTerminale.Scrittura(" ttl=");IngressoUscitaTerminale.numero(scheda.leggiRisposta(2));IngressoUscitaTerminale.Scrittura(" time=");IngressoUscitaTerminale.numero(valore);IngressoUscitaTerminale.Scrittura(" ms\n");
            }else{IngressoUscitaTerminale.Scrittura("Request timeout seq=");IngressoUscitaTerminale.numero(ordine_VALORE);IngressoUscitaTerminale.Caratteri(10);}
            if(ordine_VALORE<ripetizione_CONTA_NUMERI)continuaElaborazione=stato_di_attesa(200);
        }
        IngressoUscitaTerminale.numero(quantitàInviata);IngressoUscitaTerminale.Scrittura(" transmitted, ");IngressoUscitaTerminale.numero(RICEV_SCAD_CONTA_NUMERI);IngressoUscitaTerminale.Scrittura(" received, ");IngressoUscitaTerminale.numero(quantitàInviata==0?100:(quantitàInviata-RICEV_SCAD_CONTA_NUMERI)*100/quantitàInviata);IngressoUscitaTerminale.Scrittura("% packet loss\n");
        if(RICEV_SCAD_CONTA_NUMERI>0){IngressoUscitaTerminale.Scrittura("rtt min/avg/max = ");IngressoUscitaTerminale.numero(limiteInferiore);IngressoUscitaTerminale.Caratteri('/');IngressoUscitaTerminale.numero(valoreAccumulato/RICEV_SCAD_CONTA_NUMERI);IngressoUscitaTerminale.Caratteri('/');IngressoUscitaTerminale.numero(limiteSuperiore);IngressoUscitaTerminale.Scrittura(" ms\n");}
        InterpreteComandi.risultato=continuaElaborazione?(RICEV_SCAD_CONTA_NUMERI==0?1:0):130;
    }
    static void mostrare_Azioni() { IngressoUscitaTerminale.Scrittura("up ");IngressoUscitaTerminale.numero(scheda.millisecondo()/1000);IngressoUscitaTerminale.Scrittura(" seconds\n"); }
    static void mostrare_Memoria() {
        numero_voce("ARM RAM KiB (firmware): ",scheda.query_Sistema(0,0));
        numero_voce("Kernel image+BSS+stack KiB: ",scheda.query_Sistema(1,0));
        int totale_capacità=scheda.query_Sistema(2,0), capacitàUtilizzata=scheda.query_Sistema(3,0);
        IngressoUscitaTerminale.Scrittura("AOT heap KiB total/used/free: ");IngressoUscitaTerminale.numero(totale_capacità);IngressoUscitaTerminale.Caratteri('/');IngressoUscitaTerminale.numero(capacitàUtilizzata);IngressoUscitaTerminale.Caratteri('/');IngressoUscitaTerminale.numero(totale_capacità-capacitàUtilizzata);IngressoUscitaTerminale.Caratteri(10);
        numero_voce("Framebuffer KiB: ",scheda.query_Sistema(4,0));
        numero_voce("EL0 arena+session reserve KiB: ",scheda.query_Sistema(5,0));
        int valoreMappato=0;for(int INDICE=0;INDICE<4;INDICE++)valoreMappato+=scheda.query_Sistema(22,INDICE);
        numero_voce("EL0 mapped KiB: ",valoreMappato);
        IngressoUscitaTerminale.Scrittura("Heap is part of kernel BSS; reserved pools are not host free RAM.\n");
    }
    static void mostrare_Tasks() {
        IngressoUscitaTerminale.Scrittura("PID SLOT STATE MAPPED_KiB RUN_ms AGE_ms COMMAND\n");
        IngressoUscitaTerminale.Scrittura("1 - RUN - - ");IngressoUscitaTerminale.numero(scheda.millisecondo());IngressoUscitaTerminale.Scrittura(" kernel/shell\n");
        for(int INDICE=1;INDICE<3;INDICE++)if(scheda.task_Stato(INDICE)>0){IngressoUscitaTerminale.numero(INDICE+1);IngressoUscitaTerminale.Scrittura(" - READY 64 - - kernel-task\n");}
        for(int INDICE=0;INDICE<4;INDICE++){
            int Stato_VALORE=scheda.query_Sistema(20,INDICE);if(Stato_VALORE==0)continue;
            IngressoUscitaTerminale.numero(scheda.query_Sistema(21,INDICE));IngressoUscitaTerminale.Caratteri(' ');IngressoUscitaTerminale.numero(INDICE);IngressoUscitaTerminale.Scrittura(Stato_VALORE==1?" RUN ":" SUSPENDED ");
            IngressoUscitaTerminale.numero(scheda.query_Sistema(22,INDICE));IngressoUscitaTerminale.Caratteri(' ');IngressoUscitaTerminale.numero(scheda.query_Sistema(24,INDICE));IngressoUscitaTerminale.Caratteri(' ');IngressoUscitaTerminale.numero(scheda.query_Sistema(23,INDICE));IngressoUscitaTerminale.Caratteri(' ');
            for(int funzione_INDICE=0;funzione_INDICE<288;funzione_INDICE++){int byte_VALORE=scheda.query_Sistema(25,INDICE+funzione_INDICE*4);if(byte_VALORE==0)break;scheda.scrivere_seriale(byte_VALORE);}IngressoUscitaTerminale.Caratteri(10);
        }
    }
    static void mostrare_Memoria_deafe149() {
        int slot_CONTA_NUMERI=0, dati_CONTA_NUMERI=0;
        for(int INDICE=0;INDICE<FileMemoria.File_CONTA_NUMERI;INDICE++)if(FileMemoria.lunghezzaDelNome[INDICE]>0 || FileMemoria.fonti_CONTA_NUMERI[INDICE]>0){slot_CONTA_NUMERI++;dati_CONTA_NUMERI+=FileMemoria.durata_VALORE[INDICE];}
        IngressoUscitaTerminale.Scrittura("Filesystem Total Reserved Available Data Files Mount\nramfs ");IngressoUscitaTerminale.numero(FileMemoria.File_CONTA_NUMERI*16384);IngressoUscitaTerminale.Caratteri(' ');IngressoUscitaTerminale.numero(slot_CONTA_NUMERI*16384);IngressoUscitaTerminale.Caratteri(' ');IngressoUscitaTerminale.numero((FileMemoria.File_CONTA_NUMERI-slot_CONTA_NUMERI)*16384);IngressoUscitaTerminale.Caratteri(' ');IngressoUscitaTerminale.numero(dati_CONTA_NUMERI);IngressoUscitaTerminale.Caratteri(' ');IngressoUscitaTerminale.numero(slot_CONTA_NUMERI);IngressoUscitaTerminale.Caratteri('/');IngressoUscitaTerminale.numero(FileMemoria.File_CONTA_NUMERI);IngressoUscitaTerminale.Scrittura(" /\nBytes; each occupied slot reserves 16384 bytes. RAM only, not persistent disk.\n");
    }
    static void mostrare_stato() {
        int ripetizione_CONTA_NUMERI=IngressoUscitaShell.reparto_IT_interattivo()!=0?0:1;
        if(articolo_CONTA_NUMERI()>1){if(articolo_CONTA_NUMERI()!=3 || !testoDiUguaglianza(1,"-n") || (ripetizione_CONTA_NUMERI=cifra_VALORE(2,1000))<1){errore_VALORE("사용법: top [-n 1..1000]; q/Ctrl+C로 esci_app");return;}}
        for(int SEQUENZA_VALORE=0;ripetizione_CONTA_NUMERI==0 || SEQUENZA_VALORE<ripetizione_CONTA_NUMERI;SEQUENZA_VALORE++){
            if(IngressoUscitaShell.reparto_IT_interattivo()!=0 && ripetizione_CONTA_NUMERI==0)IngressoUscitaTerminale.Scrittura("\u001b[2J\u001b[H");
            mostrare_Azioni();mostrare_Memoria();mostrare_Tasks();
            if(ripetizione_CONTA_NUMERI!=0 && SEQUENZA_VALORE+1>=ripetizione_CONTA_NUMERI)break;
            if(!stato_di_attesa(1000))break;
        }
    }
    static String Standard_Word(int INDICE) {
        if(INDICE==0)return "ipconfig";if(INDICE==1)return "ip";if(INDICE==2)return "ping";if(INDICE==3)return "route";if(INDICE==4)return "netstat";
        if(INDICE==5)return "ps";if(INDICE==6)return "top";if(INDICE==7)return "free";if(INDICE==8)return "df";if(INDICE==9)return "uptime";if(INDICE==10)return "poweroff";return "help";
    }
    static void mostra_aiuto() {
        IngressoUscitaTerminale.Scrittura("--- Network / system commands ---\n");
        for(int INDICE=0;INDICE<12;INDICE++){IngressoUscitaTerminale.Scrittura(Standard_Word(INDICE));IngressoUscitaTerminale.Scrittura(" / ");IngressoUscitaTerminale.Scrittura(ComandiDiAmministrazione.Word_SMS(INDICE));IngressoUscitaTerminale.Scrittura(" : ");IngressoUscitaTerminale.Scrittura(ComandiDiAmministrazione.Descrizione(INDICE));IngressoUscitaTerminale.Caratteri(10);}
        IngressoUscitaTerminale.Scrittura("ipconfig set ADDRESS NETMASK GATEWAY | ip addr show | ip route show\n");
        IngressoUscitaTerminale.Scrittura("ip link set dev sl0 up|down | ping -c 4 -W 1 IPv4 | top -n 1\n");
        IngressoUscitaTerminale.Scrittura("ifconfig: ipconfig alias; ss: netstat alias. --network enables external QEMU SLIP.\n");
    }
    static boolean Esegui_comando() {
        int comando=-1;
        for(int INDICE=0;INDICE<12;INDICE++)if(testoDiUguaglianza(0,Standard_Word(INDICE)) || testoDiUguaglianza(0,ComandiDiAmministrazione.Word_SMS(INDICE)))comando=INDICE;
        if(testoDiUguaglianza(0,"ifconfig"))comando=0;if(testoDiUguaglianza(0,"ss"))comando=4;
        if(comando<0)return false;
        if(comando==11){if(testoDiUguaglianza(1,"net") || testoDiUguaglianza(1,"system"))mostra_aiuto();else if(testoDiUguaglianza(1,"ko") || testoDiUguaglianza(1,"input"))InterpreteComandi.guidaAllHangul();else InterpreteComandi.mostra_aiuto();return true;}
        if(comando==0 || comando==1)rete_comando(comando==1);
        else if(comando==2)test_risposta();
        else if(comando==6)mostrare_stato();
        else if(articolo_CONTA_NUMERI()!=1){errore_VALORE("This command takes no arguments; help system");}
        else if(comando==3)mostrare_percorso();else if(comando==4)mostrare_rete();else if(comando==5)mostrare_Tasks();else if(comando==7)mostrare_Memoria();else if(comando==8)mostrare_Memoria_deafe149();else if(comando==9)mostrare_Azioni();
        else if(comando==10)scheda.spegniAlimentazione();
        return true;
    }
}
