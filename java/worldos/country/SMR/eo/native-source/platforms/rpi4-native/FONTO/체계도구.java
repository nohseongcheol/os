// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 실제 커널 상태를 읽는 IPv4·ICMP·작업·기억·RAM 저장소 관리 Komando. */
public final class 체계도구 {
    static int 주소값;
    static boolean 같음(int indekso, String 말) { return ŝelo.같음(indekso, 말); }
    static int 개수() { return ŝelo.토큰수; }
    static void malsukceso(String 안내) { ŝelo.rezulto=2; terminalo.Skribo(안내); terminalo.문자(10); }
    static void eraro(int Valoro) { ŝelo.eraro(Valoro); }
    static void 수항목(String Nomo, int Valoro) { terminalo.Skribo(Nomo); terminalo.nombro(Valoro); terminalo.문자(10); }
    static int 숫자(int indekso, int 한도) {
        if (indekso>=개수() || ŝelo.longo[indekso]==0) return -1;
        int Valoro=0;
        for (int 순번=0; 순번<ŝelo.longo[indekso]; 순번++) {
            int signo=ŝelo.토큰[ŝelo.시작점[indekso]+순번]-'0';
            if (signo<0 || signo>9 || Valoro>(한도-signo)/10) return -1;
            Valoro=Valoro*10+signo;
        }
        return Valoro<=한도?Valoro:-1;
    }
    static boolean 주소읽기(int indekso) {
        if (indekso>=개수()) return false;
        int Valoro=0, 덩이=0, 숫자수=0, 점수=0;
        for (int 순번=0; 순번<ŝelo.longo[indekso]; 순번++) {
            int signo=ŝelo.토큰[ŝelo.시작점[indekso]+순번];
            if (signo=='.') { if (숫자수==0 || ++점수>3) return false; Valoro=(Valoro<<8)|덩이; 덩이=숫자수=0; }
            else { if (signo<'0' || signo>'9' || ++숫자수>3) return false; 덩이=덩이*10+signo-'0'; if(덩이>255)return false; }
        }
        if (점수!=3 || 숫자수==0) return false;
        주소값=(Valoro<<8)|덩이; return true;
    }
    static void 주소쓰기(int Valoro) {
        terminalo.nombro((Valoro>>>24)&255); terminalo.문자('.'); terminalo.nombro((Valoro>>>16)&255); terminalo.문자('.');
        terminalo.nombro((Valoro>>>8)&255); terminalo.문자('.'); terminalo.nombro(Valoro&255);
    }
    static void 망보기() {
        terminalo.Skribo(보드.망상태(20,0)!=0?"en0: ":"sl0: "); terminalo.Skribo(보드.망상태(3,0)!=0?"UP":"DOWN");
        terminalo.Skribo(보드.망상태(20,0)!=0?" IPv4 GENET mtu 1500":" IPv4 SLIP mtu 1500");
        terminalo.Skribo(보드.망상태(21,0)!=0?" LINK UP\n  inet ":" LINK DOWN\n  inet "); 주소쓰기(보드.망상태(0,0));
        terminalo.Skribo(" netmask "); 주소쓰기(보드.망상태(1,0)); terminalo.Skribo(" gateway "); 주소쓰기(보드.망상태(2,0)); terminalo.문자(10);
        terminalo.Skribo("  RX packets "); terminalo.nombro(보드.망상태(4,0)); terminalo.Skribo(" bytes "); terminalo.nombro(보드.망상태(6,0));
        terminalo.Skribo(" TX packets "); terminalo.nombro(보드.망상태(5,0)); terminalo.Skribo(" bytes "); terminalo.nombro(보드.망상태(7,0)); terminalo.문자(10);
        수항목("  dropped ",보드.망상태(8,0));
    }
    static void 주소설정(int Ruli) {
        if (개수()!=Ruli+3 || !주소읽기(Ruli)) { malsukceso("사용법: ipconfig set adreso 주소가림 관문"); return; }
        int adreso=주소값;
        if(!주소읽기(Ruli+1)){malsukceso("Invalid IPv4 netmask");return;} int 가림=주소값;
        if(!주소읽기(Ruli+2)){malsukceso("Invalid IPv4 gateway");return;}
        int rezulto=보드.망설정(0,adreso,가림,주소값);
        if(rezulto<0) { eraro(rezulto); if(rezulto==-16)terminalo.Skribo("Close sockets and stop ftpd before changing address.\n"); }
        else { terminalo.Skribo("IPv4 configuration applied (until reboot)\n"); 망보기(); }
    }
    static void 망명령(boolean 아이피) {
        if (개수()==1 || 개수()==2 && (같음(1,"show") || 같음(1,"addr") || 같음(1,"address") || 같음(1,"sl0") || 같음(1,"en0")) || 개수()==3 && (같음(1,"addr") || 같음(1,"address")) && 같음(2,"show")) { 망보기();return; }
        if (아이피 && 같음(1,"route") && (개수()==2 || 개수()==3&&같음(2,"show"))) { 경로보기();return; }
        if (같음(1,"set")) { 주소설정(2);return; }
        if (개수()==2 && (같음(1,"up") || 같음(1,"down"))) { 보드.망설정(같음(1,"up")?1:2,0,0,0);망보기();return; }
        if (아이피 && 개수()==6 && 같음(1,"link") && 같음(2,"set") && 같음(3,"dev") && (같음(4,"sl0")||같음(4,"en0")) && (같음(5,"up") || 같음(5,"down"))) { 보드.망설정(같음(5,"up")?1:2,0,0,0);망보기();return; }
        malsukceso("사용법: ip [addr show|route show|set adreso 주소가림 관문|link set dev sl0 up|down]");
    }
    static void 경로보기() {
        terminalo.Skribo("Destination Netmask Gateway Interface\n");
        주소쓰기(보드.망상태(0,0)&보드.망상태(1,0));terminalo.문자(' ');주소쓰기(보드.망상태(1,0));terminalo.Skribo(보드.망상태(20,0)!=0?" 0.0.0.0 en0\n":" 0.0.0.0 sl0\n");
        if (보드.망상태(2,0)!=0) {terminalo.Skribo("0.0.0.0 0.0.0.0 ");주소쓰기(보드.망상태(2,0));terminalo.Skribo(보드.망상태(20,0)!=0?" en0\n":" sl0\n");}
    }
    static void 통신보기() {
        terminalo.Skribo("Proto Local Remote State Queued\n");
        for(int indekso=0;indekso<32;indekso++) {
            int 유형=보드.망상태(10,indekso);if(유형==0)continue;
            terminalo.Skribo(유형==1?"TCP ":"UDP ");주소쓰기(보드.망상태(16,indekso));terminalo.문자(':');terminalo.nombro(보드.망상태(11,indekso));terminalo.문자(' ');
            주소쓰기(보드.망상태(12,indekso));terminalo.문자(':');terminalo.nombro(보드.망상태(13,indekso));terminalo.문자(' ');
            int Stato=보드.망상태(14,indekso);terminalo.Skribo(유형==2?"DATAGRAM":Stato==1?"LISTEN":Stato==2?"ESTABLISHED":Stato==3?"CLOSE_WAIT":Stato==4?"ERROR":"UNCONNECTED");
            terminalo.문자(' ');terminalo.nombro(보드.망상태(15,indekso));terminalo.문자(10);
        }
        terminalo.Skribo("TCP queue: bytes; UDP queue: datagrams. IPv4 endpoints.\n");
    }
    static boolean 기다림(int milisekundo) {
        int Ruli=보드.milisekundo();
        while(보드.milisekundo()-Ruli<milisekundo) {
            if(셸입출력.대화가능()!=0){int signo=보드.직렬읽기();if(signo==3 || signo=='q' || signo=='Q' || signo==27 || signo==-4096)return false;}
            보드.양보();
        }
        return true;
    }
    static void 응답시험() {
        int 횟수=4, Limo=1000, Celo=-1;
        for(int 자리=1;자리<개수();자리++) {
            if(같음(자리,"-c")){횟수=숫자(++자리,100);if(횟수<1){malsukceso("ping: -c 1..100");return;}}
            else if(같음(자리,"-W")){Limo=숫자(++자리,10);if(Limo<1){malsukceso("ping: -W 1..10 seconds");return;}Limo*=1000;}
            else if(Celo<0)Celo=자리;else{malsukceso("사용법: ping [-c 횟수] [-W sekundo] IPv4");return;}
        }
        if(Celo<0 || !주소읽기(Celo)){malsukceso("ping: an IPv4 address is required (DNS is not configured)");return;}
        int adreso=주소값, 보낸수=0, 받은수=0, 누적=0, 최솟값=100000, 최댓값=0;
        terminalo.Skribo("PING ");주소쓰기(adreso);terminalo.Skribo(" 32 ICMP bytes\n");
        boolean Daŭrigi=true;
        for(int Ordigi=1;Ordigi<=횟수 && Daŭrigi;Ordigi++) {
            int 처리값=보드.응답보내기(adreso,Ordigi);
            if(처리값<0){eraro(처리값);break;}보낸수++;
            int Ruli=보드.milisekundo();
            while(보드.응답읽기(0)==-11 && 보드.milisekundo()-Ruli<Limo)if(!기다림(1)){Daŭrigi=false;break;}
            if(!Daŭrigi)break;
            if(보드.응답읽기(0)==0){
                int Horo=보드.응답읽기(1);받은수++;누적+=Horo;if(Horo<최솟값)최솟값=Horo;if(Horo>최댓값)최댓값=Horo;
                terminalo.Skribo("32 bytes from ");주소쓰기(adreso);terminalo.Skribo(" seq=");terminalo.nombro(Ordigi);terminalo.Skribo(" ttl=");terminalo.nombro(보드.응답읽기(2));terminalo.Skribo(" time=");terminalo.nombro(Horo);terminalo.Skribo(" ms\n");
            }else{terminalo.Skribo("Request timeout seq=");terminalo.nombro(Ordigi);terminalo.문자(10);}
            if(Ordigi<횟수)Daŭrigi=기다림(200);
        }
        terminalo.nombro(보낸수);terminalo.Skribo(" transmitted, ");terminalo.nombro(받은수);terminalo.Skribo(" received, ");terminalo.nombro(보낸수==0?100:(보낸수-받은수)*100/보낸수);terminalo.Skribo("% packet loss\n");
        if(받은수>0){terminalo.Skribo("rtt min/avg/max = ");terminalo.nombro(최솟값);terminalo.문자('/');terminalo.nombro(누적/받은수);terminalo.문자('/');terminalo.nombro(최댓값);terminalo.Skribo(" ms\n");}
        ŝelo.rezulto=Daŭrigi?(받은수==0?1:0):130;
    }
    static void 가동보기() { terminalo.Skribo("up ");terminalo.nombro(보드.milisekundo()/1000);terminalo.Skribo(" seconds\n"); }
    static void 기억보기() {
        수항목("ARM RAM KiB (firmware): ",보드.체계조회(0,0));
        수항목("Kernel image+BSS+stack KiB: ",보드.체계조회(1,0));
        int 총량=보드.체계조회(2,0), 사용량=보드.체계조회(3,0);
        terminalo.Skribo("AOT heap KiB total/used/free: ");terminalo.nombro(총량);terminalo.문자('/');terminalo.nombro(사용량);terminalo.문자('/');terminalo.nombro(총량-사용량);terminalo.문자(10);
        수항목("Framebuffer KiB: ",보드.체계조회(4,0));
        수항목("EL0 arena+session reserve KiB: ",보드.체계조회(5,0));
        int 매핑=0;for(int indekso=0;indekso<4;indekso++)매핑+=보드.체계조회(22,indekso);
        수항목("EL0 mapped KiB: ",매핑);
        terminalo.Skribo("Heap is part of kernel BSS; reserved pools are not host free RAM.\n");
    }
    static void 작업보기() {
        terminalo.Skribo("PID SLOT STATE MAPPED_KiB RUN_ms AGE_ms COMMAND\n");
        terminalo.Skribo("1 - RUN - - ");terminalo.nombro(보드.milisekundo());terminalo.Skribo(" kernel/shell\n");
        for(int indekso=1;indekso<3;indekso++)if(보드.작업상태(indekso)>0){terminalo.nombro(indekso+1);terminalo.Skribo(" - READY 64 - - kernel-task\n");}
        for(int indekso=0;indekso<4;indekso++){
            int Stato=보드.체계조회(20,indekso);if(Stato==0)continue;
            terminalo.nombro(보드.체계조회(21,indekso));terminalo.문자(' ');terminalo.nombro(indekso);terminalo.Skribo(Stato==1?" RUN ":" SUSPENDED ");
            terminalo.nombro(보드.체계조회(22,indekso));terminalo.문자(' ');terminalo.nombro(보드.체계조회(24,indekso));terminalo.문자(' ');terminalo.nombro(보드.체계조회(23,indekso));terminalo.문자(' ');
            for(int 자리=0;자리<288;자리++){int bitoko=보드.체계조회(25,indekso+자리*4);if(bitoko==0)break;보드.직렬쓰기(bitoko);}terminalo.문자(10);
        }
    }
    static void 저장보기() {
        int 칸수=0, 자료수=0;
        for(int indekso=0;indekso<기억파일.파일수;indekso++)if(기억파일.이름길이[indekso]>0 || 기억파일.참조수[indekso]>0){칸수++;자료수+=기억파일.longo[indekso];}
        terminalo.Skribo("Filesystem Total Reserved Available Data Files Mount\nramfs ");terminalo.nombro(기억파일.파일수*16384);terminalo.문자(' ');terminalo.nombro(칸수*16384);terminalo.문자(' ');terminalo.nombro((기억파일.파일수-칸수)*16384);terminalo.문자(' ');terminalo.nombro(자료수);terminalo.문자(' ');terminalo.nombro(칸수);terminalo.문자('/');terminalo.nombro(기억파일.파일수);terminalo.Skribo(" /\nBytes; each occupied slot reserves 16384 bytes. RAM only, not persistent disk.\n");
    }
    static void 현황보기() {
        int 횟수=셸입출력.대화가능()!=0?0:1;
        if(개수()>1){if(개수()!=3 || !같음(1,"-n") || (횟수=숫자(2,1000))<1){malsukceso("사용법: top [-n 1..1000]; q/Ctrl+C로 끝내기");return;}}
        for(int 차례=0;횟수==0 || 차례<횟수;차례++){
            if(셸입출력.대화가능()!=0 && 횟수==0)terminalo.Skribo("\u001b[2J\u001b[H");
            가동보기();기억보기();작업보기();
            if(횟수!=0 && 차례+1>=횟수)break;
            if(!기다림(1000))break;
        }
    }
    static String 표준말(int indekso) {
        if(indekso==0)return "ipconfig";if(indekso==1)return "ip";if(indekso==2)return "ping";if(indekso==3)return "route";if(indekso==4)return "netstat";
        if(indekso==5)return "ps";if(indekso==6)return "top";if(indekso==7)return "free";if(indekso==8)return "df";if(indekso==9)return "uptime";if(indekso==10)return "poweroff";return "help";
    }
    static void Helpo() {
        terminalo.Skribo("--- Network / system commands ---\n");
        for(int indekso=0;indekso<12;indekso++){terminalo.Skribo(표준말(indekso));terminalo.Skribo(" / ");terminalo.Skribo(관리명령.말(indekso));terminalo.Skribo(" : ");terminalo.Skribo(관리명령.Priskribo(indekso));terminalo.문자(10);}
        terminalo.Skribo("ipconfig set ADDRESS NETMASK GATEWAY | ip addr show | ip route show\n");
        terminalo.Skribo("ip link set dev sl0 up|down | ping -c 4 -W 1 IPv4 | top -n 1\n");
        terminalo.Skribo("ifconfig: ipconfig alias; ss: netstat alias. --network enables external QEMU SLIP.\n");
    }
    static boolean 실행() {
        int Komando=-1;
        for(int indekso=0;indekso<12;indekso++)if(같음(0,표준말(indekso)) || 같음(0,관리명령.말(indekso)))Komando=indekso;
        if(같음(0,"ifconfig"))Komando=0;if(같음(0,"ss"))Komando=4;
        if(Komando<0)return false;
        if(Komando==11){if(같음(1,"net") || 같음(1,"system"))Helpo();else if(같음(1,"ko") || 같음(1,"input"))ŝelo.한글도움말();else ŝelo.Helpo();return true;}
        if(Komando==0 || Komando==1)망명령(Komando==1);
        else if(Komando==2)응답시험();
        else if(Komando==6)현황보기();
        else if(개수()!=1){malsukceso("This command takes no arguments; help system");}
        else if(Komando==3)경로보기();else if(Komando==4)통신보기();else if(Komando==5)작업보기();else if(Komando==7)기억보기();else if(Komando==8)저장보기();else if(Komando==9)가동보기();
        else if(Komando==10)보드.전원끄기();
        return true;
    }
}
