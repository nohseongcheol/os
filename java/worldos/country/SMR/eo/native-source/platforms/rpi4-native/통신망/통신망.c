#include "../명명/기계연결이름.h"
/* lwIP runs in the bare-metal kernel. The second UART transports RFC 1055 SLIP. */
#include "통신망.h"
#include "string.h"
#include "lwip/init.h"
#include "lwip/netif.h"
#include "lwip/ip4.h"
#include "lwip/tcp.h"
#include "lwip/udp.h"
#include "lwip/timeouts.h"
#include "lwip/raw.h"
#include "lwip/inet_chksum.h"
#include "../원격/원격.h"
#include "유선망.h"
#include "netif/ethernet.h"
#include "lwip/dhcp.h"
#define 기계저장기(첫째값) (*(volatile uint32_t *)(uintptr_t)(첫째값))
#define 보조장치 0xfe215000ul
extern uintptr_t 보드밀리초(void);
static struct netif 연결장치;
static int 준비됨, 살피는중;
static int 유선사용;
static unsigned 수신사용량, 수신탈출, 수신오류;
static unsigned char 수신자료[1600];
static unsigned char 송신자료[32768];
static unsigned 송신앞자리, 송신개수;
static uint32_t 받은전문수, 보낸전문수, 받은바이트수, 보낸바이트수, 버린전문수;
typedef struct {
    int 유형, 수신창구, 대기중, Konektita, 파일끝, eraro;
    struct tcp_pcb *연결제어;
    struct udp_pcb *전문제어;
    unsigned 맨앞, 항목수;
    unsigned char datumo[4096];
    unsigned 길이목록[4], 접속번호들[4], 상대창구번호;
    uint32_t 주소목록[4], 상대주소;
} 통신끝점;
static 통신끝점 통신끝점들[32];
u32_t sys_now(void) { return (u32_t)보드밀리초(); }
static int 오류번호(err_t 보조항목) {
    return 보조항목 == ERR_MEM || 보조항목 == ERR_BUF || 보조항목 == ERR_WOULDBLOCK ? -11 : 보조항목 == ERR_USE ? -98 :
        보조항목 == ERR_RTE ? -101 : 보조항목 == ERR_RST ? -104 : 보조항목 == ERR_CONN ? -107 : 보조항목 == ERR_TIMEOUT ? -110 : -5;
}
static 통신끝점 *얻기(int 파일기술자) { return 파일기술자 >= 0 && 파일기술자 < 32 && 통신끝점들[파일기술자].유형 ? &통신끝점들[파일기술자] : 0; }
static int 예약하기(int 유형) {
    for (int 순번 = 0; 순번 < 32; ++순번) if (!통신끝점들[순번].유형) {
        memset(&통신끝점들[순번], 0, sizeof(통신끝점)); 통신끝점들[순번].유형 = 유형; 통신끝점들[순번].대기중 = -1; return 순번;
    }
    return -24;
}
static void 내보내기(unsigned 문자값) { 송신자료[(송신앞자리 + 송신개수++) % sizeof(송신자료)] = 문자값; }
static err_t 출력결과(struct netif *개수, struct pbuf *자료위치, const ip4_addr_t *adreso) {
    (void)개수; (void)adreso;
    if (자료위치->tot_len > 1500 || 송신개수 + 2 * 자료위치->tot_len + 2 > sizeof(송신자료)) return ERR_MEM;
    내보내기(192);
    for (struct pbuf *다음위치 = 자료위치; 다음위치; 다음위치 = 다음위치->next) for (unsigned 순번 = 0; 순번 < 다음위치->len; 순번++) {
        unsigned 문자값 = ((unsigned char *)다음위치->payload)[순번];
        if (문자값 == 192 || 문자값 == 219) { 내보내기(219); 내보내기(문자값 == 192 ? 220 : 221); } else 내보내기(문자값);
    }
    내보내기(192); 보낸전문수++; 보낸바이트수 += 자료위치->tot_len; return ERR_OK;
}
static err_t 준비하기(struct netif *개수) { 개수->name[0] = 's'; 개수->name[1] = 'l'; 개수->mtu = 1500; 개수->output = 출력결과; return ERR_OK; }
void 통신망준비(void) {
    if (준비됨) return;
    /* UART1 AUX. On real hardware this needs its own pin routing/SLIP link. */
    기계저장기(보조장치 + 4) |= 1; 기계저장기(보조장치 + 0x60) = 0; 기계저장기(보조장치 + 0x44) = 0;
    기계저장기(보조장치 + 0x48) = 0xc6; 기계저장기(보조장치 + 0x4c) = 3; 기계저장기(보조장치 + 0x68) = 270; 기계저장기(보조장치 + 0x60) = 3;
    lwip_init();
    ip4_addr_t 인터넷주소, 가림값, 관문주소;
    유선사용=유선장치있음();
    ip4_addr_set_u32(&인터넷주소, lwip_htonl(IP_CONFIG_IP));
    ip4_addr_set_u32(&가림값, lwip_htonl(IP_CONFIG_NETMASK));
    ip4_addr_set_u32(&관문주소, lwip_htonl(IP_CONFIG_GATEWAY));
    if(!netif_add(&연결장치, &인터넷주소, &가림값, &관문주소, 0, 유선사용?유선망준비:준비하기, 유선사용?ethernet_input:ip4_input))return;
    netif_set_default(&연결장치); netif_set_up(&연결장치);if(!유선사용)netif_set_link_up(&연결장치); 준비됨 = 1;
    원격준비();
}
static err_t 수신됨(void *부가인수, struct tcp_pcb *통신제어블록, struct pbuf *자료위치, err_t eraro) {
    통신끝점 *문자열값 = 부가인수; (void)통신제어블록; (void)eraro;
    if (!자료위치) { 문자열값->파일끝 = 1; return ERR_OK; }
    if (자료위치->tot_len > sizeof(문자열값->datumo) - 문자열값->항목수) return ERR_MEM;
    unsigned 현재위치 = (문자열값->맨앞 + 문자열값->항목수) % sizeof(문자열값->datumo);
    for (struct pbuf *다음위치 = 자료위치; 다음위치; 다음위치 = 다음위치->next) for (unsigned 순번 = 0; 순번 < 다음위치->len; 순번++) {
        문자열값->datumo[현재위치] = ((unsigned char *)다음위치->payload)[순번]; 현재위치 = (현재위치 + 1) % sizeof(문자열값->datumo);
    }
    문자열값->항목수 += 자료위치->tot_len; pbuf_free(자료위치); return ERR_OK;
}
static void 실패여부(void *부가인수, err_t eraro) { 통신끝점 *문자열값 = 부가인수; 문자열값->연결제어 = 0; 문자열값->eraro = 오류번호(eraro); }
static void 되부름목록(통신끝점 *문자열값) { tcp_arg(문자열값->연결제어, 문자열값); tcp_recv(문자열값->연결제어, 수신됨); tcp_err(문자열값->연결제어, 실패여부); }
static err_t Konektita(void *부가인수, struct tcp_pcb *통신제어블록, err_t eraro) {
    통신끝점 *문자열값 = 부가인수; (void)통신제어블록; if (eraro) 문자열값->eraro = 오류번호(eraro); else 문자열값->Konektita = 1; return ERR_OK;
}
static err_t 연결받음(void *부가인수, struct tcp_pcb *통신제어블록, err_t eraro) {
    통신끝점 *부모항목 = 부가인수; if (eraro) return eraro;
    int 파일기술자 = 예약하기(1); if (파일기술자 < 0) return ERR_MEM;
    통신끝점 *문자열값 = &통신끝점들[파일기술자]; 문자열값->연결제어 = 통신제어블록; 문자열값->Konektita = 1; 문자열값->대기중 = (int)(부모항목 - 통신끝점들);
    문자열값->상대주소 = lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(&통신제어블록->remote_ip))); 문자열값->상대창구번호 = 통신제어블록->remote_port;
    되부름목록(문자열값); return ERR_OK;
}
static void 전문(void *부가인수, struct udp_pcb *통신제어블록, struct pbuf *자료위치, const ip_addr_t *adreso, u16_t Porda_numero) {
    통신끝점 *문자열값 = 부가인수; (void)통신제어블록;
    if (문자열값->항목수 < 4 && 자료위치->tot_len <= 512) {
        unsigned 자리 = (문자열값->맨앞 + 문자열값->항목수) % 4;
        pbuf_copy_partial(자료위치, 문자열값->datumo + 자리 * 512, 자료위치->tot_len, 0);
        문자열값->길이목록[자리] = 자료위치->tot_len; 문자열값->접속번호들[자리] = Porda_numero;
        문자열값->주소목록[자리] = lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(adreso))); 문자열값->항목수++;
    }
    pbuf_free(자료위치);
}
int 통신끝점만들기(int 유형) {
    if (!준비됨) return -100;
    if (유형 != 1 && 유형 != 2) return -93;
    int 파일기술자 = 예약하기(유형); if (파일기술자 < 0) return 파일기술자;
    통신끝점 *문자열값 = &통신끝점들[파일기술자];
    if (유형 == 1) { 문자열값->연결제어 = tcp_new(); if (문자열값->연결제어) 되부름목록(문자열값); }
    else { 문자열값->전문제어 = udp_new(); if (문자열값->전문제어) udp_recv(문자열값->전문제어, 전문, 문자열값); }
    if (!문자열값->연결제어 && !문자열값->전문제어) { 문자열값->유형 = 0; return -12; } return 파일기술자;
}
int 망주소묶기(int 파일기술자, uint32_t adreso, unsigned Porda_numero) {
    통신끝점 *문자열값 = 얻기(파일기술자); if (!문자열값) return -9;
    if (Porda_numero > 65535 || (adreso && adreso != lwip_ntohl(ip4_addr_get_u32(netif_ip4_addr(&연결장치))) && adreso != 0x7f000001)) return -99;
    ip_addr_t 인터넷주소; ip_addr_set_ip4_u32(&인터넷주소, lwip_htonl(adreso));
    err_t 보조항목 = 문자열값->유형 == 1 ? tcp_bind(문자열값->연결제어, &인터넷주소, Porda_numero) : udp_bind(문자열값->전문제어, &인터넷주소, Porda_numero); return 보조항목 ? 오류번호(보조항목) : 0;
}
void 통신주소재사용(int 파일기술자) { 통신끝점 *문자열값 = 얻기(파일기술자); if (문자열값 && 문자열값->연결제어) ip_set_option(문자열값->연결제어, SOF_REUSEADDR); }
int 연결기다리기(int 파일기술자) {
    통신끝점 *문자열값 = 얻기(파일기술자); if (!문자열값 || 문자열값->유형 != 1) return -9;
    if (문자열값->수신창구) return 0;
    err_t 보조항목; struct tcp_pcb *통신제어블록 = tcp_listen_with_backlog_and_err(문자열값->연결제어, 4, &보조항목);
    if (!통신제어블록) return 오류번호(보조항목); 문자열값->연결제어 = 통신제어블록; 문자열값->수신창구 = 1; tcp_arg(통신제어블록, 문자열값); tcp_accept(통신제어블록, 연결받음); return 0;
}
int 망연결하기(int 파일기술자, uint32_t adreso, unsigned Porda_numero) {
    통신끝점 *문자열값 = 얻기(파일기술자); if (!문자열값 || 문자열값->유형 != 1) return -9;
    if (문자열값->eraro) return 문자열값->eraro;
    if (문자열값->Konektita) return 0;
    if (문자열값->상대창구번호) return -115;
    if (!Porda_numero || Porda_numero > 65535 || !adreso) return -22;
    ip_addr_t 인터넷주소; ip_addr_set_ip4_u32(&인터넷주소, lwip_htonl(adreso));
    문자열값->상대주소 = adreso; 문자열값->상대창구번호 = Porda_numero;
    err_t 보조항목 = tcp_connect(문자열값->연결제어, &인터넷주소, Porda_numero, Konektita); return 보조항목 ? 오류번호(보조항목) : -115;
}
int 망연결받기(int 파일기술자) {
    통신끝점 *문자열값 = 얻기(파일기술자); if (!문자열값 || !문자열값->수신창구) return -22;
    for (int 순번 = 0; 순번 < 32; 순번++) if (통신끝점들[순번].유형 == 1 && 통신끝점들[순번].대기중 == 파일기술자) { 통신끝점들[순번].대기중 = -1; return 순번; }
    return -11;
}
int 통신읽기(int 파일기술자, void *datumo, unsigned 개수) {
    통신끝점 *문자열값 = 얻기(파일기술자); if (!문자열값 || 문자열값->유형 != 1) return -9;
    if (!개수) return 0; if (!문자열값->항목수) return 문자열값->eraro ? 문자열값->eraro : 문자열값->파일끝 ? 0 : -11;
    if (개수 > 문자열값->항목수) 개수 = 문자열값->항목수;
    for (unsigned 순번 = 0; 순번 < 개수; 순번++) { ((unsigned char *)datumo)[순번] = 문자열값->datumo[문자열값->맨앞]; 문자열값->맨앞 = (문자열값->맨앞 + 1) % sizeof(문자열값->datumo); }
    문자열값->항목수 -= 개수; if (문자열값->연결제어) tcp_recved(문자열값->연결제어, 개수); return 개수;
}
int 통신쓰기(int 파일기술자, const void *datumo, unsigned 개수) {
    통신끝점 *문자열값 = 얻기(파일기술자); if (!문자열값 || 문자열값->유형 != 1) return -9;
    if (문자열값->eraro) return 문자열값->eraro; if (!문자열값->연결제어 || !문자열값->Konektita) return -107;
    if (!개수) return 0; if (개수 > tcp_sndbuf(문자열값->연결제어)) 개수 = tcp_sndbuf(문자열값->연결제어);
    if (!개수) return -11; if (개수 > 1024) 개수 = 1024;
    err_t 보조항목 = tcp_write(문자열값->연결제어, datumo, 개수, TCP_WRITE_FLAG_COPY); if (보조항목) return 오류번호(보조항목);
    tcp_output(문자열값->연결제어); return 개수;
}
int 전문보내기(int 파일기술자, const void *datumo, unsigned 개수, uint32_t adreso, unsigned Porda_numero) {
    통신끝점 *문자열값 = 얻기(파일기술자); if (!문자열값 || 문자열값->유형 != 2) return -9;
    if (개수 > 512) return -90; if (!Porda_numero || Porda_numero > 65535) return -22;
    struct pbuf *자료위치 = pbuf_alloc(PBUF_TRANSPORT, 개수, PBUF_RAM); if (!자료위치) return -11;
    pbuf_take(자료위치, datumo, 개수); ip_addr_t 인터넷주소; ip_addr_set_ip4_u32(&인터넷주소, lwip_htonl(adreso));
    err_t 보조항목 = udp_sendto(문자열값->전문제어, 자료위치, &인터넷주소, Porda_numero); pbuf_free(자료위치); return 보조항목 ? 오류번호(보조항목) : (int)개수;
}
int 전문받기(int 파일기술자, void *datumo, unsigned 개수) {
    통신끝점 *문자열값 = 얻기(파일기술자); if (!문자열값 || 문자열값->유형 != 2) return -9;
    if (!문자열값->항목수) return -11; unsigned 현재위치 = 문자열값->맨앞;
    if (개수 > 문자열값->길이목록[현재위치]) 개수 = 문자열값->길이목록[현재위치]; memcpy(datumo, 문자열값->datumo + 현재위치 * 512, 개수);
    문자열값->상대창구번호 = 문자열값->접속번호들[현재위치]; 문자열값->상대주소 = 문자열값->주소목록[현재위치]; 문자열값->맨앞 = (현재위치 + 1) % 4; 문자열값->항목수--; return 개수;
}
unsigned 통신접속번호(int 파일기술자) { 통신끝점 *문자열값 = 얻기(파일기술자); return !문자열값 ? 0 : 문자열값->연결제어 ? 문자열값->연결제어->local_port : 문자열값->전문제어 ? 문자열값->전문제어->local_port : 0; }
unsigned 상대접속번호(int 파일기술자) { 통신끝점 *문자열값 = 얻기(파일기술자); return 문자열값 ? 문자열값->상대창구번호 : 0; }
uint32_t 상대통신주소(int 파일기술자) { 통신끝점 *문자열값 = 얻기(파일기술자); return 문자열값 ? 문자열값->상대주소 : 0; }
void 통신닫기(int 파일기술자) {
    통신끝점 *문자열값 = 얻기(파일기술자); if (!문자열값) return;
    if (문자열값->수신창구) for (int 순번 = 0; 순번 < 32; ++순번) if (통신끝점들[순번].유형 && 통신끝점들[순번].대기중 == 파일기술자) 통신닫기(순번);
    if (문자열값->연결제어) {
        tcp_arg(문자열값->연결제어, 0); if (문자열값->수신창구) tcp_accept(문자열값->연결제어, 0); else { tcp_recv(문자열값->연결제어, 0); tcp_err(문자열값->연결제어, 0); }
        if (tcp_close(문자열값->연결제어) != ERR_OK) tcp_abort(문자열값->연결제어);
    }
    if (문자열값->전문제어) udp_remove(문자열값->전문제어); 문자열값->유형 = 0;
}
void 통신망살피기(void) {
    if (!준비됨 || 살피는중) return; 살피는중 = 1;
    if(유선사용)유선망살피기(&연결장치);
    for (unsigned 처리한도 = 0; !유선사용 && 처리한도 < 4096 && (기계저장기(보조장치 + 0x54) & 1); 처리한도++) {
        unsigned 문자값 = 기계저장기(보조장치 + 0x40) & 255;
        if (문자값 == 192) {
            if (수신사용량 && !수신오류 && !수신탈출) {
                struct pbuf *자료위치 = pbuf_alloc(PBUF_RAW, 수신사용량, PBUF_POOL);
                if (자료위치) { 받은전문수++; 받은바이트수 += 수신사용량; pbuf_take(자료위치, 수신자료, 수신사용량); if (연결장치.input(자료위치, &연결장치) != ERR_OK) { 버린전문수++; pbuf_free(자료위치); } }
                else 버린전문수++;
            }
            else if (수신사용량) 버린전문수++;
            수신사용량 = 수신오류 = 수신탈출 = 0;
        } else if (문자값 == 219 && !수신탈출) 수신탈출 = 1;
        else {
            if (수신탈출) { if (문자값 != 220 && 문자값 != 221) 수신오류 = 1; 문자값 = 문자값 == 220 ? 192 : 219; 수신탈출 = 0; }
            if (수신사용량 < sizeof(수신자료)) 수신자료[수신사용량++] = 문자값; else 수신오류 = 1;
        }
    }
    netif_poll(&연결장치); sys_check_timeouts(); 파일전송살피기(); 원격살피기();
    for (unsigned 처리한도 = 0; 처리한도 < 4096 && 송신개수 && (기계저장기(보조장치 + 0x54) & 0x20); 처리한도++) {
        기계저장기(보조장치 + 0x40) = 송신자료[송신앞자리]; 송신앞자리 = (송신앞자리 + 1) % sizeof(송신자료); 송신개수--;
    }
    살피는중 = 0;
}

/* Agordoj·조회는 lwIP의 실제 인터페이스와 끝점 표를 사용한다. */
uint32_t 망상태읽기(unsigned 항목, unsigned indekso) {
    if(항목==20)return 유선사용;
    if(항목==21)return 준비됨&&netif_is_link_up(&연결장치);
    if(항목==22)return 유선사용?유선망집계(5):0;
    if (!준비됨) return 0;
    if(유선사용&&항목>=4&&항목<=8)return 유선망집계(항목-4);
    if (항목 == 0) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_addr(&연결장치)));
    if (항목 == 1) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_netmask(&연결장치)));
    if (항목 == 2) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_gw(&연결장치)));
    if (항목 == 3) return netif_is_up(&연결장치) != 0;
    if (항목 == 4) return 받은전문수;
    if (항목 == 5) return 보낸전문수;
    if (항목 == 6) return 받은바이트수;
    if (항목 == 7) return 보낸바이트수;
    if (항목 == 8) return 버린전문수;
    if (항목 == 9) return 송신개수;
    if (indekso >= 32) return 0;
    통신끝점 *끝점 = &통신끝점들[indekso];
    if (항목 == 10) return 끝점->유형;
    if (!끝점->유형) return 0;
    if (항목 == 11) return 통신접속번호(indekso);
    if (항목 == 12) return 끝점->상대주소;
    if (항목 == 13) return 끝점->상대창구번호;
    if (항목 == 14) return 끝점->수신창구 ? 1 : 끝점->파일끝 ? 3 : 끝점->eraro ? 4 : 끝점->Konektita ? 2 : 0;
    if (항목 == 15) return 끝점->항목수;
    if (항목 == 16) {
        const ip_addr_t *adreso = 끝점->유형 == 1 && 끝점->연결제어 ? &끝점->연결제어->local_ip :
            끝점->유형 == 2 && 끝점->전문제어 ? &끝점->전문제어->local_ip : 0;
        return adreso ? lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(adreso))) : 0;
    }
    return 0;
}

int 망설정하기(unsigned Ago, uint32_t adreso, uint32_t 가림, uint32_t 관문) {
    if (!준비됨) return -100;
    if (Ago == 1) { netif_set_up(&연결장치); return 0; }
    if (Ago == 2) { netif_set_down(&연결장치); return 0; }
    if (Ago != 0) return -22;
    /* 유니캐스트 IPv4, 연속 가림, 같은 망의 선택적 defaŭlto 관문. */
    uint32_t 뒤집은가림 = ~가림;
    if (!가림 || (뒤집은가림 & (뒤집은가림 + 1)) || !adreso || (adreso >> 24) == 127 ||
        (adreso >> 24) == 0 || (adreso >> 28) >= 14 ||
        (뒤집은가림 > 1 && (!(adreso & 뒤집은가림) || (adreso & 뒤집은가림) == 뒤집은가림)) ||
        (관문 && ((관문 & 가림) != (adreso & 가림) || 관문 == adreso || (관문 >> 28) >= 14 ||
         (뒤집은가림 > 1 && (!(관문 & 뒤집은가림) || (관문 & 뒤집은가림) == 뒤집은가림))))) return -22;
    /* 기존 연결을 adreso 변경으로 몰래 끊지 않는다. */
    for (unsigned indekso = 0; indekso < 32; indekso++) if (통신끝점들[indekso].유형 &&
        !(통신끝점들[indekso].수신창구 && 통신끝점들[indekso].연결제어 && ip_addr_isany(&통신끝점들[indekso].연결제어->local_ip))) return -16;
    if(유선사용)dhcp_stop(&연결장치);
    ip4_addr_t 새주소, 새가림, 새관문;
    ip4_addr_set_u32(&새주소, lwip_htonl(adreso)); ip4_addr_set_u32(&새가림, lwip_htonl(가림)); ip4_addr_set_u32(&새관문, lwip_htonl(관문));
    netif_set_addr(&연결장치, &새주소, &새가림, &새관문);
    return 0;
}

static struct raw_pcb *응답끝점;
static uint32_t 시험주소, 시험시각, 응답시간;
static unsigned 시험순서, 시험식별자, 응답차례;
static int 응답상태;
static u8_t 응답받음(void *Argumentoj, struct raw_pcb *끝점, struct pbuf *datumo, const ip_addr_t *adreso) {
    (void)Argumentoj; (void)끝점;
    unsigned char 머리[20], 응답[16];
    if (응답상태 != -11 || datumo->tot_len < 36 ||
        lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(adreso))) != 시험주소 || pbuf_copy_partial(datumo, 머리, 20, 0) != 20) return 0;
    unsigned 머리크기 = (머리[0] & 15) * 4;
    if ((머리[0] >> 4) != 4 || 머리크기 < 20 || datumo->tot_len < 머리크기 + 16 ||
        pbuf_copy_partial(datumo, 응답, 16, 머리크기) != 16 || 응답[0] || 응답[1] ||
        (((unsigned)응답[4] << 8) | 응답[5]) != 시험식별자 ||
        (((unsigned)응답[6] << 8) | 응답[7]) != 시험순서 ||
        응답[8] != 'J' || 응답[9] != 'K' || 응답[10] != 'O' || 응답[11] != 'S' ||
        (((uint32_t)응답[12] << 24) | ((uint32_t)응답[13] << 16) | ((uint32_t)응답[14] << 8) | 응답[15]) != 시험시각) return 0;
    /* raw callback precedes icmp_input: verify the complete ICMP checksum. */
    if (pbuf_remove_header(datumo, 머리크기)) return 0;
    if (inet_chksum_pbuf(datumo)) { pbuf_add_header(datumo, 머리크기); return 0; }
    응답시간 = (uint32_t)보드밀리초() - 시험시각; 응답차례 = 머리[8]; 응답상태 = 0;
    pbuf_free(datumo); return 1;
}
int 응답시험시작(uint32_t adreso, unsigned Ordigi) {
    if (!준비됨 || !netif_is_up(&연결장치)) return -100;
    if (!adreso || (adreso >> 28) >= 14 || adreso == 0xffffffffu) return -22;
    if (!응답끝점) { 응답끝점 = raw_new(IP_PROTO_ICMP); if (!응답끝점) return -12; raw_recv(응답끝점, 응답받음, 0); }
    시험주소 = adreso; 시험순서 = Ordigi & 65535; 시험식별자 = (시험식별자 + 1) & 65535;
    시험시각 = 보드밀리초(); 응답상태 = -11; 응답시간 = 응답차례 = 0;
    unsigned char datumo[32] = {8,0,0,0};
    datumo[4] = 시험식별자 >> 8; datumo[5] = 시험식별자; datumo[6] = 시험순서 >> 8; datumo[7] = 시험순서;
    datumo[8]='J'; datumo[9]='K'; datumo[10]='O'; datumo[11]='S';
    datumo[12]=시험시각 >> 24; datumo[13]=시험시각 >> 16; datumo[14]=시험시각 >> 8; datumo[15]=시험시각;
    for (unsigned 자리 = 16; 자리 < sizeof(datumo); 자리++) datumo[자리] = 자리;
    uint16_t 확인합 = inet_chksum(datumo, sizeof(datumo)); memcpy(datumo + 2, &확인합, 2);
    struct pbuf *전문 = pbuf_alloc(PBUF_IP, sizeof(datumo), PBUF_RAM); if (!전문) return -12;
    pbuf_take(전문, datumo, sizeof(datumo)); ip_addr_t 목적지; ip_addr_set_ip4_u32(&목적지, lwip_htonl(adreso));
    err_t 처리값 = raw_sendto(응답끝점, 전문, &목적지); pbuf_free(전문);
    if (처리값) 응답상태 = 오류번호(처리값);
    return 처리값 ? 응답상태 : 0;
}
int 응답시험읽기(unsigned 항목) {
    통신망살피기();
    return 항목 == 0 ? 응답상태 : 항목 == 1 ? (int)응답시간 : 항목 == 2 ? (int)응답차례 : -22;
}

extern __typeof__(망연결받기) net_accept __attribute__((alias("망연결받기")));
extern __typeof__(망연결하기) net_connect __attribute__((alias("망연결하기")));
extern __typeof__(망주소묶기) net_bind __attribute__((alias("망주소묶기")));
extern __typeof__(상대접속번호) net_peer_port __attribute__((alias("상대접속번호")));
extern __typeof__(상대통신주소) net_peer_address __attribute__((alias("상대통신주소")));
extern __typeof__(연결기다리기) net_listen __attribute__((alias("연결기다리기")));
extern __typeof__(전문받기) net_recvfrom __attribute__((alias("전문받기")));
extern __typeof__(전문보내기) net_sendto __attribute__((alias("전문보내기")));
extern __typeof__(통신끝점만들기) net_socket __attribute__((alias("통신끝점만들기")));
extern __typeof__(통신닫기) net_close __attribute__((alias("통신닫기")));
extern __typeof__(통신망살피기) network_poll __attribute__((alias("통신망살피기")));
extern __typeof__(통신망준비) network_init __attribute__((alias("통신망준비")));
extern __typeof__(통신쓰기) net_write __attribute__((alias("통신쓰기")));
extern __typeof__(통신읽기) net_read __attribute__((alias("통신읽기")));
extern __typeof__(통신접속번호) net_port __attribute__((alias("통신접속번호")));
extern __typeof__(통신주소재사용) net_reuse __attribute__((alias("통신주소재사용")));
