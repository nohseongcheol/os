// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 관리명령 {
    static String 완성어() { return ""; }
    static String 말(int indekso) {
        if (indekso==0) return "ipconfig";
        if (indekso==1) return "ip";
        if (indekso==2) return "ping";
        if (indekso==3) return "route";
        if (indekso==4) return "netstat";
        if (indekso==5) return "ps";
        if (indekso==6) return "top";
        if (indekso==7) return "free";
        if (indekso==8) return "df";
        if (indekso==9) return "uptime";
        if (indekso==10) return "poweroff";
        return "help";
    }
    static String Priskribo(int indekso) {
        if (indekso==0) return "IPv4 settings: address, netmask, gateway";
        if (indekso==1) return "IPv4 interface and route tools";
        if (indekso==2) return "ICMP echo and round-trip time";
        if (indekso==3) return "Connected network and default route";
        if (indekso==4) return "TCP/UDP sockets and traffic";
        if (indekso==5) return "Kernel tasks and user processes";
        if (indekso==6) return "Refresh tasks and memory; q or Ctrl+C quits";
        if (indekso==7) return "Actual kernel pools and user mappings";
        if (indekso==8) return "RAM filesystem capacity and file slots";
        if (indekso==9) return "Time since boot";
        if (indekso==10) return "Stop the OS; RAM files are not preserved";
        return "Commands and local names";
    }
}
