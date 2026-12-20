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
#include "سیم_پیوسته_شوی_جال.h"
#include "netif/ethernet.h"
#include "lwip/dhcp.h"
#define 기계저장기(첫째값) (*(volatile uint32_t *)(uintptr_t)(첫째값))
#define 보조장치 0xfe215000ul
extern uintptr_t 보드밀리초(void);
static struct netif پيوستون_وزله;
static int 준비됨, 살피는중;
static int 유선사용;
static unsigned 수신사용량, 수신탈출, 수신오류;
static unsigned char 수신자료[1600];
static unsigned char 송신자료[32768];
static unsigned 송신앞자리, 송신개수;
static uint32_t 받은전문수, 보낸전문수, 받은바이트수, 보낸바이트수, 버린전문수;
typedef struct {
    int 유형, 수신창구, 대기중, 연결됨, دوتنه_پاى, تېروتنه;
    struct tcp_pcb *پيوستون_مهار;
    struct udp_pcb *전문제어;
    unsigned 맨앞, 항목수;
    unsigned char اومتوک[4096];
    unsigned 길이목록[4], 접속번호들[4], 상대창구번호;
    uint32_t 주소목록[4], جوړه_پته;
} 통신끝점;
static 통신끝점 통신끝점들[32];
u32_t sys_now(void) { return (u32_t)보드밀리초(); }
static int 오류번호(err_t 보조항목) {
    return 보조항목 == ERR_MEM || 보조항목 == ERR_BUF || 보조항목 == ERR_WOULDBLOCK ? -11 : 보조항목 == ERR_USE ? -98 :
        보조항목 == ERR_RTE ? -101 : 보조항목 == ERR_RST ? -104 : 보조항목 == ERR_CONN ? -107 : 보조항목 == ERR_TIMEOUT ? -110 : -5;
}
static 통신끝점 *얻기(int دوتنه_لاستى) { return دوتنه_لاستى >= 0 && دوتنه_لاستى < 32 && 통신끝점들[دوتنه_لاستى].유형 ? &통신끝점들[دوتنه_لاستى] : 0; }
static int 예약하기(int 유형) {
    for (int 순번 = 0; 순번 < 32; ++순번) if (!통신끝점들[순번].유형) {
        memset(&통신끝점들[순번], 0, sizeof(통신끝점)); 통신끝점들[순번].유형 = 유형; 통신끝점들[순번].대기중 = -1; return 순번;
    }
    return -24;
}
static void 내보내기(unsigned 문자값) { 송신자료[(송신앞자리 + 송신개수++) % sizeof(송신자료)] = 문자값; }
static err_t 출력결과(struct netif *개수, struct pbuf *자료위치, const ip4_addr_t *پته) {
    (void)개수; (void)پته;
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
    ip4_addr_t اټرنېټ_پته, بېټ_وربوزۍ, ورلار_پته;
    유선사용=유선장치있음();
    ip4_addr_set_u32(&اټرنېټ_پته, lwip_htonl(IP_CONFIG_IP));
    ip4_addr_set_u32(&بېټ_وربوزۍ, lwip_htonl(IP_CONFIG_NETMASK));
    ip4_addr_set_u32(&ورلار_پته, lwip_htonl(IP_CONFIG_GATEWAY));
    if(!netif_add(&پيوستون_وزله, &اټرنېټ_پته, &بېټ_وربوزۍ, &ورلار_پته, 0, 유선사용?유선망준비:준비하기, 유선사용?ethernet_input:ip4_input))return;
    netif_set_default(&پيوستون_وزله); netif_set_up(&پيوستون_وزله);if(!유선사용)netif_set_link_up(&پيوستون_وزله); 준비됨 = 1;
    원격준비();
}
static err_t 수신됨(void *부가인수, struct tcp_pcb *통신제어블록, struct pbuf *자료위치, err_t تېروتنه) {
    통신끝점 *مزى_اومتوک = 부가인수; (void)통신제어블록; (void)تېروتنه;
    if (!자료위치) { مزى_اومتوک->دوتنه_پاى = 1; return ERR_OK; }
    if (자료위치->tot_len > sizeof(مزى_اومتوک->اومتوک) - مزى_اومتوک->항목수) return ERR_MEM;
    unsigned 현재위치 = (مزى_اومتوک->맨앞 + مزى_اومتوک->항목수) % sizeof(مزى_اومتوک->اومتوک);
    for (struct pbuf *다음위치 = 자료위치; 다음위치; 다음위치 = 다음위치->next) for (unsigned 순번 = 0; 순번 < 다음위치->len; 순번++) {
        مزى_اومتوک->اومتوک[현재위치] = ((unsigned char *)다음위치->payload)[순번]; 현재위치 = (현재위치 + 1) % sizeof(مزى_اومتوک->اومتوک);
    }
    مزى_اومتوک->항목수 += 자료위치->tot_len; pbuf_free(자료위치); return ERR_OK;
}
static void 실패여부(void *부가인수, err_t تېروتنه) { 통신끝점 *مزى_اومتوک = 부가인수; مزى_اومتوک->پيوستون_مهار = 0; مزى_اومتوک->تېروتنه = 오류번호(تېروتنه); }
static void 되부름목록(통신끝점 *مزى_اومتوک) { tcp_arg(مزى_اومتوک->پيوستون_مهار, مزى_اومتوک); tcp_recv(مزى_اومتوک->پيوستون_مهار, 수신됨); tcp_err(مزى_اومتوک->پيوستون_مهار, 실패여부); }
static err_t 연결됨(void *부가인수, struct tcp_pcb *통신제어블록, err_t تېروتنه) {
    통신끝점 *مزى_اومتوک = 부가인수; (void)통신제어블록; if (تېروتنه) مزى_اومتوک->تېروتنه = 오류번호(تېروتنه); else مزى_اومتوک->연결됨 = 1; return ERR_OK;
}
static err_t 연결받음(void *부가인수, struct tcp_pcb *통신제어블록, err_t تېروتنه) {
    통신끝점 *부모항목 = 부가인수; if (تېروتنه) return تېروتنه;
    int دوتنه_لاستى = 예약하기(1); if (دوتنه_لاستى < 0) return ERR_MEM;
    통신끝점 *مزى_اومتوک = &통신끝점들[دوتنه_لاستى]; مزى_اومتوک->پيوستون_مهار = 통신제어블록; مزى_اومتوک->연결됨 = 1; مزى_اومتوک->대기중 = (int)(부모항목 - 통신끝점들);
    مزى_اومتوک->جوړه_پته = lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(&통신제어블록->remote_ip))); مزى_اومتوک->상대창구번호 = 통신제어블록->remote_port;
    되부름목록(مزى_اومتوک); return ERR_OK;
}
static void 전문(void *부가인수, struct udp_pcb *통신제어블록, struct pbuf *자료위치, const ip_addr_t *پته, u16_t 접속번호) {
    통신끝점 *مزى_اومتوک = 부가인수; (void)통신제어블록;
    if (مزى_اومتوک->항목수 < 4 && 자료위치->tot_len <= 512) {
        unsigned 자리 = (مزى_اومتوک->맨앞 + مزى_اومتوک->항목수) % 4;
        pbuf_copy_partial(자료위치, مزى_اومتوک->اومتوک + 자리 * 512, 자료위치->tot_len, 0);
        مزى_اومتوک->길이목록[자리] = 자료위치->tot_len; مزى_اومتوک->접속번호들[자리] = 접속번호;
        مزى_اومتوک->주소목록[자리] = lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(پته))); مزى_اومتوک->항목수++;
    }
    pbuf_free(자료위치);
}
int 통신끝점만들기(int 유형) {
    if (!준비됨) return -100;
    if (유형 != 1 && 유형 != 2) return -93;
    int دوتنه_لاستى = 예약하기(유형); if (دوتنه_لاستى < 0) return دوتنه_لاستى;
    통신끝점 *مزى_اومتوک = &통신끝점들[دوتنه_لاستى];
    if (유형 == 1) { مزى_اومتوک->پيوستون_مهار = tcp_new(); if (مزى_اومتوک->پيوستون_مهار) 되부름목록(مزى_اومتوک); }
    else { مزى_اومتوک->전문제어 = udp_new(); if (مزى_اومتوک->전문제어) udp_recv(مزى_اومتوک->전문제어, 전문, مزى_اومتوک); }
    if (!مزى_اومتوک->پيوستون_مهار && !مزى_اومتوک->전문제어) { مزى_اومتوک->유형 = 0; return -12; } return دوتنه_لاستى;
}
int 망주소묶기(int دوتنه_لاستى, uint32_t پته, unsigned 접속번호) {
    통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); if (!مزى_اومتوک) return -9;
    if (접속번호 > 65535 || (پته && پته != lwip_ntohl(ip4_addr_get_u32(netif_ip4_addr(&پيوستون_وزله))) && پته != 0x7f000001)) return -99;
    ip_addr_t اټرنېټ_پته; ip_addr_set_ip4_u32(&اټرنېټ_پته, lwip_htonl(پته));
    err_t 보조항목 = مزى_اومتوک->유형 == 1 ? tcp_bind(مزى_اومتوک->پيوستون_مهار, &اټرنېټ_پته, 접속번호) : udp_bind(مزى_اومتوک->전문제어, &اټرنېټ_پته, 접속번호); return 보조항목 ? 오류번호(보조항목) : 0;
}
void 통신주소재사용(int دوتنه_لاستى) { 통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); if (مزى_اومتوک && مزى_اومتوک->پيوستون_مهار) ip_set_option(مزى_اومتوک->پيوستون_مهار, SOF_REUSEADDR); }
int 연결기다리기(int دوتنه_لاستى) {
    통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); if (!مزى_اومتوک || مزى_اومتوک->유형 != 1) return -9;
    if (مزى_اومتوک->수신창구) return 0;
    err_t 보조항목; struct tcp_pcb *통신제어블록 = tcp_listen_with_backlog_and_err(مزى_اومتوک->پيوستون_مهار, 4, &보조항목);
    if (!통신제어블록) return 오류번호(보조항목); مزى_اومتوک->پيوستون_مهار = 통신제어블록; مزى_اومتوک->수신창구 = 1; tcp_arg(통신제어블록, مزى_اومتوک); tcp_accept(통신제어블록, 연결받음); return 0;
}
int 망연결하기(int دوتنه_لاستى, uint32_t پته, unsigned 접속번호) {
    통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); if (!مزى_اومتوک || مزى_اومتوک->유형 != 1) return -9;
    if (مزى_اومتوک->تېروتنه) return مزى_اومتوک->تېروتنه;
    if (مزى_اومتوک->연결됨) return 0;
    if (مزى_اومتوک->상대창구번호) return -115;
    if (!접속번호 || 접속번호 > 65535 || !پته) return -22;
    ip_addr_t اټرنېټ_پته; ip_addr_set_ip4_u32(&اټرنېټ_پته, lwip_htonl(پته));
    مزى_اومتوک->جوړه_پته = پته; مزى_اومتوک->상대창구번호 = 접속번호;
    err_t 보조항목 = tcp_connect(مزى_اومتوک->پيوستون_مهار, &اټرنېټ_پته, 접속번호, 연결됨); return 보조항목 ? 오류번호(보조항목) : -115;
}
int 망연결받기(int دوتنه_لاستى) {
    통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); if (!مزى_اومتوک || !مزى_اومتوک->수신창구) return -22;
    for (int 순번 = 0; 순번 < 32; 순번++) if (통신끝점들[순번].유형 == 1 && 통신끝점들[순번].대기중 == دوتنه_لاستى) { 통신끝점들[순번].대기중 = -1; return 순번; }
    return -11;
}
int 통신읽기(int دوتنه_لاستى, void *اومتوک, unsigned 개수) {
    통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); if (!مزى_اومتوک || مزى_اومتوک->유형 != 1) return -9;
    if (!개수) return 0; if (!مزى_اومتوک->항목수) return مزى_اومتوک->تېروتنه ? مزى_اومتوک->تېروتنه : مزى_اومتوک->دوتنه_پاى ? 0 : -11;
    if (개수 > مزى_اومتوک->항목수) 개수 = مزى_اومتوک->항목수;
    for (unsigned 순번 = 0; 순번 < 개수; 순번++) { ((unsigned char *)اومتوک)[순번] = مزى_اومتوک->اومتوک[مزى_اومتوک->맨앞]; مزى_اومتوک->맨앞 = (مزى_اومتوک->맨앞 + 1) % sizeof(مزى_اومتوک->اومتوک); }
    مزى_اومتوک->항목수 -= 개수; if (مزى_اومتوک->پيوستون_مهار) tcp_recved(مزى_اومتوک->پيوستون_مهار, 개수); return 개수;
}
int 통신쓰기(int دوتنه_لاستى, const void *اومتوک, unsigned 개수) {
    통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); if (!مزى_اومتوک || مزى_اومتوک->유형 != 1) return -9;
    if (مزى_اومتوک->تېروتنه) return مزى_اومتوک->تېروتنه; if (!مزى_اومتوک->پيوستون_مهار || !مزى_اومتوک->연결됨) return -107;
    if (!개수) return 0; if (개수 > tcp_sndbuf(مزى_اومتوک->پيوستون_مهار)) 개수 = tcp_sndbuf(مزى_اومتوک->پيوستون_مهار);
    if (!개수) return -11; if (개수 > 1024) 개수 = 1024;
    err_t 보조항목 = tcp_write(مزى_اومتوک->پيوستون_مهار, اومتوک, 개수, TCP_WRITE_FLAG_COPY); if (보조항목) return 오류번호(보조항목);
    tcp_output(مزى_اومتوک->پيوستون_مهار); return 개수;
}
int 전문보내기(int دوتنه_لاستى, const void *اومتوک, unsigned 개수, uint32_t پته, unsigned 접속번호) {
    통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); if (!مزى_اومتوک || مزى_اومتوک->유형 != 2) return -9;
    if (개수 > 512) return -90; if (!접속번호 || 접속번호 > 65535) return -22;
    struct pbuf *자료위치 = pbuf_alloc(PBUF_TRANSPORT, 개수, PBUF_RAM); if (!자료위치) return -11;
    pbuf_take(자료위치, اومتوک, 개수); ip_addr_t اټرنېټ_پته; ip_addr_set_ip4_u32(&اټرنېټ_پته, lwip_htonl(پته));
    err_t 보조항목 = udp_sendto(مزى_اومتوک->전문제어, 자료위치, &اټرنېټ_پته, 접속번호); pbuf_free(자료위치); return 보조항목 ? 오류번호(보조항목) : (int)개수;
}
int 전문받기(int دوتنه_لاستى, void *اومتوک, unsigned 개수) {
    통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); if (!مزى_اومتوک || مزى_اومتوک->유형 != 2) return -9;
    if (!مزى_اومتوک->항목수) return -11; unsigned 현재위치 = مزى_اومتوک->맨앞;
    if (개수 > مزى_اومتوک->길이목록[현재위치]) 개수 = مزى_اومتوک->길이목록[현재위치]; memcpy(اومتوک, مزى_اومتوک->اومتوک + 현재위치 * 512, 개수);
    مزى_اومتوک->상대창구번호 = مزى_اومتوک->접속번호들[현재위치]; مزى_اومتوک->جوړه_پته = مزى_اومتوک->주소목록[현재위치]; مزى_اومتوک->맨앞 = (현재위치 + 1) % 4; مزى_اومتوک->항목수--; return 개수;
}
unsigned 통신접속번호(int دوتنه_لاستى) { 통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); return !مزى_اومتوک ? 0 : مزى_اومتوک->پيوستون_مهار ? مزى_اومتوک->پيوستون_مهار->local_port : مزى_اومتوک->전문제어 ? مزى_اومتوک->전문제어->local_port : 0; }
unsigned 상대접속번호(int دوتنه_لاستى) { 통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); return مزى_اومتوک ? مزى_اومتوک->상대창구번호 : 0; }
uint32_t 상대통신주소(int دوتنه_لاستى) { 통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); return مزى_اومتوک ? مزى_اومتوک->جوړه_پته : 0; }
void بندول_جال(int دوتنه_لاستى) {
    통신끝점 *مزى_اومتوک = 얻기(دوتنه_لاستى); if (!مزى_اومتوک) return;
    if (مزى_اومتوک->수신창구) for (int 순번 = 0; 순번 < 32; ++순번) if (통신끝점들[순번].유형 && 통신끝점들[순번].대기중 == دوتنه_لاستى) بندول_جال(순번);
    if (مزى_اومتوک->پيوستون_مهار) {
        tcp_arg(مزى_اومتوک->پيوستون_مهار, 0); if (مزى_اومتوک->수신창구) tcp_accept(مزى_اومتوک->پيوستون_مهار, 0); else { tcp_recv(مزى_اومتوک->پيوستون_مهار, 0); tcp_err(مزى_اومتوک->پيوستون_مهار, 0); }
        if (tcp_close(مزى_اومتوک->پيوستون_مهار) != ERR_OK) tcp_abort(مزى_اومتوک->پيوستون_مهار);
    }
    if (مزى_اومتوک->전문제어) udp_remove(مزى_اومتوک->전문제어); مزى_اومتوک->유형 = 0;
}
void 통신망살피기(void) {
    if (!준비됨 || 살피는중) return; 살피는중 = 1;
    if(유선사용)유선망살피기(&پيوستون_وزله);
    for (unsigned 처리한도 = 0; !유선사용 && 처리한도 < 4096 && (기계저장기(보조장치 + 0x54) & 1); 처리한도++) {
        unsigned 문자값 = 기계저장기(보조장치 + 0x40) & 255;
        if (문자값 == 192) {
            if (수신사용량 && !수신오류 && !수신탈출) {
                struct pbuf *자료위치 = pbuf_alloc(PBUF_RAW, 수신사용량, PBUF_POOL);
                if (자료위치) { 받은전문수++; 받은바이트수 += 수신사용량; pbuf_take(자료위치, 수신자료, 수신사용량); if (پيوستون_وزله.input(자료위치, &پيوستون_وزله) != ERR_OK) { 버린전문수++; pbuf_free(자료위치); } }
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
    netif_poll(&پيوستون_وزله); sys_check_timeouts(); 파일전송살피기(); 원격살피기();
    for (unsigned 처리한도 = 0; 처리한도 < 4096 && 송신개수 && (기계저장기(보조장치 + 0x54) & 0x20); 처리한도++) {
        기계저장기(보조장치 + 0x40) = 송신자료[송신앞자리]; 송신앞자리 = (송신앞자리 + 1) % sizeof(송신자료); 송신개수--;
    }
    살피는중 = 0;
}

/* امستنې·조회는 lwIP의 실제 인터페이스와 پاى_ټکى 표를 사용한다. */
uint32_t 망상태읽기(unsigned ننوت_ارزښت, unsigned لړیال) {
    if(ننوت_ارزښت==20)return 유선사용;
    if(ننوت_ارزښت==21)return 준비됨&&netif_is_link_up(&پيوستون_وزله);
    if(ننوت_ارزښت==22)return 유선사용?유선망집계(5):0;
    if (!준비됨) return 0;
    if(유선사용&&ننوت_ارزښت>=4&&ننوت_ارزښت<=8)return 유선망집계(ننوت_ارزښت-4);
    if (ننوت_ارزښت == 0) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_addr(&پيوستون_وزله)));
    if (ننوت_ارزښت == 1) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_netmask(&پيوستون_وزله)));
    if (ننوت_ارزښت == 2) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_gw(&پيوستون_وزله)));
    if (ننوت_ارزښت == 3) return netif_is_up(&پيوستون_وزله) != 0;
    if (ننوت_ارزښت == 4) return 받은전문수;
    if (ننوت_ارزښت == 5) return 보낸전문수;
    if (ننوت_ارزښت == 6) return 받은바이트수;
    if (ننوت_ارزښت == 7) return 보낸바이트수;
    if (ننوت_ارزښت == 8) return 버린전문수;
    if (ننوت_ارزښت == 9) return 송신개수;
    if (لړیال >= 32) return 0;
    통신끝점 *پاى_ټکى = &통신끝점들[لړیال];
    if (ننوت_ارزښت == 10) return پاى_ټکى->유형;
    if (!پاى_ټکى->유형) return 0;
    if (ننوت_ارزښت == 11) return 통신접속번호(لړیال);
    if (ننوت_ارزښت == 12) return پاى_ټکى->جوړه_پته;
    if (ننوت_ارزښت == 13) return پاى_ټکى->상대창구번호;
    if (ننوت_ارزښت == 14) return پاى_ټکى->수신창구 ? 1 : پاى_ټکى->دوتنه_پاى ? 3 : پاى_ټکى->تېروتنه ? 4 : پاى_ټکى->연결됨 ? 2 : 0;
    if (ننوت_ارزښت == 15) return پاى_ټکى->항목수;
    if (ننوت_ارزښت == 16) {
        const ip_addr_t *پته = پاى_ټکى->유형 == 1 && پاى_ټکى->پيوستون_مهار ? &پاى_ټکى->پيوستون_مهار->local_ip :
            پاى_ټکى->유형 == 2 && پاى_ټکى->전문제어 ? &پاى_ټکى->전문제어->local_ip : 0;
        return پته ? lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(پته))) : 0;
    }
    return 0;
}

int سازول_جال(unsigned چار, uint32_t پته, uint32_t وربوزۍ_ارزښت, uint32_t ورلار_ارزښت) {
    if (!준비됨) return -100;
    if (چار == 1) { netif_set_up(&پيوستون_وزله); return 0; }
    if (چار == 2) { netif_set_down(&پيوستون_وزله); return 0; }
    if (چار != 0) return -22;
    /* 유니캐스트 IPv4, 연속 وربوزۍ_ارزښت, 같은 망의 선택적 تلواله_ارزښت ورلار_ارزښت. */
    uint32_t 뒤집은가림 = ~وربوزۍ_ارزښت;
    if (!وربوزۍ_ارزښت || (뒤집은가림 & (뒤집은가림 + 1)) || !پته || (پته >> 24) == 127 ||
        (پته >> 24) == 0 || (پته >> 28) >= 14 ||
        (뒤집은가림 > 1 && (!(پته & 뒤집은가림) || (پته & 뒤집은가림) == 뒤집은가림)) ||
        (ورلار_ارزښت && ((ورلار_ارزښت & وربوزۍ_ارزښت) != (پته & وربوزۍ_ارزښت) || ورلار_ارزښت == پته || (ورلار_ارزښت >> 28) >= 14 ||
         (뒤집은가림 > 1 && (!(ورلار_ارزښت & 뒤집은가림) || (ورلار_ارزښت & 뒤집은가림) == 뒤집은가림))))) return -22;
    /* 기존 연결을 پته 변경으로 몰래 끊지 않는다. */
    for (unsigned لړیال = 0; لړیال < 32; لړیال++) if (통신끝점들[لړیال].유형 &&
        !(통신끝점들[لړیال].수신창구 && 통신끝점들[لړیال].پيوستون_مهار && ip_addr_isany(&통신끝점들[لړیال].پيوستون_مهار->local_ip))) return -16;
    if(유선사용)dhcp_stop(&پيوستون_وزله);
    ip4_addr_t 새주소, 새가림, 새관문;
    ip4_addr_set_u32(&새주소, lwip_htonl(پته)); ip4_addr_set_u32(&새가림, lwip_htonl(وربوزۍ_ارزښت)); ip4_addr_set_u32(&새관문, lwip_htonl(ورلار_ارزښت));
    netif_set_addr(&پيوستون_وزله, &새주소, &새가림, &새관문);
    return 0;
}

static struct raw_pcb *응답끝점;
static uint32_t 시험주소, 시험시각, 응답시간;
static unsigned 시험순서, 시험식별자, 응답차례;
static int 응답상태;
static u8_t 응답받음(void *인수, struct raw_pcb *پاى_ټکى, struct pbuf *اومتوک, const ip_addr_t *پته) {
    (void)인수; (void)پاى_ټکى;
    unsigned char 머리[20], 응답[16];
    if (응답상태 != -11 || اومتوک->tot_len < 36 ||
        lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(پته))) != 시험주소 || pbuf_copy_partial(اومتوک, 머리, 20, 0) != 20) return 0;
    unsigned 머리크기 = (머리[0] & 15) * 4;
    if ((머리[0] >> 4) != 4 || 머리크기 < 20 || اومتوک->tot_len < 머리크기 + 16 ||
        pbuf_copy_partial(اومتوک, 응답, 16, 머리크기) != 16 || 응답[0] || 응답[1] ||
        (((unsigned)응답[4] << 8) | 응답[5]) != 시험식별자 ||
        (((unsigned)응답[6] << 8) | 응답[7]) != 시험순서 ||
        응답[8] != 'J' || 응답[9] != 'K' || 응답[10] != 'O' || 응답[11] != 'S' ||
        (((uint32_t)응답[12] << 24) | ((uint32_t)응답[13] << 16) | ((uint32_t)응답[14] << 8) | 응답[15]) != 시험시각) return 0;
    /* raw callback precedes icmp_input: verify the complete ICMP checksum. */
    if (pbuf_remove_header(اومتوک, 머리크기)) return 0;
    if (inet_chksum_pbuf(اومتوک)) { pbuf_add_header(اومتوک, 머리크기); return 0; }
    응답시간 = (uint32_t)보드밀리초() - 시험시각; 응답차례 = 머리[8]; 응답상태 = 0;
    pbuf_free(اومتوک); return 1;
}
int 응답시험시작(uint32_t پته, unsigned اڼن_اوډون_ارزښت) {
    if (!준비됨 || !netif_is_up(&پيوستون_وزله)) return -100;
    if (!پته || (پته >> 28) >= 14 || پته == 0xffffffffu) return -22;
    if (!응답끝점) { 응답끝점 = raw_new(IP_PROTO_ICMP); if (!응답끝점) return -12; raw_recv(응답끝점, 응답받음, 0); }
    시험주소 = پته; 시험순서 = اڼن_اوډون_ارزښت & 65535; 시험식별자 = (시험식별자 + 1) & 65535;
    시험시각 = 보드밀리초(); 응답상태 = -11; 응답시간 = 응답차례 = 0;
    unsigned char اومتوک[32] = {8,0,0,0};
    اومتوک[4] = 시험식별자 >> 8; اومتوک[5] = 시험식별자; اومتوک[6] = 시험순서 >> 8; اومتوک[7] = 시험순서;
    اومتوک[8]='J'; اومتوک[9]='K'; اومتوک[10]='O'; اومتوک[11]='S';
    اومتوک[12]=시험시각 >> 24; اومتوک[13]=시험시각 >> 16; اومتوک[14]=시험시각 >> 8; اومتوک[15]=시험시각;
    for (unsigned 자리 = 16; 자리 < sizeof(اومتوک); 자리++) اومتوک[자리] = 자리;
    uint16_t 확인합 = inet_chksum(اومتوک, sizeof(اومتوک)); memcpy(اومتوک + 2, &확인합, 2);
    struct pbuf *전문 = pbuf_alloc(PBUF_IP, sizeof(اومتوک), PBUF_RAM); if (!전문) return -12;
    pbuf_take(전문, اومتوک, sizeof(اومتوک)); ip_addr_t 목적지; ip_addr_set_ip4_u32(&목적지, lwip_htonl(پته));
    err_t 처리값 = raw_sendto(응답끝점, 전문, &목적지); pbuf_free(전문);
    if (처리값) 응답상태 = 오류번호(처리값);
    return 처리값 ? 응답상태 : 0;
}
int 응답시험읽기(unsigned ننوت_ارزښت) {
    통신망살피기();
    return ننوت_ارزښت == 0 ? 응답상태 : ننوت_ارزښت == 1 ? (int)응답시간 : ننوت_ارزښت == 2 ? (int)응답차례 : -22;
}

extern __typeof__(بندول_جال) net_close __attribute__((alias("بندول_جال")));
extern __typeof__(망연결받기) net_accept __attribute__((alias("망연결받기")));
extern __typeof__(망연결하기) net_connect __attribute__((alias("망연결하기")));
extern __typeof__(망주소묶기) net_bind __attribute__((alias("망주소묶기")));
extern __typeof__(상대접속번호) net_peer_port __attribute__((alias("상대접속번호")));
extern __typeof__(상대통신주소) net_peer_address __attribute__((alias("상대통신주소")));
extern __typeof__(연결기다리기) net_listen __attribute__((alias("연결기다리기")));
extern __typeof__(전문받기) net_recvfrom __attribute__((alias("전문받기")));
extern __typeof__(전문보내기) net_sendto __attribute__((alias("전문보내기")));
extern __typeof__(통신끝점만들기) net_socket __attribute__((alias("통신끝점만들기")));
extern __typeof__(통신망살피기) network_poll __attribute__((alias("통신망살피기")));
extern __typeof__(통신망준비) network_init __attribute__((alias("통신망준비")));
extern __typeof__(통신쓰기) net_write __attribute__((alias("통신쓰기")));
extern __typeof__(통신읽기) net_read __attribute__((alias("통신읽기")));
extern __typeof__(통신접속번호) net_port __attribute__((alias("통신접속번호")));
extern __typeof__(통신주소재사용) net_reuse __attribute__((alias("통신주소재사용")));
