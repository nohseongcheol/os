#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int tạoĐiểmCuối(int lượcĐồĐịaChỉ, int loạiMạng, int sốQuyƯớc);
int ràngBuộcĐịaChỉ(int bộMôTảTệp, const struct sockaddr *địaChỉ, socklen_t độDàiĐịaChỉ);
ssize_t gửiDữLiệuĐiệnDữLiệu(int bộMôTảTệp, const void *DữLiệu, size_t sốLượngByte, int cácThiếtLập,
               const struct sockaddr *địaChỉ, socklen_t độDàiĐịaChỉ);
ssize_t nhậnDữLiệuĐiệnDữLiệu(int bộMôTảTệp, void *DữLiệu, size_t sốLượngByte, int cácThiếtLập,
                 struct sockaddr *địaChỉ, socklen_t *độDàiĐịaChỉ);
int đọcĐịaChỉỔCắmMạng(int bộMôTảTệp, struct sockaddr *địaChỉ, socklen_t *độDàiĐịaChỉ);
int đổiCácThiếtLậpMạng(int bộMôTảTệp, int giáTrịTầng, int tênCácThiếtLập, const void *giáTrị, socklen_t độDàiGiáTrị);
int phânTíchCúPhápĐịaChỉMạng(int lượcĐồĐịaChỉ, const char *ChuỗiKýTự, void *địaChỉ);
const char *địaChỉMạngĐịnhDạng(int lượcĐồĐịaChỉ, const void *địaChỉ, char *ChuỗiKýTự, socklen_t giáTrịSứcChứa);
uint16_t ngắnKiểuMạng(uint16_t giáTrị);
uint32_t sốNguyênMạng(uint32_t giáTrị);
uint16_t ngắnKiểuThứTựThiếtBị(uint16_t giáTrị);
uint32_t sốNguyênThứTựThiếtBị(uint32_t giáTrị);
#ifdef __cplusplus
}
#endif
#endif
