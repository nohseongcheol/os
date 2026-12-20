// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 실제 커널 상태를 읽는 IPv4·ICMP·작업·기억·RAM 저장소 관리 명령. */
public final class 체계도구 {
    static int 주소값;
    static boolean 같음(int 번호, String 말) { return 명령해석기.같음(번호, 말); }
    static int 개수() { return 명령해석기.토큰수; }
    static void 실패(String 안내) { 명령해석기.wuslědk=2; 단말.쓰기(안내); 단말.문자(10); }
    static void Zmólka(int Gódnota) { 명령해석기.Zmólka(Gódnota); }
    static void 수항목(String mě, int Gódnota) { 단말.쓰기(mě); 단말.numer(Gódnota); 단말.문자(10); }
    static int 숫자(int 번호, int 한도) {
        if (번호>=개수() || 명령해석기.dłujkosć[번호]==0) return -1;
        int Gódnota=0;
        for (int 순번=0; 순번<명령해석기.dłujkosć[번호]; 순번++) {
            int Znamuško=명령해석기.토큰[명령해석기.시작점[번호]+순번]-'0';
            if (Znamuško<0 || Znamuško>9 || Gódnota>(한도-Znamuško)/10) return -1;
            Gódnota=Gódnota*10+Znamuško;
        }
        return Gódnota<=한도?Gódnota:-1;
    }
    static boolean 주소읽기(int 번호) {
        if (번호>=개수()) return false;
        int Gódnota=0, 덩이=0, 숫자수=0, 점수=0;
        for (int 순번=0; 순번<명령해석기.dłujkosć[번호]; 순번++) {
            int Znamuško=명령해석기.토큰[명령해석기.시작점[번호]+순번];
            if (Znamuško=='.') { if (숫자수==0 || ++점수>3) return false; Gódnota=(Gódnota<<8)|덩이; 덩이=숫자수=0; }
            else { if (Znamuško<'0' || Znamuško>'9' || ++숫자수>3) return false; 덩이=덩이*10+Znamuško-'0'; if(덩이>255)return false; }
        }
        if (점수!=3 || 숫자수==0) return false;
        주소값=(Gódnota<<8)|덩이; return true;
    }
    static void 주소쓰기(int Gódnota) {
        단말.numer((Gódnota>>>24)&255); 단말.문자('.'); 단말.numer((Gódnota>>>16)&255); 단말.문자('.');
        단말.numer((Gódnota>>>8)&255); 단말.문자('.'); 단말.numer(Gódnota&255);
    }
    static void 망보기() {
        단말.쓰기(보드.망상태(20,0)!=0?"en0: ":"sl0: "); 단말.쓰기(보드.망상태(3,0)!=0?"UP":"DOWN");
        단말.쓰기(보드.망상태(20,0)!=0?" IPv4 GENET mtu 1500":" IPv4 SLIP mtu 1500");
        단말.쓰기(보드.망상태(21,0)!=0?" LINK UP\n  inet ":" LINK DOWN\n  inet "); 주소쓰기(보드.망상태(0,0));
        단말.쓰기(" netmask "); 주소쓰기(보드.망상태(1,0)); 단말.쓰기(" gateway "); 주소쓰기(보드.망상태(2,0)); 단말.문자(10);
        단말.쓰기("  RX packets "); 단말.numer(보드.망상태(4,0)); 단말.쓰기(" bytes "); 단말.numer(보드.망상태(6,0));
        단말.쓰기(" TX packets "); 단말.numer(보드.망상태(5,0)); 단말.쓰기(" bytes "); 단말.numer(보드.망상태(7,0)); 단말.문자(10);
        수항목("  dropped ",보드.망상태(8,0));
    }
    static void 주소설정(int 시작) {
        if (개수()!=시작+3 || !주소읽기(시작)) { 실패("사용법: ipconfig set Adresa 주소가림 관문"); return; }
        int Adresa=주소값;
        if(!주소읽기(시작+1)){실패("Invalid IPv4 netmask");return;} int 가림=주소값;
        if(!주소읽기(시작+2)){실패("Invalid IPv4 gateway");return;}
        int wuslědk=보드.망설정(0,Adresa,가림,주소값);
        if(wuslědk<0) { Zmólka(wuslědk); if(wuslědk==-16)단말.쓰기("Close sockets and stop ftpd before changing address.\n"); }
        else { 단말.쓰기("IPv4 configuration applied (until reboot)\n"); 망보기(); }
    }
    static void 망명령(boolean 아이피) {
        if (개수()==1 || 개수()==2 && (같음(1,"show") || 같음(1,"addr") || 같음(1,"address") || 같음(1,"sl0") || 같음(1,"en0")) || 개수()==3 && (같음(1,"addr") || 같음(1,"address")) && 같음(2,"show")) { 망보기();return; }
        if (아이피 && 같음(1,"route") && (개수()==2 || 개수()==3&&같음(2,"show"))) { 경로보기();return; }
        if (같음(1,"set")) { 주소설정(2);return; }
        if (개수()==2 && (같음(1,"up") || 같음(1,"down"))) { 보드.망설정(같음(1,"up")?1:2,0,0,0);망보기();return; }
        if (아이피 && 개수()==6 && 같음(1,"link") && 같음(2,"set") && 같음(3,"dev") && (같음(4,"sl0")||같음(4,"en0")) && (같음(5,"up") || 같음(5,"down"))) { 보드.망설정(같음(5,"up")?1:2,0,0,0);망보기();return; }
        실패("사용법: ip [addr show|route show|set Adresa 주소가림 관문|link set dev sl0 up|down]");
    }
    static void 경로보기() {
        단말.쓰기("Destination Netmask Gateway Interface\n");
        주소쓰기(보드.망상태(0,0)&보드.망상태(1,0));단말.문자(' ');주소쓰기(보드.망상태(1,0));단말.쓰기(보드.망상태(20,0)!=0?" 0.0.0.0 en0\n":" 0.0.0.0 sl0\n");
        if (보드.망상태(2,0)!=0) {단말.쓰기("0.0.0.0 0.0.0.0 ");주소쓰기(보드.망상태(2,0));단말.쓰기(보드.망상태(20,0)!=0?" en0\n":" sl0\n");}
    }
    static void 통신보기() {
        단말.쓰기("Proto Local Remote State Queued\n");
        for(int 번호=0;번호<32;번호++) {
            int 유형=보드.망상태(10,번호);if(유형==0)continue;
            단말.쓰기(유형==1?"TCP ":"UDP ");주소쓰기(보드.망상태(16,번호));단말.문자(':');단말.numer(보드.망상태(11,번호));단말.문자(' ');
            주소쓰기(보드.망상태(12,번호));단말.문자(':');단말.numer(보드.망상태(13,번호));단말.문자(' ');
            int 상태=보드.망상태(14,번호);단말.쓰기(유형==2?"DATAGRAM":상태==1?"LISTEN":상태==2?"ESTABLISHED":상태==3?"CLOSE_WAIT":상태==4?"ERROR":"UNCONNECTED");
            단말.문자(' ');단말.numer(보드.망상태(15,번호));단말.문자(10);
        }
        단말.쓰기("TCP queue: bytes; UDP queue: datagrams. IPv4 endpoints.\n");
    }
    static boolean 기다림(int milisekunda) {
        int 시작=보드.milisekunda();
        while(보드.milisekunda()-시작<milisekunda) {
            if(셸입출력.대화가능()!=0){int Znamuško=보드.직렬읽기();if(Znamuško==3 || Znamuško=='q' || Znamuško=='Q' || Znamuško==27 || Znamuško==-4096)return false;}
            보드.양보();
        }
        return true;
    }
    static void 응답시험() {
        int 횟수=4, Limit=1000, Cel=-1;
        for(int 자리=1;자리<개수();자리++) {
            if(같음(자리,"-c")){횟수=숫자(++자리,100);if(횟수<1){실패("ping: -c 1..100");return;}}
            else if(같음(자리,"-W")){Limit=숫자(++자리,10);if(Limit<1){실패("ping: -W 1..10 seconds");return;}Limit*=1000;}
            else if(Cel<0)Cel=자리;else{실패("사용법: ping [-c 횟수] [-W sekunda] IPv4");return;}
        }
        if(Cel<0 || !주소읽기(Cel)){실패("ping: an IPv4 address is required (DNS is not configured)");return;}
        int Adresa=주소값, 보낸수=0, 받은수=0, 누적=0, 최솟값=100000, 최댓값=0;
        단말.쓰기("PING ");주소쓰기(Adresa);단말.쓰기(" 32 ICMP bytes\n");
        boolean Dalej=true;
        for(int Pórěd=1;Pórěd<=횟수 && Dalej;Pórěd++) {
            int 처리값=보드.응답보내기(Adresa,Pórěd);
            if(처리값<0){Zmólka(처리값);break;}보낸수++;
            int 시작=보드.milisekunda();
            while(보드.응답읽기(0)==-11 && 보드.milisekunda()-시작<Limit)if(!기다림(1)){Dalej=false;break;}
            if(!Dalej)break;
            if(보드.응답읽기(0)==0){
                int cas=보드.응답읽기(1);받은수++;누적+=cas;if(cas<최솟값)최솟값=cas;if(cas>최댓값)최댓값=cas;
                단말.쓰기("32 bytes from ");주소쓰기(Adresa);단말.쓰기(" seq=");단말.numer(Pórěd);단말.쓰기(" ttl=");단말.numer(보드.응답읽기(2));단말.쓰기(" time=");단말.numer(cas);단말.쓰기(" ms\n");
            }else{단말.쓰기("Request timeout seq=");단말.numer(Pórěd);단말.문자(10);}
            if(Pórěd<횟수)Dalej=기다림(200);
        }
        단말.numer(보낸수);단말.쓰기(" transmitted, ");단말.numer(받은수);단말.쓰기(" received, ");단말.numer(보낸수==0?100:(보낸수-받은수)*100/보낸수);단말.쓰기("% packet loss\n");
        if(받은수>0){단말.쓰기("rtt min/avg/max = ");단말.numer(최솟값);단말.문자('/');단말.numer(누적/받은수);단말.문자('/');단말.numer(최댓값);단말.쓰기(" ms\n");}
        명령해석기.wuslědk=Dalej?(받은수==0?1:0):130;
    }
    static void 가동보기() { 단말.쓰기("up ");단말.numer(보드.milisekunda()/1000);단말.쓰기(" seconds\n"); }
    static void 기억보기() {
        수항목("ARM RAM KiB (firmware): ",보드.체계조회(0,0));
        수항목("Kernel image+BSS+stack KiB: ",보드.체계조회(1,0));
        int 총량=보드.체계조회(2,0), 사용량=보드.체계조회(3,0);
        단말.쓰기("AOT heap KiB total/used/free: ");단말.numer(총량);단말.문자('/');단말.numer(사용량);단말.문자('/');단말.numer(총량-사용량);단말.문자(10);
        수항목("Framebuffer KiB: ",보드.체계조회(4,0));
        수항목("EL0 arena+session reserve KiB: ",보드.체계조회(5,0));
        int 매핑=0;for(int 번호=0;번호<4;번호++)매핑+=보드.체계조회(22,번호);
        수항목("EL0 mapped KiB: ",매핑);
        단말.쓰기("Heap is part of kernel BSS; reserved pools are not host free RAM.\n");
    }
    static void 작업보기() {
        단말.쓰기("PID SLOT STATE MAPPED_KiB RUN_ms AGE_ms COMMAND\n");
        단말.쓰기("1 - RUN - - ");단말.numer(보드.milisekunda());단말.쓰기(" kernel/shell\n");
        for(int 번호=1;번호<3;번호++)if(보드.작업상태(번호)>0){단말.numer(번호+1);단말.쓰기(" - READY 64 - - kernel-task\n");}
        for(int 번호=0;번호<4;번호++){
            int 상태=보드.체계조회(20,번호);if(상태==0)continue;
            단말.numer(보드.체계조회(21,번호));단말.문자(' ');단말.numer(번호);단말.쓰기(상태==1?" RUN ":" SUSPENDED ");
            단말.numer(보드.체계조회(22,번호));단말.문자(' ');단말.numer(보드.체계조회(24,번호));단말.문자(' ');단말.numer(보드.체계조회(23,번호));단말.문자(' ');
            for(int 자리=0;자리<288;자리++){int byteow=보드.체계조회(25,번호+자리*4);if(byteow==0)break;보드.직렬쓰기(byteow);}단말.문자(10);
        }
    }
    static void 저장보기() {
        int 칸수=0, 자료수=0;
        for(int 번호=0;번호<기억파일.파일수;번호++)if(기억파일.이름길이[번호]>0 || 기억파일.참조수[번호]>0){칸수++;자료수+=기억파일.dłujkosć[번호];}
        단말.쓰기("Filesystem Total Reserved Available Data Files Mount\nramfs ");단말.numer(기억파일.파일수*16384);단말.문자(' ');단말.numer(칸수*16384);단말.문자(' ');단말.numer((기억파일.파일수-칸수)*16384);단말.문자(' ');단말.numer(자료수);단말.문자(' ');단말.numer(칸수);단말.문자('/');단말.numer(기억파일.파일수);단말.쓰기(" /\nBytes; each occupied slot reserves 16384 bytes. RAM only, not persistent disk.\n");
    }
    static void 현황보기() {
        int 횟수=셸입출력.대화가능()!=0?0:1;
        if(개수()>1){if(개수()!=3 || !같음(1,"-n") || (횟수=숫자(2,1000))<1){실패("사용법: top [-n 1..1000]; q/Ctrl+C로 끝내기");return;}}
        for(int 차례=0;횟수==0 || 차례<횟수;차례++){
            if(셸입출력.대화가능()!=0 && 횟수==0)단말.쓰기("\u001b[2J\u001b[H");
            가동보기();기억보기();작업보기();
            if(횟수!=0 && 차례+1>=횟수)break;
            if(!기다림(1000))break;
        }
    }
    static String 표준말(int 번호) {
        if(번호==0)return "ipconfig";if(번호==1)return "ip";if(번호==2)return "ping";if(번호==3)return "route";if(번호==4)return "netstat";
        if(번호==5)return "ps";if(번호==6)return "top";if(번호==7)return "free";if(번호==8)return "df";if(번호==9)return "uptime";if(번호==10)return "poweroff";return "help";
    }
    static void Pomoc() {
        단말.쓰기("--- Network / system commands ---\n");
        for(int 번호=0;번호<12;번호++){단말.쓰기(표준말(번호));단말.쓰기(" / ");단말.쓰기(관리명령.말(번호));단말.쓰기(" : ");단말.쓰기(관리명령.Zespominanje(번호));단말.문자(10);}
        단말.쓰기("ipconfig set ADDRESS NETMASK GATEWAY | ip addr show | ip route show\n");
        단말.쓰기("ip link set dev sl0 up|down | ping -c 4 -W 1 IPv4 | top -n 1\n");
        단말.쓰기("ifconfig: ipconfig alias; ss: netstat alias. --network enables external QEMU SLIP.\n");
    }
    static boolean 실행() {
        int 명령=-1;
        for(int 번호=0;번호<12;번호++)if(같음(0,표준말(번호)) || 같음(0,관리명령.말(번호)))명령=번호;
        if(같음(0,"ifconfig"))명령=0;if(같음(0,"ss"))명령=4;
        if(명령<0)return false;
        if(명령==11){if(같음(1,"net") || 같음(1,"system"))Pomoc();else if(같음(1,"ko") || 같음(1,"input"))명령해석기.한글도움말();else 명령해석기.Pomoc();return true;}
        if(명령==0 || 명령==1)망명령(명령==1);
        else if(명령==2)응답시험();
        else if(명령==6)현황보기();
        else if(개수()!=1){실패("This command takes no arguments; help system");}
        else if(명령==3)경로보기();else if(명령==4)통신보기();else if(명령==5)작업보기();else if(명령==7)기억보기();else if(명령==8)저장보기();else if(명령==9)가동보기();
        else if(명령==10)보드.전원끄기();
        return true;
    }
}
