#include "../명명/기계연결이름.h"
/* lwIP runs in the bare-metal kernel. The second UART transports RFC 1055 SLIP. */
#include "ማሕበራዊ_ኔትወርክ_ድርደራ.h"
#include "string.h"
#include "lwip/init.h"
#include "lwip/netif.h"
#include "lwip/ip4.h"
#include "lwip/tcp.h"
#include "lwip/udp.h"
#include "lwip/timeouts.h"
#include "lwip/raw.h"
#include "lwip/inet_chksum.h"
#include "../ርሑቕ_ዋጋ/ርሑቕ_ዋጋ.h"
#include "유선망.h"
#include "netif/ethernet.h"
#include "lwip/dhcp.h"
#define 기계저장기(첫째값) (*(volatile uint32_t *)(uintptr_t)(첫째값))
#define 보조장치 0xfe215000ul
extern uintptr_t 보드밀리초(void);
static struct netif ርክብ_መሳርሒ;
static int 준비됨, 살피는중;
static int 유선사용;
static unsigned 수신사용량, 수신탈출, 수신오류;
static unsigned char 수신자료[1600];
static unsigned char 송신자료[32768];
static unsigned 송신앞자리, 송신개수;
static uint32_t 받은전문수, 보낸전문수, 받은바이트수, 보낸바이트수, 버린전문수;
typedef struct {
    int ዓይነት_መደብ, 수신창구, 대기중, 연결됨, ፋይል_ኣቑም, ጌጋ;
    struct tcp_pcb *ርክብ_ቁጽጽር;
    struct udp_pcb *전문제어;
    unsigned 맨앞, 항목수;
    unsigned char ሓበሬታ[4096];
    unsigned 길이목록[4], 접속번호들[4], 상대창구번호;
    uint32_t 주소목록[4], መዘና_ኣድራሻ;
} 통신끝점;
static 통신끝점 통신끝점들[32];
u32_t sys_now(void) { return (u32_t)보드밀리초(); }
static int 오류번호(err_t 보조항목) {
    return 보조항목 == ERR_MEM || 보조항목 == ERR_BUF || 보조항목 == ERR_WOULDBLOCK ? -11 : 보조항목 == ERR_USE ? -98 :
        보조항목 == ERR_RTE ? -101 : 보조항목 == ERR_RST ? -104 : 보조항목 == ERR_CONN ? -107 : 보조항목 == ERR_TIMEOUT ? -110 : -5;
}
static 통신끝점 *얻기(int ፋይል_መትሓዚ) { return ፋይል_መትሓዚ >= 0 && ፋይል_መትሓዚ < 32 && 통신끝점들[ፋይል_መትሓዚ].ዓይነት_መደብ ? &통신끝점들[ፋይል_መትሓዚ] : 0; }
static int 예약하기(int ዓይነት_መደብ) {
    for (int 순번 = 0; 순번 < 32; ++순번) if (!통신끝점들[순번].ዓይነት_መደብ) {
        memset(&통신끝점들[순번], 0, sizeof(통신끝점)); 통신끝점들[순번].ዓይነት_መደብ = ዓይነት_መደብ; 통신끝점들[순번].대기중 = -1; return 순번;
    }
    return -24;
}
static void 내보내기(unsigned ኮድ_ፊደል) { 송신자료[(송신앞자리 + 송신개수++) % sizeof(송신자료)] = ኮድ_ፊደል; }
static err_t 출력결과(struct netif *개수, struct pbuf *자료위치, const ip4_addr_t *ኣድራሻ) {
    (void)개수; (void)ኣድራሻ;
    if (자료위치->tot_len > 1500 || 송신개수 + 2 * 자료위치->tot_len + 2 > sizeof(송신자료)) return ERR_MEM;
    내보내기(192);
    for (struct pbuf *다음위치 = 자료위치; 다음위치; 다음위치 = 다음위치->next) for (unsigned 순번 = 0; 순번 < 다음위치->len; 순번++) {
        unsigned ኮድ_ፊደል = ((unsigned char *)다음위치->payload)[순번];
        if (ኮድ_ፊደል == 192 || ኮድ_ፊደል == 219) { 내보내기(219); 내보내기(ኮድ_ፊደል == 192 ? 220 : 221); } else 내보내기(ኮድ_ፊደል);
    }
    내보내기(192); 보낸전문수++; 보낸바이트수 += 자료위치->tot_len; return ERR_OK;
}
static err_t ኣዳልው_ግዜ_ስራሕ_ናይ_ሓባር_ቛንቛ(struct netif *개수) { 개수->name[0] = 's'; 개수->name[1] = 'l'; 개수->mtu = 1500; 개수->output = 출력결과; return ERR_OK; }
void ኣዳልው_ማሕበራዊ_ኔትወርክ(void) {
    if (준비됨) return;
    /* UART1 AUX. On real hardware this needs its own pin routing/SLIP link. */
    기계저장기(보조장치 + 4) |= 1; 기계저장기(보조장치 + 0x60) = 0; 기계저장기(보조장치 + 0x44) = 0;
    기계저장기(보조장치 + 0x48) = 0xc6; 기계저장기(보조장치 + 0x4c) = 3; 기계저장기(보조장치 + 0x68) = 270; 기계저장기(보조장치 + 0x60) = 3;
    lwip_init();
    ip4_addr_t ናይ_መርበብ_ኣድራሻ, 가림값, 관문주소;
    유선사용=유선장치있음();
    ip4_addr_set_u32(&ናይ_መርበብ_ኣድራሻ, lwip_htonl(IP_CONFIG_IP));
    ip4_addr_set_u32(&가림값, lwip_htonl(IP_CONFIG_NETMASK));
    ip4_addr_set_u32(&관문주소, lwip_htonl(IP_CONFIG_GATEWAY));
    if(!netif_add(&ርክብ_መሳርሒ, &ናይ_መርበብ_ኣድራሻ, &가림값, &관문주소, 0, 유선사용?유선망준비:ኣዳልው_ግዜ_ስራሕ_ናይ_ሓባር_ቛንቛ, 유선사용?ethernet_input:ip4_input))return;
    netif_set_default(&ርክብ_መሳርሒ); netif_set_up(&ርክብ_መሳርሒ);if(!유선사용)netif_set_link_up(&ርክብ_መሳርሒ); 준비됨 = 1;
    ኣዳልው_ርሑቕ();
}
static err_t 수신됨(void *부가인수, struct tcp_pcb *통신제어블록, struct pbuf *자료위치, err_t ጌጋ) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 부가인수; (void)통신제어블록; (void)ጌጋ;
    if (!자료위치) { ሕብረ_ቁምፊ_ሓበሬታ->ፋይል_ኣቑም = 1; return ERR_OK; }
    if (자료위치->tot_len > sizeof(ሕብረ_ቁምፊ_ሓበሬታ->ሓበሬታ) - ሕብረ_ቁምፊ_ሓበሬታ->항목수) return ERR_MEM;
    unsigned 현재위치 = (ሕብረ_ቁምፊ_ሓበሬታ->맨앞 + ሕብረ_ቁምፊ_ሓበሬታ->항목수) % sizeof(ሕብረ_ቁምፊ_ሓበሬታ->ሓበሬታ);
    for (struct pbuf *다음위치 = 자료위치; 다음위치; 다음위치 = 다음위치->next) for (unsigned 순번 = 0; 순번 < 다음위치->len; 순번++) {
        ሕብረ_ቁምፊ_ሓበሬታ->ሓበሬታ[현재위치] = ((unsigned char *)다음위치->payload)[순번]; 현재위치 = (현재위치 + 1) % sizeof(ሕብረ_ቁምፊ_ሓበሬታ->ሓበሬታ);
    }
    ሕብረ_ቁምፊ_ሓበሬታ->항목수 += 자료위치->tot_len; pbuf_free(자료위치); return ERR_OK;
}
static void 실패여부(void *부가인수, err_t ጌጋ) { 통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 부가인수; ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር = 0; ሕብረ_ቁምፊ_ሓበሬታ->ጌጋ = 오류번호(ጌጋ); }
static void 되부름목록(통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ) { tcp_arg(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, ሕብረ_ቁምፊ_ሓበሬታ); tcp_recv(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, 수신됨); tcp_err(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, 실패여부); }
static err_t 연결됨(void *부가인수, struct tcp_pcb *통신제어블록, err_t ጌጋ) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 부가인수; (void)통신제어블록; if (ጌጋ) ሕብረ_ቁምፊ_ሓበሬታ->ጌጋ = 오류번호(ጌጋ); else ሕብረ_ቁምፊ_ሓበሬታ->연결됨 = 1; return ERR_OK;
}
static err_t 연결받음(void *부가인수, struct tcp_pcb *통신제어블록, err_t ጌጋ) {
    통신끝점 *부모항목 = 부가인수; if (ጌጋ) return ጌጋ;
    int ፋይል_መትሓዚ = 예약하기(1); if (ፋይል_መትሓዚ < 0) return ERR_MEM;
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = &통신끝점들[ፋይል_መትሓዚ]; ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር = 통신제어블록; ሕብረ_ቁምፊ_ሓበሬታ->연결됨 = 1; ሕብረ_ቁምፊ_ሓበሬታ->대기중 = (int)(부모항목 - 통신끝점들);
    ሕብረ_ቁምፊ_ሓበሬታ->መዘና_ኣድራሻ = lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(&통신제어블록->remote_ip))); ሕብረ_ቁምፊ_ሓበሬታ->상대창구번호 = 통신제어블록->remote_port;
    되부름목록(ሕብረ_ቁምፊ_ሓበሬታ); return ERR_OK;
}
static void 전문(void *부가인수, struct udp_pcb *통신제어블록, struct pbuf *자료위치, const ip_addr_t *ኣድራሻ, u16_t 접속번호) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 부가인수; (void)통신제어블록;
    if (ሕብረ_ቁምፊ_ሓበሬታ->항목수 < 4 && 자료위치->tot_len <= 512) {
        unsigned 자리 = (ሕብረ_ቁምፊ_ሓበሬታ->맨앞 + ሕብረ_ቁምፊ_ሓበሬታ->항목수) % 4;
        pbuf_copy_partial(자료위치, ሕብረ_ቁምፊ_ሓበሬታ->ሓበሬታ + 자리 * 512, 자료위치->tot_len, 0);
        ሕብረ_ቁምፊ_ሓበሬታ->길이목록[자리] = 자료위치->tot_len; ሕብረ_ቁምፊ_ሓበሬታ->접속번호들[자리] = 접속번호;
        ሕብረ_ቁምፊ_ሓበሬታ->주소목록[자리] = lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(ኣድራሻ))); ሕብረ_ቁምፊ_ሓበሬታ->항목수++;
    }
    pbuf_free(자료위치);
}
int 통신끝점만들기(int ዓይነት_መደብ) {
    if (!준비됨) return -100;
    if (ዓይነት_መደብ != 1 && ዓይነት_መደብ != 2) return -93;
    int ፋይል_መትሓዚ = 예약하기(ዓይነት_መደብ); if (ፋይል_መትሓዚ < 0) return ፋይል_መትሓዚ;
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = &통신끝점들[ፋይል_መትሓዚ];
    if (ዓይነት_መደብ == 1) { ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር = tcp_new(); if (ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር) 되부름목록(ሕብረ_ቁምፊ_ሓበሬታ); }
    else { ሕብረ_ቁምፊ_ሓበሬታ->전문제어 = udp_new(); if (ሕብረ_ቁምፊ_ሓበሬታ->전문제어) udp_recv(ሕብረ_ቁምፊ_ሓበሬታ->전문제어, 전문, ሕብረ_ቁምፊ_ሓበሬታ); }
    if (!ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር && !ሕብረ_ቁምፊ_ሓበሬታ->전문제어) { ሕብረ_ቁምፊ_ሓበሬታ->ዓይነት_መደብ = 0; return -12; } return ፋይል_መትሓዚ;
}
int 망주소묶기(int ፋይል_መትሓዚ, uint32_t ኣድራሻ, unsigned 접속번호) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); if (!ሕብረ_ቁምፊ_ሓበሬታ) return -9;
    if (접속번호 > 65535 || (ኣድራሻ && ኣድራሻ != lwip_ntohl(ip4_addr_get_u32(netif_ip4_addr(&ርክብ_መሳርሒ))) && ኣድራሻ != 0x7f000001)) return -99;
    ip_addr_t ናይ_መርበብ_ኣድራሻ; ip_addr_set_ip4_u32(&ናይ_መርበብ_ኣድራሻ, lwip_htonl(ኣድራሻ));
    err_t 보조항목 = ሕብረ_ቁምፊ_ሓበሬታ->ዓይነት_መደብ == 1 ? tcp_bind(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, &ናይ_መርበብ_ኣድራሻ, 접속번호) : udp_bind(ሕብረ_ቁምፊ_ሓበሬታ->전문제어, &ናይ_መርበብ_ኣድራሻ, 접속번호); return 보조항목 ? 오류번호(보조항목) : 0;
}
void 통신주소재사용(int ፋይል_መትሓዚ) { 통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); if (ሕብረ_ቁምፊ_ሓበሬታ && ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር) ip_set_option(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, SOF_REUSEADDR); }
int 연결기다리기(int ፋይል_መትሓዚ) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); if (!ሕብረ_ቁምፊ_ሓበሬታ || ሕብረ_ቁምፊ_ሓበሬታ->ዓይነት_መደብ != 1) return -9;
    if (ሕብረ_ቁምፊ_ሓበሬታ->수신창구) return 0;
    err_t 보조항목; struct tcp_pcb *통신제어블록 = tcp_listen_with_backlog_and_err(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, 4, &보조항목);
    if (!통신제어블록) return 오류번호(보조항목); ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር = 통신제어블록; ሕብረ_ቁምፊ_ሓበሬታ->수신창구 = 1; tcp_arg(통신제어블록, ሕብረ_ቁምፊ_ሓበሬታ); tcp_accept(통신제어블록, 연결받음); return 0;
}
int 망연결하기(int ፋይል_መትሓዚ, uint32_t ኣድራሻ, unsigned 접속번호) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); if (!ሕብረ_ቁምፊ_ሓበሬታ || ሕብረ_ቁምፊ_ሓበሬታ->ዓይነት_መደብ != 1) return -9;
    if (ሕብረ_ቁምፊ_ሓበሬታ->ጌጋ) return ሕብረ_ቁምፊ_ሓበሬታ->ጌጋ;
    if (ሕብረ_ቁምፊ_ሓበሬታ->연결됨) return 0;
    if (ሕብረ_ቁምፊ_ሓበሬታ->상대창구번호) return -115;
    if (!접속번호 || 접속번호 > 65535 || !ኣድራሻ) return -22;
    ip_addr_t ናይ_መርበብ_ኣድራሻ; ip_addr_set_ip4_u32(&ናይ_መርበብ_ኣድራሻ, lwip_htonl(ኣድራሻ));
    ሕብረ_ቁምፊ_ሓበሬታ->መዘና_ኣድራሻ = ኣድራሻ; ሕብረ_ቁምፊ_ሓበሬታ->상대창구번호 = 접속번호;
    err_t 보조항목 = tcp_connect(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, &ናይ_መርበብ_ኣድራሻ, 접속번호, 연결됨); return 보조항목 ? 오류번호(보조항목) : -115;
}
int 망연결받기(int ፋይል_መትሓዚ) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); if (!ሕብረ_ቁምፊ_ሓበሬታ || !ሕብረ_ቁምፊ_ሓበሬታ->수신창구) return -22;
    for (int 순번 = 0; 순번 < 32; 순번++) if (통신끝점들[순번].ዓይነት_መደብ == 1 && 통신끝점들[순번].대기중 == ፋይል_መትሓዚ) { 통신끝점들[순번].대기중 = -1; return 순번; }
    return -11;
}
int 통신읽기(int ፋይል_መትሓዚ, void *ሓበሬታ, unsigned 개수) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); if (!ሕብረ_ቁምፊ_ሓበሬታ || ሕብረ_ቁምፊ_ሓበሬታ->ዓይነት_መደብ != 1) return -9;
    if (!개수) return 0; if (!ሕብረ_ቁምፊ_ሓበሬታ->항목수) return ሕብረ_ቁምፊ_ሓበሬታ->ጌጋ ? ሕብረ_ቁምፊ_ሓበሬታ->ጌጋ : ሕብረ_ቁምፊ_ሓበሬታ->ፋይል_ኣቑም ? 0 : -11;
    if (개수 > ሕብረ_ቁምፊ_ሓበሬታ->항목수) 개수 = ሕብረ_ቁምፊ_ሓበሬታ->항목수;
    for (unsigned 순번 = 0; 순번 < 개수; 순번++) { ((unsigned char *)ሓበሬታ)[순번] = ሕብረ_ቁምፊ_ሓበሬታ->ሓበሬታ[ሕብረ_ቁምፊ_ሓበሬታ->맨앞]; ሕብረ_ቁምፊ_ሓበሬታ->맨앞 = (ሕብረ_ቁምፊ_ሓበሬታ->맨앞 + 1) % sizeof(ሕብረ_ቁምፊ_ሓበሬታ->ሓበሬታ); }
    ሕብረ_ቁምፊ_ሓበሬታ->항목수 -= 개수; if (ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር) tcp_recved(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, 개수); return 개수;
}
int 통신쓰기(int ፋይል_መትሓዚ, const void *ሓበሬታ, unsigned 개수) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); if (!ሕብረ_ቁምፊ_ሓበሬታ || ሕብረ_ቁምፊ_ሓበሬታ->ዓይነት_መደብ != 1) return -9;
    if (ሕብረ_ቁምፊ_ሓበሬታ->ጌጋ) return ሕብረ_ቁምፊ_ሓበሬታ->ጌጋ; if (!ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር || !ሕብረ_ቁምፊ_ሓበሬታ->연결됨) return -107;
    if (!개수) return 0; if (개수 > tcp_sndbuf(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር)) 개수 = tcp_sndbuf(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር);
    if (!개수) return -11; if (개수 > 1024) 개수 = 1024;
    err_t 보조항목 = tcp_write(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, ሓበሬታ, 개수, TCP_WRITE_FLAG_COPY); if (보조항목) return 오류번호(보조항목);
    tcp_output(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር); return 개수;
}
int 전문보내기(int ፋይል_መትሓዚ, const void *ሓበሬታ, unsigned 개수, uint32_t ኣድራሻ, unsigned 접속번호) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); if (!ሕብረ_ቁምፊ_ሓበሬታ || ሕብረ_ቁምፊ_ሓበሬታ->ዓይነት_መደብ != 2) return -9;
    if (개수 > 512) return -90; if (!접속번호 || 접속번호 > 65535) return -22;
    struct pbuf *자료위치 = pbuf_alloc(PBUF_TRANSPORT, 개수, PBUF_RAM); if (!자료위치) return -11;
    pbuf_take(자료위치, ሓበሬታ, 개수); ip_addr_t ናይ_መርበብ_ኣድራሻ; ip_addr_set_ip4_u32(&ናይ_መርበብ_ኣድራሻ, lwip_htonl(ኣድራሻ));
    err_t 보조항목 = udp_sendto(ሕብረ_ቁምፊ_ሓበሬታ->전문제어, 자료위치, &ናይ_መርበብ_ኣድራሻ, 접속번호); pbuf_free(자료위치); return 보조항목 ? 오류번호(보조항목) : (int)개수;
}
int 전문받기(int ፋይል_መትሓዚ, void *ሓበሬታ, unsigned 개수) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); if (!ሕብረ_ቁምፊ_ሓበሬታ || ሕብረ_ቁምፊ_ሓበሬታ->ዓይነት_መደብ != 2) return -9;
    if (!ሕብረ_ቁምፊ_ሓበሬታ->항목수) return -11; unsigned 현재위치 = ሕብረ_ቁምፊ_ሓበሬታ->맨앞;
    if (개수 > ሕብረ_ቁምፊ_ሓበሬታ->길이목록[현재위치]) 개수 = ሕብረ_ቁምፊ_ሓበሬታ->길이목록[현재위치]; memcpy(ሓበሬታ, ሕብረ_ቁምፊ_ሓበሬታ->ሓበሬታ + 현재위치 * 512, 개수);
    ሕብረ_ቁምፊ_ሓበሬታ->상대창구번호 = ሕብረ_ቁምፊ_ሓበሬታ->접속번호들[현재위치]; ሕብረ_ቁምፊ_ሓበሬታ->መዘና_ኣድራሻ = ሕብረ_ቁምፊ_ሓበሬታ->주소목록[현재위치]; ሕብረ_ቁምፊ_ሓበሬታ->맨앞 = (현재위치 + 1) % 4; ሕብረ_ቁምፊ_ሓበሬታ->항목수--; return 개수;
}
unsigned 통신접속번호(int ፋይል_መትሓዚ) { 통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); return !ሕብረ_ቁምፊ_ሓበሬታ ? 0 : ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር ? ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር->local_port : ሕብረ_ቁምፊ_ሓበሬታ->전문제어 ? ሕብረ_ቁምፊ_ሓበሬታ->전문제어->local_port : 0; }
unsigned 상대접속번호(int ፋይል_መትሓዚ) { 통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); return ሕብረ_ቁምፊ_ሓበሬታ ? ሕብረ_ቁምፊ_ሓበሬታ->상대창구번호 : 0; }
uint32_t 상대통신주소(int ፋይል_መትሓዚ) { 통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); return ሕብረ_ቁምፊ_ሓበሬታ ? ሕብረ_ቁምፊ_ሓበሬታ->መዘና_ኣድራሻ : 0; }
void ዕጸው_ማሕበራዊ_ኔትወርክ(int ፋይል_መትሓዚ) {
    통신끝점 *ሕብረ_ቁምፊ_ሓበሬታ = 얻기(ፋይል_መትሓዚ); if (!ሕብረ_ቁምፊ_ሓበሬታ) return;
    if (ሕብረ_ቁምፊ_ሓበሬታ->수신창구) for (int 순번 = 0; 순번 < 32; ++순번) if (통신끝점들[순번].ዓይነት_መደብ && 통신끝점들[순번].대기중 == ፋይል_መትሓዚ) ዕጸው_ማሕበራዊ_ኔትወርክ(순번);
    if (ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር) {
        tcp_arg(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, 0); if (ሕብረ_ቁምፊ_ሓበሬታ->수신창구) tcp_accept(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, 0); else { tcp_recv(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, 0); tcp_err(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር, 0); }
        if (tcp_close(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር) != ERR_OK) tcp_abort(ሕብረ_ቁምፊ_ሓበሬታ->ርክብ_ቁጽጽር);
    }
    if (ሕብረ_ቁምፊ_ሓበሬታ->전문제어) udp_remove(ሕብረ_ቁምፊ_ሓበሬታ->전문제어); ሕብረ_ቁምፊ_ሓበሬታ->ዓይነት_መደብ = 0;
}
void 통신망살피기(void) {
    if (!준비됨 || 살피는중) return; 살피는중 = 1;
    if(유선사용)유선망살피기(&ርክብ_መሳርሒ);
    for (unsigned 처리한도 = 0; !유선사용 && 처리한도 < 4096 && (기계저장기(보조장치 + 0x54) & 1); 처리한도++) {
        unsigned ኮድ_ፊደል = 기계저장기(보조장치 + 0x40) & 255;
        if (ኮድ_ፊደል == 192) {
            if (수신사용량 && !수신오류 && !수신탈출) {
                struct pbuf *자료위치 = pbuf_alloc(PBUF_RAW, 수신사용량, PBUF_POOL);
                if (자료위치) { 받은전문수++; 받은바이트수 += 수신사용량; pbuf_take(자료위치, 수신자료, 수신사용량); if (ርክብ_መሳርሒ.input(자료위치, &ርክብ_መሳርሒ) != ERR_OK) { 버린전문수++; pbuf_free(자료위치); } }
                else 버린전문수++;
            }
            else if (수신사용량) 버린전문수++;
            수신사용량 = 수신오류 = 수신탈출 = 0;
        } else if (ኮድ_ፊደል == 219 && !수신탈출) 수신탈출 = 1;
        else {
            if (수신탈출) { if (ኮድ_ፊደል != 220 && ኮድ_ፊደል != 221) 수신오류 = 1; ኮድ_ፊደል = ኮድ_ፊደል == 220 ? 192 : 219; 수신탈출 = 0; }
            if (수신사용량 < sizeof(수신자료)) 수신자료[수신사용량++] = ኮድ_ፊደል; else 수신오류 = 1;
        }
    }
    netif_poll(&ርክብ_መሳርሒ); sys_check_timeouts(); 파일전송살피기(); 원격살피기();
    for (unsigned 처리한도 = 0; 처리한도 < 4096 && 송신개수 && (기계저장기(보조장치 + 0x54) & 0x20); 처리한도++) {
        기계저장기(보조장치 + 0x40) = 송신자료[송신앞자리]; 송신앞자리 = (송신앞자리 + 1) % sizeof(송신자료); 송신개수--;
    }
    살피는중 = 0;
}

/* ኣቀማምጣታት·조회는 lwIP의 ትኽክለኛ_ሓበሬታ 인터페이스와 ኣቑም_ነጥቢ 표를 사용한다. */
uint32_t 망상태읽기(unsigned ምእታው_ዋጋ, unsigned መሐበሪ) {
    if(ምእታው_ዋጋ==20)return 유선사용;
    if(ምእታው_ዋጋ==21)return 준비됨&&netif_is_link_up(&ርክብ_መሳርሒ);
    if(ምእታው_ዋጋ==22)return 유선사용?유선망집계(5):0;
    if (!준비됨) return 0;
    if(유선사용&&ምእታው_ዋጋ>=4&&ምእታው_ዋጋ<=8)return 유선망집계(ምእታው_ዋጋ-4);
    if (ምእታው_ዋጋ == 0) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_addr(&ርክብ_መሳርሒ)));
    if (ምእታው_ዋጋ == 1) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_netmask(&ርክብ_መሳርሒ)));
    if (ምእታው_ዋጋ == 2) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_gw(&ርክብ_መሳርሒ)));
    if (ምእታው_ዋጋ == 3) return netif_is_up(&ርክብ_መሳርሒ) != 0;
    if (ምእታው_ዋጋ == 4) return 받은전문수;
    if (ምእታው_ዋጋ == 5) return 보낸전문수;
    if (ምእታው_ዋጋ == 6) return 받은바이트수;
    if (ምእታው_ዋጋ == 7) return 보낸바이트수;
    if (ምእታው_ዋጋ == 8) return 버린전문수;
    if (ምእታው_ዋጋ == 9) return 송신개수;
    if (መሐበሪ >= 32) return 0;
    통신끝점 *ኣቑም_ነጥቢ = &통신끝점들[መሐበሪ];
    if (ምእታው_ዋጋ == 10) return ኣቑም_ነጥቢ->ዓይነት_መደብ;
    if (!ኣቑም_ነጥቢ->ዓይነት_መደብ) return 0;
    if (ምእታው_ዋጋ == 11) return 통신접속번호(መሐበሪ);
    if (ምእታው_ዋጋ == 12) return ኣቑም_ነጥቢ->መዘና_ኣድራሻ;
    if (ምእታው_ዋጋ == 13) return ኣቑም_ነጥቢ->상대창구번호;
    if (ምእታው_ዋጋ == 14) return ኣቑም_ነጥቢ->수신창구 ? 1 : ኣቑም_ነጥቢ->ፋይል_ኣቑም ? 3 : ኣቑም_ነጥቢ->ጌጋ ? 4 : ኣቑም_ነጥቢ->연결됨 ? 2 : 0;
    if (ምእታው_ዋጋ == 15) return ኣቑም_ነጥቢ->항목수;
    if (ምእታው_ዋጋ == 16) {
        const ip_addr_t *ኣድራሻ = ኣቑም_ነጥቢ->ዓይነት_መደብ == 1 && ኣቑም_ነጥቢ->ርክብ_ቁጽጽር ? &ኣቑም_ነጥቢ->ርክብ_ቁጽጽር->local_ip :
            ኣቑም_ነጥቢ->ዓይነት_መደብ == 2 && ኣቑም_ነጥቢ->전문제어 ? &ኣቑም_ነጥቢ->전문제어->local_ip : 0;
        return ኣድራሻ ? lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(ኣድራሻ))) : 0;
    }
    return 0;
}

int ኣቃንይ_ማሕበራዊ_ኔትወርክ(unsigned ስጉምቲ, uint32_t ኣድራሻ, uint32_t 가림, uint32_t 관문) {
    if (!준비됨) return -100;
    if (ስጉምቲ == 1) { netif_set_up(&ርክብ_መሳርሒ); return 0; }
    if (ስጉምቲ == 2) { netif_set_down(&ርክብ_መሳርሒ); return 0; }
    if (ስጉምቲ != 0) return -22;
    /* 유니캐스트 IPv4, 연속 가림, 같은 망의 선택적 ንቡር_ዋጋ 관문. */
    uint32_t 뒤집은가림 = ~가림;
    if (!가림 || (뒤집은가림 & (뒤집은가림 + 1)) || !ኣድራሻ || (ኣድራሻ >> 24) == 127 ||
        (ኣድራሻ >> 24) == 0 || (ኣድራሻ >> 28) >= 14 ||
        (뒤집은가림 > 1 && (!(ኣድራሻ & 뒤집은가림) || (ኣድራሻ & 뒤집은가림) == 뒤집은가림)) ||
        (관문 && ((관문 & 가림) != (ኣድራሻ & 가림) || 관문 == ኣድራሻ || (관문 >> 28) >= 14 ||
         (뒤집은가림 > 1 && (!(관문 & 뒤집은가림) || (관문 & 뒤집은가림) == 뒤집은가림))))) return -22;
    /* 기존 연결을 ኣድራሻ 변경으로 몰래 끊지 않는다. */
    for (unsigned መሐበሪ = 0; መሐበሪ < 32; መሐበሪ++) if (통신끝점들[መሐበሪ].ዓይነት_መደብ &&
        !(통신끝점들[መሐበሪ].수신창구 && 통신끝점들[መሐበሪ].ርክብ_ቁጽጽር && ip_addr_isany(&통신끝점들[መሐበሪ].ርክብ_ቁጽጽር->local_ip))) return -16;
    if(유선사용)dhcp_stop(&ርክብ_መሳርሒ);
    ip4_addr_t 새주소, 새가림, 새관문;
    ip4_addr_set_u32(&새주소, lwip_htonl(ኣድራሻ)); ip4_addr_set_u32(&새가림, lwip_htonl(가림)); ip4_addr_set_u32(&새관문, lwip_htonl(관문));
    netif_set_addr(&ርክብ_መሳርሒ, &새주소, &새가림, &새관문);
    return 0;
}

static struct raw_pcb *응답끝점;
static uint32_t 시험주소, 시험시각, 응답시간;
static unsigned 시험순서, 시험식별자, 응답차례;
static int 응답상태;
static u8_t 응답받음(void *인수, struct raw_pcb *ኣቑም_ነጥቢ, struct pbuf *ሓበሬታ, const ip_addr_t *ኣድራሻ) {
    (void)인수; (void)ኣቑም_ነጥቢ;
    unsigned char 머리[20], መልስ[16];
    if (응답상태 != -11 || ሓበሬታ->tot_len < 36 ||
        lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(ኣድራሻ))) != 시험주소 || pbuf_copy_partial(ሓበሬታ, 머리, 20, 0) != 20) return 0;
    unsigned ርእሲ_መጠን = (머리[0] & 15) * 4;
    if ((머리[0] >> 4) != 4 || ርእሲ_መጠን < 20 || ሓበሬታ->tot_len < ርእሲ_መጠን + 16 ||
        pbuf_copy_partial(ሓበሬታ, መልስ, 16, ርእሲ_መጠን) != 16 || መልስ[0] || መልስ[1] ||
        (((unsigned)መልስ[4] << 8) | መልስ[5]) != 시험식별자 ||
        (((unsigned)መልስ[6] << 8) | መልስ[7]) != 시험순서 ||
        መልስ[8] != 'J' || መልስ[9] != 'K' || መልስ[10] != 'O' || መልስ[11] != 'S' ||
        (((uint32_t)መልስ[12] << 24) | ((uint32_t)መልስ[13] << 16) | ((uint32_t)መልስ[14] << 8) | መልስ[15]) != 시험시각) return 0;
    /* raw callback precedes icmp_input: verify the complete ICMP checksum. */
    if (pbuf_remove_header(ሓበሬታ, ርእሲ_መጠን)) return 0;
    if (inet_chksum_pbuf(ሓበሬታ)) { pbuf_add_header(ሓበሬታ, ርእሲ_መጠን); return 0; }
    응답시간 = (uint32_t)보드밀리초() - 시험시각; 응답차례 = 머리[8]; 응답상태 = 0;
    pbuf_free(ሓበሬታ); return 1;
}
int 응답시험시작(uint32_t ኣድራሻ, unsigned ተርታ_ዋጋ) {
    if (!준비됨 || !netif_is_up(&ርክብ_መሳርሒ)) return -100;
    if (!ኣድራሻ || (ኣድራሻ >> 28) >= 14 || ኣድራሻ == 0xffffffffu) return -22;
    if (!응답끝점) { 응답끝점 = raw_new(IP_PROTO_ICMP); if (!응답끝점) return -12; raw_recv(응답끝점, 응답받음, 0); }
    시험주소 = ኣድራሻ; 시험순서 = ተርታ_ዋጋ & 65535; 시험식별자 = (시험식별자 + 1) & 65535;
    시험시각 = 보드밀리초(); 응답상태 = -11; 응답시간 = 응답차례 = 0;
    unsigned char ሓበሬታ[32] = {8,0,0,0};
    ሓበሬታ[4] = 시험식별자 >> 8; ሓበሬታ[5] = 시험식별자; ሓበሬታ[6] = 시험순서 >> 8; ሓበሬታ[7] = 시험순서;
    ሓበሬታ[8]='J'; ሓበሬታ[9]='K'; ሓበሬታ[10]='O'; ሓበሬታ[11]='S';
    ሓበሬታ[12]=시험시각 >> 24; ሓበሬታ[13]=시험시각 >> 16; ሓበሬታ[14]=시험시각 >> 8; ሓበሬታ[15]=시험시각;
    for (unsigned 자리 = 16; 자리 < sizeof(ሓበሬታ); 자리++) ሓበሬታ[자리] = 자리;
    uint16_t 확인합 = inet_chksum(ሓበሬታ, sizeof(ሓበሬታ)); memcpy(ሓበሬታ + 2, &확인합, 2);
    struct pbuf *전문 = pbuf_alloc(PBUF_IP, sizeof(ሓበሬታ), PBUF_RAM); if (!전문) return -12;
    pbuf_take(전문, ሓበሬታ, sizeof(ሓበሬታ)); ip_addr_t 목적지; ip_addr_set_ip4_u32(&목적지, lwip_htonl(ኣድራሻ));
    err_t 처리값 = raw_sendto(응답끝점, 전문, &목적지); pbuf_free(전문);
    if (처리값) 응답상태 = 오류번호(처리값);
    return 처리값 ? 응답상태 : 0;
}
int 응답시험읽기(unsigned ምእታው_ዋጋ) {
    통신망살피기();
    return ምእታው_ዋጋ == 0 ? 응답상태 : ምእታው_ዋጋ == 1 ? (int)응답시간 : ምእታው_ዋጋ == 2 ? (int)응답차례 : -22;
}

extern __typeof__(ኣዳልው_ማሕበራዊ_ኔትወርክ) network_init __attribute__((alias("ኣዳልው_ማሕበራዊ_ኔትወርክ")));
extern __typeof__(ዕጸው_ማሕበራዊ_ኔትወርክ) net_close __attribute__((alias("ዕጸው_ማሕበራዊ_ኔትወርክ")));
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
extern __typeof__(통신쓰기) net_write __attribute__((alias("통신쓰기")));
extern __typeof__(통신읽기) net_read __attribute__((alias("통신읽기")));
extern __typeof__(통신접속번호) net_port __attribute__((alias("통신접속번호")));
extern __typeof__(통신주소재사용) net_reuse __attribute__((alias("통신주소재사용")));
