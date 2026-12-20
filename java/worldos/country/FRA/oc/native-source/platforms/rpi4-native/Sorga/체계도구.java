// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 실제 커널 상태를 읽는 IPv4·ICMP·작업·기억·RAM 저장소 관리 Comanda. */
public final class 체계도구 {
    static int 주소값;
    static boolean 같음(int 번호, String 말) { return 명령해석기.같음(번호, 말); }
    static int 개수() { return 명령해석기.토큰수; }
    static void 실패(String 안내) { 명령해석기.resultat=2; 단말.Escritura(안내); 단말.문자(10); }
    static void ERROR(int Valor) { 명령해석기.ERROR(Valor); }
    static void 수항목(String Nom, int Valor) { 단말.Escritura(Nom); 단말.수(Valor); 단말.문자(10); }
    static int 숫자(int 번호, int 한도) {
        if (번호>=개수() || 명령해석기.longor[번호]==0) return -1;
        int Valor=0;
        for (int 순번=0; 순번<명령해석기.longor[번호]; 순번++) {
            int Caractèr=명령해석기.토큰[명령해석기.시작점[번호]+순번]-'0';
            if (Caractèr<0 || Caractèr>9 || Valor>(한도-Caractèr)/10) return -1;
            Valor=Valor*10+Caractèr;
        }
        return Valor<=한도?Valor:-1;
    }
    static boolean 주소읽기(int 번호) {
        if (번호>=개수()) return false;
        int Valor=0, bocin=0, 숫자수=0, 점수=0;
        for (int 순번=0; 순번<명령해석기.longor[번호]; 순번++) {
            int Caractèr=명령해석기.토큰[명령해석기.시작점[번호]+순번];
            if (Caractèr=='.') { if (숫자수==0 || ++점수>3) return false; Valor=(Valor<<8)|bocin; bocin=숫자수=0; }
            else { if (Caractèr<'0' || Caractèr>'9' || ++숫자수>3) return false; bocin=bocin*10+Caractèr-'0'; if(bocin>255)return false; }
        }
        if (점수!=3 || 숫자수==0) return false;
        주소값=(Valor<<8)|bocin; return true;
    }
    static void 주소쓰기(int Valor) {
        단말.수((Valor>>>24)&255); 단말.문자('.'); 단말.수((Valor>>>16)&255); 단말.문자('.');
        단말.수((Valor>>>8)&255); 단말.문자('.'); 단말.수(Valor&255);
    }
    static void 망보기() {
        단말.Escritura(보드.망상태(20,0)!=0?"en0: ":"sl0: "); 단말.Escritura(보드.망상태(3,0)!=0?"UP":"DOWN");
        단말.Escritura(보드.망상태(20,0)!=0?" IPv4 GENET mtu 1500":" IPv4 SLIP mtu 1500");
        단말.Escritura(보드.망상태(21,0)!=0?" LINK UP\n  inet ":" LINK DOWN\n  inet "); 주소쓰기(보드.망상태(0,0));
        단말.Escritura(" netmask "); 주소쓰기(보드.망상태(1,0)); 단말.Escritura(" gateway "); 주소쓰기(보드.망상태(2,0)); 단말.문자(10);
        단말.Escritura("  RX packets "); 단말.수(보드.망상태(4,0)); 단말.Escritura(" bytes "); 단말.수(보드.망상태(6,0));
        단말.Escritura(" TX packets "); 단말.수(보드.망상태(5,0)); 단말.Escritura(" bytes "); 단말.수(보드.망상태(7,0)); 단말.문자(10);
        수항목("  dropped ",보드.망상태(8,0));
    }
    static void 주소설정(int Executar_2) {
        if (개수()!=Executar_2+3 || !주소읽기(Executar_2)) { 실패("사용법: ipconfig set Adreça 주소가림 관문"); return; }
        int Adreça=주소값;
        if(!주소읽기(Executar_2+1)){실패("Invalid IPv4 netmask");return;} int 가림=주소값;
        if(!주소읽기(Executar_2+2)){실패("Invalid IPv4 gateway");return;}
        int resultat=보드.망설정(0,Adreça,가림,주소값);
        if(resultat<0) { ERROR(resultat); if(resultat==-16)단말.Escritura("Close sockets and stop ftpd before changing address.\n"); }
        else { 단말.Escritura("IPv4 configuration applied (until reboot)\n"); 망보기(); }
    }
    static void 망명령(boolean 아이피) {
        if (개수()==1 || 개수()==2 && (같음(1,"show") || 같음(1,"addr") || 같음(1,"address") || 같음(1,"sl0") || 같음(1,"en0")) || 개수()==3 && (같음(1,"addr") || 같음(1,"address")) && 같음(2,"show")) { 망보기();return; }
        if (아이피 && 같음(1,"route") && (개수()==2 || 개수()==3&&같음(2,"show"))) { 경로보기();return; }
        if (같음(1,"set")) { 주소설정(2);return; }
        if (개수()==2 && (같음(1,"up") || 같음(1,"down"))) { 보드.망설정(같음(1,"up")?1:2,0,0,0);망보기();return; }
        if (아이피 && 개수()==6 && 같음(1,"link") && 같음(2,"set") && 같음(3,"dev") && (같음(4,"sl0")||같음(4,"en0")) && (같음(5,"up") || 같음(5,"down"))) { 보드.망설정(같음(5,"up")?1:2,0,0,0);망보기();return; }
        실패("사용법: ip [addr show|route show|set Adreça 주소가림 관문|link set dev sl0 up|down]");
    }
    static void 경로보기() {
        단말.Escritura("Destination Netmask Gateway Interface\n");
        주소쓰기(보드.망상태(0,0)&보드.망상태(1,0));단말.문자(' ');주소쓰기(보드.망상태(1,0));단말.Escritura(보드.망상태(20,0)!=0?" 0.0.0.0 en0\n":" 0.0.0.0 sl0\n");
        if (보드.망상태(2,0)!=0) {단말.Escritura("0.0.0.0 0.0.0.0 ");주소쓰기(보드.망상태(2,0));단말.Escritura(보드.망상태(20,0)!=0?" en0\n":" sl0\n");}
    }
    static void 통신보기() {
        단말.Escritura("Proto Local Remote State Queued\n");
        for(int 번호=0;번호<32;번호++) {
            int 유형=보드.망상태(10,번호);if(유형==0)continue;
            단말.Escritura(유형==1?"TCP ":"UDP ");주소쓰기(보드.망상태(16,번호));단말.문자(':');단말.수(보드.망상태(11,번호));단말.문자(' ');
            주소쓰기(보드.망상태(12,번호));단말.문자(':');단말.수(보드.망상태(13,번호));단말.문자(' ');
            int Estat=보드.망상태(14,번호);단말.Escritura(유형==2?"DATAGRAM":Estat==1?"LISTEN":Estat==2?"ESTABLISHED":Estat==3?"CLOSE_WAIT":Estat==4?"ERROR":"UNCONNECTED");
            단말.문자(' ');단말.수(보드.망상태(15,번호));단말.문자(10);
        }
        단말.Escritura("TCP queue: bytes; UDP queue: datagrams. IPv4 endpoints.\n");
    }
    static boolean 기다림(int 밀리초) {
        int Executar_2=보드.밀리초();
        while(보드.밀리초()-Executar_2<밀리초) {
            if(셸입출력.대화가능()!=0){int Caractèr=보드.직렬읽기();if(Caractèr==3 || Caractèr=='q' || Caractèr=='Q' || Caractèr==27 || Caractèr==-4096)return false;}
            보드.양보();
        }
        return true;
    }
    static void 응답시험() {
        int 횟수=4, Limit=1000, Cibla=-1;
        for(int 자리=1;자리<개수();자리++) {
            if(같음(자리,"-c")){횟수=숫자(++자리,100);if(횟수<1){실패("ping: -c 1..100");return;}}
            else if(같음(자리,"-W")){Limit=숫자(++자리,10);if(Limit<1){실패("ping: -W 1..10 seconds");return;}Limit*=1000;}
            else if(Cibla<0)Cibla=자리;else{실패("사용법: ping [-c 횟수] [-W segondas] IPv4");return;}
        }
        if(Cibla<0 || !주소읽기(Cibla)){실패("ping: an IPv4 address is required (DNS is not configured)");return;}
        int Adreça=주소값, 보낸수=0, 받은수=0, 누적=0, 최솟값=100000, 최댓값=0;
        단말.Escritura("PING ");주소쓰기(Adreça);단말.Escritura(" 32 ICMP bytes\n");
        boolean Seguís=true;
        for(int Òrdre=1;Òrdre<=횟수 && Seguís;Òrdre++) {
            int 처리값=보드.응답보내기(Adreça,Òrdre);
            if(처리값<0){ERROR(처리값);break;}보낸수++;
            int Executar_2=보드.밀리초();
            while(보드.응답읽기(0)==-11 && 보드.밀리초()-Executar_2<Limit)if(!기다림(1)){Seguís=false;break;}
            if(!Seguís)break;
            if(보드.응답읽기(0)==0){
                int Ora=보드.응답읽기(1);받은수++;누적+=Ora;if(Ora<최솟값)최솟값=Ora;if(Ora>최댓값)최댓값=Ora;
                단말.Escritura("32 bytes from ");주소쓰기(Adreça);단말.Escritura(" seq=");단말.수(Òrdre);단말.Escritura(" ttl=");단말.수(보드.응답읽기(2));단말.Escritura(" time=");단말.수(Ora);단말.Escritura(" ms\n");
            }else{단말.Escritura("Request timeout seq=");단말.수(Òrdre);단말.문자(10);}
            if(Òrdre<횟수)Seguís=기다림(200);
        }
        단말.수(보낸수);단말.Escritura(" transmitted, ");단말.수(받은수);단말.Escritura(" received, ");단말.수(보낸수==0?100:(보낸수-받은수)*100/보낸수);단말.Escritura("% packet loss\n");
        if(받은수>0){단말.Escritura("rtt min/avg/max = ");단말.수(최솟값);단말.문자('/');단말.수(누적/받은수);단말.문자('/');단말.수(최댓값);단말.Escritura(" ms\n");}
        명령해석기.resultat=Seguís?(받은수==0?1:0):130;
    }
    static void 가동보기() { 단말.Escritura("up ");단말.수(보드.밀리초()/1000);단말.Escritura(" seconds\n"); }
    static void 기억보기() {
        수항목("ARM RAM KiB (firmware): ",보드.체계조회(0,0));
        수항목("Kernel image+BSS+stack KiB: ",보드.체계조회(1,0));
        int 총량=보드.체계조회(2,0), 사용량=보드.체계조회(3,0);
        단말.Escritura("AOT heap KiB total/used/free: ");단말.수(총량);단말.문자('/');단말.수(사용량);단말.문자('/');단말.수(총량-사용량);단말.문자(10);
        수항목("Framebuffer KiB: ",보드.체계조회(4,0));
        수항목("EL0 arena+session reserve KiB: ",보드.체계조회(5,0));
        int 매핑=0;for(int 번호=0;번호<4;번호++)매핑+=보드.체계조회(22,번호);
        수항목("EL0 mapped KiB: ",매핑);
        단말.Escritura("Heap is part of kernel BSS; reserved pools are not host free RAM.\n");
    }
    static void 작업보기() {
        단말.Escritura("PID SLOT STATE MAPPED_KiB RUN_ms AGE_ms COMMAND\n");
        단말.Escritura("1 - RUN - - ");단말.수(보드.밀리초());단말.Escritura(" kernel/shell\n");
        for(int 번호=1;번호<3;번호++)if(보드.작업상태(번호)>0){단말.수(번호+1);단말.Escritura(" - READY 64 - - kernel-task\n");}
        for(int 번호=0;번호<4;번호++){
            int Estat=보드.체계조회(20,번호);if(Estat==0)continue;
            단말.수(보드.체계조회(21,번호));단말.문자(' ');단말.수(번호);단말.Escritura(Estat==1?" RUN ":" SUSPENDED ");
            단말.수(보드.체계조회(22,번호));단말.문자(' ');단말.수(보드.체계조회(24,번호));단말.문자(' ');단말.수(보드.체계조회(23,번호));단말.문자(' ');
            for(int 자리=0;자리<288;자리++){int octets=보드.체계조회(25,번호+자리*4);if(octets==0)break;보드.직렬쓰기(octets);}단말.문자(10);
        }
    }
    static void 저장보기() {
        int 칸수=0, 자료수=0;
        for(int 번호=0;번호<기억파일.파일수;번호++)if(기억파일.이름길이[번호]>0 || 기억파일.참조수[번호]>0){칸수++;자료수+=기억파일.longor[번호];}
        단말.Escritura("Filesystem Total Reserved Available Data Files Mount\nramfs ");단말.수(기억파일.파일수*16384);단말.문자(' ');단말.수(칸수*16384);단말.문자(' ');단말.수((기억파일.파일수-칸수)*16384);단말.문자(' ');단말.수(자료수);단말.문자(' ');단말.수(칸수);단말.문자('/');단말.수(기억파일.파일수);단말.Escritura(" /\nBytes; each occupied slot reserves 16384 bytes. RAM only, not persistent disk.\n");
    }
    static void 현황보기() {
        int 횟수=셸입출력.대화가능()!=0?0:1;
        if(개수()>1){if(개수()!=3 || !같음(1,"-n") || (횟수=숫자(2,1000))<1){실패("사용법: top [-n 1..1000]; q/Ctrl+C로 끝내기");return;}}
        for(int 차례=0;횟수==0 || 차례<횟수;차례++){
            if(셸입출력.대화가능()!=0 && 횟수==0)단말.Escritura("\u001b[2J\u001b[H");
            가동보기();기억보기();작업보기();
            if(횟수!=0 && 차례+1>=횟수)break;
            if(!기다림(1000))break;
        }
    }
    static String 표준말(int 번호) {
        if(번호==0)return "ipconfig";if(번호==1)return "ip";if(번호==2)return "ping";if(번호==3)return "route";if(번호==4)return "netstat";
        if(번호==5)return "ps";if(번호==6)return "top";if(번호==7)return "free";if(번호==8)return "df";if(번호==9)return "uptime";if(번호==10)return "poweroff";return "help";
    }
    static void Ajudatz() {
        단말.Escritura("--- Network / system commands ---\n");
        for(int 번호=0;번호<12;번호++){단말.Escritura(표준말(번호));단말.Escritura(" / ");단말.Escritura(관리명령.말(번호));단말.Escritura(" : ");단말.Escritura(관리명령.Descripcion(번호));단말.문자(10);}
        단말.Escritura("ipconfig set ADDRESS NETMASK GATEWAY | ip addr show | ip route show\n");
        단말.Escritura("ip link set dev sl0 up|down | ping -c 4 -W 1 IPv4 | top -n 1\n");
        단말.Escritura("ifconfig: ipconfig alias; ss: netstat alias. --network enables external QEMU SLIP.\n");
    }
    static boolean 실행() {
        int Comanda=-1;
        for(int 번호=0;번호<12;번호++)if(같음(0,표준말(번호)) || 같음(0,관리명령.말(번호)))Comanda=번호;
        if(같음(0,"ifconfig"))Comanda=0;if(같음(0,"ss"))Comanda=4;
        if(Comanda<0)return false;
        if(Comanda==11){if(같음(1,"net") || 같음(1,"system"))Ajudatz();else if(같음(1,"ko") || 같음(1,"input"))명령해석기.한글도움말();else 명령해석기.Ajudatz();return true;}
        if(Comanda==0 || Comanda==1)망명령(Comanda==1);
        else if(Comanda==2)응답시험();
        else if(Comanda==6)현황보기();
        else if(개수()!=1){실패("This command takes no arguments; help system");}
        else if(Comanda==3)경로보기();else if(Comanda==4)통신보기();else if(Comanda==5)작업보기();else if(Comanda==7)기억보기();else if(Comanda==8)저장보기();else if(Comanda==9)가동보기();
        else if(Comanda==10)보드.전원끄기();
        return true;
    }
}
