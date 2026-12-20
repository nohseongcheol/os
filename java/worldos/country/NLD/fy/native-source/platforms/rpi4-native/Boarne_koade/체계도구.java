// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 실제 커널 상태를 읽는 IPv4·ICMP·작업·기억·RAM 저장소 관리 Kommando. */
public final class 체계도구 {
    static int 주소값;
    static boolean 같음(int 번호, String 말) { return 명령해석기.같음(번호, 말); }
    static int 개수() { return 명령해석기.토큰수; }
    static void 실패(String 안내) { 명령해석기.ôfrin=2; 단말.Skriuwe(안내); 단말.문자(10); }
    static void Flater(int Wearde) { 명령해석기.Flater(Wearde); }
    static void 수항목(String Namme, int Wearde) { 단말.Skriuwe(Namme); 단말.nûmer(Wearde); 단말.문자(10); }
    static int 숫자(int 번호, int 한도) {
        if (번호>=개수() || 명령해석기.lingtemaat[번호]==0) return -1;
        int Wearde=0;
        for (int 순번=0; 순번<명령해석기.lingtemaat[번호]; 순번++) {
            int Teken=명령해석기.토큰[명령해석기.시작점[번호]+순번]-'0';
            if (Teken<0 || Teken>9 || Wearde>(한도-Teken)/10) return -1;
            Wearde=Wearde*10+Teken;
        }
        return Wearde<=한도?Wearde:-1;
    }
    static boolean 주소읽기(int 번호) {
        if (번호>=개수()) return false;
        int Wearde=0, 덩이=0, 숫자수=0, 점수=0;
        for (int 순번=0; 순번<명령해석기.lingtemaat[번호]; 순번++) {
            int Teken=명령해석기.토큰[명령해석기.시작점[번호]+순번];
            if (Teken=='.') { if (숫자수==0 || ++점수>3) return false; Wearde=(Wearde<<8)|덩이; 덩이=숫자수=0; }
            else { if (Teken<'0' || Teken>'9' || ++숫자수>3) return false; 덩이=덩이*10+Teken-'0'; if(덩이>255)return false; }
        }
        if (점수!=3 || 숫자수==0) return false;
        주소값=(Wearde<<8)|덩이; return true;
    }
    static void 주소쓰기(int Wearde) {
        단말.nûmer((Wearde>>>24)&255); 단말.문자('.'); 단말.nûmer((Wearde>>>16)&255); 단말.문자('.');
        단말.nûmer((Wearde>>>8)&255); 단말.문자('.'); 단말.nûmer(Wearde&255);
    }
    static void 망보기() {
        단말.Skriuwe(보드.망상태(20,0)!=0?"en0: ":"sl0: "); 단말.Skriuwe(보드.망상태(3,0)!=0?"UP":"DOWN");
        단말.Skriuwe(보드.망상태(20,0)!=0?" IPv4 GENET mtu 1500":" IPv4 SLIP mtu 1500");
        단말.Skriuwe(보드.망상태(21,0)!=0?" LINK UP\n  inet ":" LINK DOWN\n  inet "); 주소쓰기(보드.망상태(0,0));
        단말.Skriuwe(" netmask "); 주소쓰기(보드.망상태(1,0)); 단말.Skriuwe(" gateway "); 주소쓰기(보드.망상태(2,0)); 단말.문자(10);
        단말.Skriuwe("  RX packets "); 단말.nûmer(보드.망상태(4,0)); 단말.Skriuwe(" bytes "); 단말.nûmer(보드.망상태(6,0));
        단말.Skriuwe(" TX packets "); 단말.nûmer(보드.망상태(5,0)); 단말.Skriuwe(" bytes "); 단말.nûmer(보드.망상태(7,0)); 단말.문자(10);
        수항목("  dropped ",보드.망상태(8,0));
    }
    static void 주소설정(int Start) {
        if (개수()!=Start+3 || !주소읽기(Start)) { 실패("사용법: ipconfig set Adres 주소가림 관문"); return; }
        int Adres=주소값;
        if(!주소읽기(Start+1)){실패("Invalid IPv4 netmask");return;} int 가림=주소값;
        if(!주소읽기(Start+2)){실패("Invalid IPv4 gateway");return;}
        int ôfrin=보드.망설정(0,Adres,가림,주소값);
        if(ôfrin<0) { Flater(ôfrin); if(ôfrin==-16)단말.Skriuwe("Close sockets and stop ftpd before changing address.\n"); }
        else { 단말.Skriuwe("IPv4 configuration applied (until reboot)\n"); 망보기(); }
    }
    static void 망명령(boolean 아이피) {
        if (개수()==1 || 개수()==2 && (같음(1,"show") || 같음(1,"addr") || 같음(1,"address") || 같음(1,"sl0") || 같음(1,"en0")) || 개수()==3 && (같음(1,"addr") || 같음(1,"address")) && 같음(2,"show")) { 망보기();return; }
        if (아이피 && 같음(1,"route") && (개수()==2 || 개수()==3&&같음(2,"show"))) { 경로보기();return; }
        if (같음(1,"set")) { 주소설정(2);return; }
        if (개수()==2 && (같음(1,"up") || 같음(1,"down"))) { 보드.망설정(같음(1,"up")?1:2,0,0,0);망보기();return; }
        if (아이피 && 개수()==6 && 같음(1,"link") && 같음(2,"set") && 같음(3,"dev") && (같음(4,"sl0")||같음(4,"en0")) && (같음(5,"up") || 같음(5,"down"))) { 보드.망설정(같음(5,"up")?1:2,0,0,0);망보기();return; }
        실패("사용법: ip [addr show|route show|set Adres 주소가림 관문|link set dev sl0 up|down]");
    }
    static void 경로보기() {
        단말.Skriuwe("Destination Netmask Gateway Interface\n");
        주소쓰기(보드.망상태(0,0)&보드.망상태(1,0));단말.문자(' ');주소쓰기(보드.망상태(1,0));단말.Skriuwe(보드.망상태(20,0)!=0?" 0.0.0.0 en0\n":" 0.0.0.0 sl0\n");
        if (보드.망상태(2,0)!=0) {단말.Skriuwe("0.0.0.0 0.0.0.0 ");주소쓰기(보드.망상태(2,0));단말.Skriuwe(보드.망상태(20,0)!=0?" en0\n":" sl0\n");}
    }
    static void 통신보기() {
        단말.Skriuwe("Proto Local Remote State Queued\n");
        for(int 번호=0;번호<32;번호++) {
            int 유형=보드.망상태(10,번호);if(유형==0)continue;
            단말.Skriuwe(유형==1?"TCP ":"UDP ");주소쓰기(보드.망상태(16,번호));단말.문자(':');단말.nûmer(보드.망상태(11,번호));단말.문자(' ');
            주소쓰기(보드.망상태(12,번호));단말.문자(':');단말.nûmer(보드.망상태(13,번호));단말.문자(' ');
            int 상태=보드.망상태(14,번호);단말.Skriuwe(유형==2?"DATAGRAM":상태==1?"LISTEN":상태==2?"ESTABLISHED":상태==3?"CLOSE_WAIT":상태==4?"ERROR":"UNCONNECTED");
            단말.문자(' ');단말.nûmer(보드.망상태(15,번호));단말.문자(10);
        }
        단말.Skriuwe("TCP queue: bytes; UDP queue: datagrams. IPv4 endpoints.\n");
    }
    static boolean 기다림(int millisekonde) {
        int Start=보드.millisekonde();
        while(보드.millisekonde()-Start<millisekonde) {
            if(셸입출력.대화가능()!=0){int Teken=보드.직렬읽기();if(Teken==3 || Teken=='q' || Teken=='Q' || Teken==27 || Teken==-4096)return false;}
            보드.양보();
        }
        return true;
    }
    static void 응답시험() {
        int 횟수=4, Limyt=1000, Doel=-1;
        for(int 자리=1;자리<개수();자리++) {
            if(같음(자리,"-c")){횟수=숫자(++자리,100);if(횟수<1){실패("ping: -c 1..100");return;}}
            else if(같음(자리,"-W")){Limyt=숫자(++자리,10);if(Limyt<1){실패("ping: -W 1..10 seconds");return;}Limyt*=1000;}
            else if(Doel<0)Doel=자리;else{실패("사용법: ping [-c 횟수] [-W sekonde] IPv4");return;}
        }
        if(Doel<0 || !주소읽기(Doel)){실패("ping: an IPv4 address is required (DNS is not configured)");return;}
        int Adres=주소값, 보낸수=0, 받은수=0, 누적=0, 최솟값=100000, 최댓값=0;
        단말.Skriuwe("PING ");주소쓰기(Adres);단말.Skriuwe(" 32 ICMP bytes\n");
        boolean 계속=true;
        for(int Oarder=1;Oarder<=횟수 && 계속;Oarder++) {
            int 처리값=보드.응답보내기(Adres,Oarder);
            if(처리값<0){Flater(처리값);break;}보낸수++;
            int Start=보드.millisekonde();
            while(보드.응답읽기(0)==-11 && 보드.millisekonde()-Start<Limyt)if(!기다림(1)){계속=false;break;}
            if(!계속)break;
            if(보드.응답읽기(0)==0){
                int tiid=보드.응답읽기(1);받은수++;누적+=tiid;if(tiid<최솟값)최솟값=tiid;if(tiid>최댓값)최댓값=tiid;
                단말.Skriuwe("32 bytes from ");주소쓰기(Adres);단말.Skriuwe(" seq=");단말.nûmer(Oarder);단말.Skriuwe(" ttl=");단말.nûmer(보드.응답읽기(2));단말.Skriuwe(" time=");단말.nûmer(tiid);단말.Skriuwe(" ms\n");
            }else{단말.Skriuwe("Request timeout seq=");단말.nûmer(Oarder);단말.문자(10);}
            if(Oarder<횟수)계속=기다림(200);
        }
        단말.nûmer(보낸수);단말.Skriuwe(" transmitted, ");단말.nûmer(받은수);단말.Skriuwe(" received, ");단말.nûmer(보낸수==0?100:(보낸수-받은수)*100/보낸수);단말.Skriuwe("% packet loss\n");
        if(받은수>0){단말.Skriuwe("rtt min/avg/max = ");단말.nûmer(최솟값);단말.문자('/');단말.nûmer(누적/받은수);단말.문자('/');단말.nûmer(최댓값);단말.Skriuwe(" ms\n");}
        명령해석기.ôfrin=계속?(받은수==0?1:0):130;
    }
    static void 가동보기() { 단말.Skriuwe("up ");단말.nûmer(보드.millisekonde()/1000);단말.Skriuwe(" seconds\n"); }
    static void 기억보기() {
        수항목("ARM RAM KiB (firmware): ",보드.체계조회(0,0));
        수항목("Kernel image+BSS+stack KiB: ",보드.체계조회(1,0));
        int 총량=보드.체계조회(2,0), 사용량=보드.체계조회(3,0);
        단말.Skriuwe("AOT heap KiB total/used/free: ");단말.nûmer(총량);단말.문자('/');단말.nûmer(사용량);단말.문자('/');단말.nûmer(총량-사용량);단말.문자(10);
        수항목("Framebuffer KiB: ",보드.체계조회(4,0));
        수항목("EL0 arena+session reserve KiB: ",보드.체계조회(5,0));
        int 매핑=0;for(int 번호=0;번호<4;번호++)매핑+=보드.체계조회(22,번호);
        수항목("EL0 mapped KiB: ",매핑);
        단말.Skriuwe("Heap is part of kernel BSS; reserved pools are not host free RAM.\n");
    }
    static void 작업보기() {
        단말.Skriuwe("PID SLOT STATE MAPPED_KiB RUN_ms AGE_ms COMMAND\n");
        단말.Skriuwe("1 - RUN - - ");단말.nûmer(보드.millisekonde());단말.Skriuwe(" kernel/shell\n");
        for(int 번호=1;번호<3;번호++)if(보드.작업상태(번호)>0){단말.nûmer(번호+1);단말.Skriuwe(" - READY 64 - - kernel-task\n");}
        for(int 번호=0;번호<4;번호++){
            int 상태=보드.체계조회(20,번호);if(상태==0)continue;
            단말.nûmer(보드.체계조회(21,번호));단말.문자(' ');단말.nûmer(번호);단말.Skriuwe(상태==1?" RUN ":" SUSPENDED ");
            단말.nûmer(보드.체계조회(22,번호));단말.문자(' ');단말.nûmer(보드.체계조회(24,번호));단말.문자(' ');단말.nûmer(보드.체계조회(23,번호));단말.문자(' ');
            for(int 자리=0;자리<288;자리++){int 바이트=보드.체계조회(25,번호+자리*4);if(바이트==0)break;보드.직렬쓰기(바이트);}단말.문자(10);
        }
    }
    static void 저장보기() {
        int 칸수=0, 자료수=0;
        for(int 번호=0;번호<기억파일.파일수;번호++)if(기억파일.이름길이[번호]>0 || 기억파일.참조수[번호]>0){칸수++;자료수+=기억파일.lingtemaat[번호];}
        단말.Skriuwe("Filesystem Total Reserved Available Data Files Mount\nramfs ");단말.nûmer(기억파일.파일수*16384);단말.문자(' ');단말.nûmer(칸수*16384);단말.문자(' ');단말.nûmer((기억파일.파일수-칸수)*16384);단말.문자(' ');단말.nûmer(자료수);단말.문자(' ');단말.nûmer(칸수);단말.문자('/');단말.nûmer(기억파일.파일수);단말.Skriuwe(" /\nBytes; each occupied slot reserves 16384 bytes. RAM only, not persistent disk.\n");
    }
    static void 현황보기() {
        int 횟수=셸입출력.대화가능()!=0?0:1;
        if(개수()>1){if(개수()!=3 || !같음(1,"-n") || (횟수=숫자(2,1000))<1){실패("사용법: top [-n 1..1000]; q/Ctrl+C로 끝내기");return;}}
        for(int 차례=0;횟수==0 || 차례<횟수;차례++){
            if(셸입출력.대화가능()!=0 && 횟수==0)단말.Skriuwe("\u001b[2J\u001b[H");
            가동보기();기억보기();작업보기();
            if(횟수!=0 && 차례+1>=횟수)break;
            if(!기다림(1000))break;
        }
    }
    static String 표준말(int 번호) {
        if(번호==0)return "ipconfig";if(번호==1)return "ip";if(번호==2)return "ping";if(번호==3)return "route";if(번호==4)return "netstat";
        if(번호==5)return "ps";if(번호==6)return "top";if(번호==7)return "free";if(번호==8)return "df";if(번호==9)return "uptime";if(번호==10)return "poweroff";return "help";
    }
    static void 도움말() {
        단말.Skriuwe("--- Network / system commands ---\n");
        for(int 번호=0;번호<12;번호++){단말.Skriuwe(표준말(번호));단말.Skriuwe(" / ");단말.Skriuwe(관리명령.말(번호));단말.Skriuwe(" : ");단말.Skriuwe(관리명령.Beskriuwing(번호));단말.문자(10);}
        단말.Skriuwe("ipconfig set ADDRESS NETMASK GATEWAY | ip addr show | ip route show\n");
        단말.Skriuwe("ip link set dev sl0 up|down | ping -c 4 -W 1 IPv4 | top -n 1\n");
        단말.Skriuwe("ifconfig: ipconfig alias; ss: netstat alias. --network enables external QEMU SLIP.\n");
    }
    static boolean 실행() {
        int Kommando=-1;
        for(int 번호=0;번호<12;번호++)if(같음(0,표준말(번호)) || 같음(0,관리명령.말(번호)))Kommando=번호;
        if(같음(0,"ifconfig"))Kommando=0;if(같음(0,"ss"))Kommando=4;
        if(Kommando<0)return false;
        if(Kommando==11){if(같음(1,"net") || 같음(1,"system"))도움말();else if(같음(1,"ko") || 같음(1,"input"))명령해석기.한글도움말();else 명령해석기.도움말();return true;}
        if(Kommando==0 || Kommando==1)망명령(Kommando==1);
        else if(Kommando==2)응답시험();
        else if(Kommando==6)현황보기();
        else if(개수()!=1){실패("This command takes no arguments; help system");}
        else if(Kommando==3)경로보기();else if(Kommando==4)통신보기();else if(Kommando==5)작업보기();else if(Kommando==7)기억보기();else if(Kommando==8)저장보기();else if(Kommando==9)가동보기();
        else if(Kommando==10)보드.전원끄기();
        return true;
    }
}
