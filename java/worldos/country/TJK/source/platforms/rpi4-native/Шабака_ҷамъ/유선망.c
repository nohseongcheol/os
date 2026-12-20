/* SPDX-License-Identifier: LicenseRef-COSL AND BSD-2-Clause AND BSD-4-Clause
 * jkoros lwIP port of FreeBSD releng/14.3 GENET and BCM54xx PHY support.
 * This replaces the U-Boot-derived implementation; it is not a relicensing.
 * Original notices follow. Register definitions remain under their own notices.
 */
/*-
 * Copyright (c) 2020 Michael J Karels
 * Copyright (c) 2016, 2020 Jared McNeill <jmcneill@invisible.ca>
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 * 1. Redistributions of source code must retain the above copyright
 *    notice, this list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright
 *    notice, this list of conditions and the following disclaimer in the
 *    documentation and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE AUTHOR ``AS IS'' AND ANY EXPRESS OR
 * IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES
 * OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED.
 * IN NO EVENT SHALL THE AUTHOR BE LIABLE FOR ANY DIRECT, INDIRECT,
 * INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING,
 * BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED
 * AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY
 * OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF
 * SUCH DAMAGE.
 */

/*-
 * SPDX-License-Identifier: BSD-4-Clause
 *
 * Copyright (c) 2000
 *	Bill Paul <wpaul@ee.columbia.edu>.  All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 * 1. Redistributions of source code must retain the above copyright
 *    notice, this list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright
 *    notice, this list of conditions and the following disclaimer in the
 *    documentation and/or other materials provided with the distribution.
 * 3. All advertising materials mentioning features or use of this software
 *    must display the following acknowledgement:
 *	This product includes software developed by Bill Paul.
 * 4. Neither the name of the author nor the names of any co-contributors
 *    may be used to endorse or promote products derived from this software
 *    without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY Bill Paul AND CONTRIBUTORS ``AS IS'' AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED.  IN NO EVENT SHALL Bill Paul OR THE VOICES IN HIS HEAD
 * BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF
 * THE POSSIBILITY OF SUCH DAMAGE.
 */

#include "../명명/기계연결이름.h"
#include "유선망.h"
#include "string.h"
#include "lwip/etharp.h"
#define __BIT(고리순번) (UINT32_C(1) << (고리순번))
#include "../vendor/freebsd-genet/if_genetreg.h"
#include "../vendor/freebsd-genet/brgphyreg.h"

extern uintptr_t 보드밀리초(void);
extern int 보드실물(void);
extern int 보드기계주소(unsigned char *);
#ifndef 유선저장기
#define 유선저장기(суроға) (*(volatile uint32_t *)(uintptr_t)(0xfd580000ul + (суроға)))
#endif
enum { 고리번호 = 16, 고리개수 = 256, миёнҷӣ_андоза_кардан = 2048 };
static struct {
    unsigned char 받기[고리개수][миёнҷӣ_андоза_кардан];
    unsigned char фиристодан[고리개수][миёнҷӣ_андоза_кардан];
    uint16_t 소비, 생산;
    int 물리주소, Омода_кардан, зудӣ;
    uint32_t 집계[5];
    uintptr_t 다음확인;
} 유선 __attribute__((aligned(64)));

static void ҳамоҳанг_кардан(void) {
#ifndef JKOROS_GENET_TEST
    __asm__ volatile("dsb sy" ::: "memory");
#endif
}
static void 캐시정리(void *иттилоот, unsigned дарозӣ_қимат, int 받기) {
#ifndef JKOROS_GENET_TEST
    uintptr_t 끝 = (uintptr_t)иттилоот + дарозӣ_қимат;
    for (uintptr_t суроға = (uintptr_t)иттилоот & ~(uintptr_t)63; суроға < 끝; суроға += 64) {
        if (받기) __asm__ volatile("dc ivac, %0" :: "r"(суроға) : "memory");
        else __asm__ volatile("dc cvac, %0" :: "r"(суроға) : "memory");
    }
#else
    (void)иттилоот; (void)дарозӣ_қимат; (void)받기;
#endif
    ҳамоҳанг_кардан();
}
static void 잠깐(void) {
    uintptr_t 끝 = 보드밀리초() + 1;
    while (보드밀리초() < 끝) {}
}
static int 물리전송(unsigned суроға, unsigned индекс, int Навиштан, unsigned қимат) {
    uint32_t фармон = (Навиштан ? GENET_MDIO_WRITE : GENET_MDIO_READ) |
        (суроға << GENET_MDIO_ADDR_SHIFT) | (индекс << GENET_MDIO_REG_SHIFT) | (қимат & 65535);
    유선저장기(GENET_MDIO_CMD) = фармон;
    유선저장기(GENET_MDIO_CMD) = фармон | GENET_MDIO_START_BUSY;
    uintptr_t 끝 = 보드밀리초() + 20;
    for (;;) {
        uint32_t вазъият_қимат = 유선저장기(GENET_MDIO_CMD);
        if (!(вазъият_қимат & GENET_MDIO_START_BUSY))
            return вазъият_қимат & GENET_MDIO_READ_FAILED ? -1 : (int)(вазъият_қимат & 65535);
        if (보드밀리초() >= 끝) return -1;
    }
}
static int 물리읽기(unsigned индекс) { return 물리전송(유선.물리주소, индекс, 0, 0); }
static int 물리쓰기(unsigned индекс, unsigned қимат) { return 물리전송(유선.물리주소, индекс, 1, қимат); }
static int 물리준비(void) {
    유선.물리주소 = -1;
    for (unsigned суроға = 0; суроға < 32; суроға++) {
        int 식별 = 물리전송(суроға, 2, 0, 0);
        if (식별 > 0 && 식별 != 65535) { 유선.물리주소 = суроға; break; }
    }
    if (유선.물리주소 < 0) return -1;
    /* FreeBSD brgphy_bcm54xx_clock_delay: Pi4 uses RGMII-RXID. */
    if (물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_SHADOW_MISC |
        BRGPHY_AUXCTL_SHADOW_MISC << BRGPHY_AUXCTL_MISC_READ_SHIFT) < 0) return -1;
    int қимат = 물리읽기(BRGPHY_MII_AUXCTL);
    if (қимат < 0 || 물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_MISC_WRITE_EN |
        BRGPHY_AUXCTL_SHADOW_MISC | (қимат & BRGPHY_AUXCTL_MISC_DATA_MASK) |
        BRGPHY_AUXCTL_MISC_RGMII_SKEW_EN) < 0) return -1;
    if (물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_CLK_CTRL) < 0) return -1;
    қимат = 물리읽기(BRGPHY_MII_SHADOW_1C);
    if (қимат < 0 || 물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_WRITE_EN |
        BRGPHY_SHADOW_1C_CLK_CTRL | (қимат & BRGPHY_SHADOW_1C_DATA_MASK & ~BRGPHY_SHADOW_1C_GTXCLK_EN)) < 0) return -1;
    /* IEEE 802.3 autonegotiation: advertise full duplex 10/100/1000. */
    if (물리쓰기(4, 0x0141) < 0 || 물리쓰기(9, 0x0200) < 0) return -1;
    return 물리쓰기(BRGPHY_MII_BMCR, BRGPHY_BMCR_AUTOEN | BRGPHY_BMCR_STARTNEG);
}
static void Омода_кардан_ҳалқа(unsigned Пасзамина_қимат) {
    /* Default queue layout from FreeBSD gen_init_{rx,tx}ring. */
    unsigned ҳалқа_қимат = Пасзамина_қимат + 0xc00 + GENET_DMA_RING_SIZE * 고리번호;
    for (unsigned макон = 0; макон <= 0x30; макон += 4) 유선저장기(ҳалқа_қимат + макон) = 0;
    유선저장기(ҳалқа_қимат + 0x10) = (고리개수 << 16) | миёнҷӣ_андоза_кардан;
    유선저장기(ҳалқа_қимат + 0x1c) = 고리개수 * GENET_DMA_DESC_SIZE / 4 - 1;
    if (Пасзамина_қимат == GENET_RX_BASE) 유선저장기(ҳалқа_қимат + 0x28) = (5 << 16) | (고리개수 >> 4);
    else 유선저장기(ҳалқа_қимат + 0x24) = 1;
    유선저장기(Пасзамина_қимат + 0x104c) = 8;
    유선저장기(Пасзамина_қимат + 0x1040) = __BIT(고리번호);
}
static void 받는주소(unsigned 자리) {
    uintptr_t суроға = (uintptr_t)유선.받기[자리];
    캐시정리((void *)суроға, миёнҷӣ_андоза_кардан, 0);
    유선저장기(GENET_RX_DESC_ADDRESS_LO(자리)) = (uint32_t)суроға;
    유선저장기(GENET_RX_DESC_ADDRESS_HI(자리)) = (uint64_t)суроға >> 32;
    유선저장기(GENET_RX_DESC_STATUS(자리)) = миёнҷӣ_андоза_кардан << 16;
}
static err_t 전문보내기(struct netif *мобилӣ_қимат, struct pbuf *전문) {
    if (!유선.Омода_кардан || !netif_is_link_up(мобилӣ_қимат)) return ERR_RTE;
    unsigned андоза_кардан = 전문->tot_len;
    if (!андоза_кардан || андоза_кардан > 1536) return ERR_BUF;
    uint16_t 소비 = 유선저장기(GENET_TX_DMA_CONS_INDEX(고리번호));
    if ((uint16_t)(유선.생산 - 소비) >= 고리개수 - 1) return ERR_MEM;
    unsigned 자리 = 유선.생산 % 고리개수, 송신길이 = андоза_кардан < 60 ? 60 : андоза_кардан;
    unsigned char *иттилоот = 유선.фиристодан[자리];
    memset(иттилоот, 0, 송신길이);
    if (pbuf_copy_partial(전문, иттилоот, андоза_кардан, 0) != андоза_кардан) return ERR_BUF;
    캐시정리(иттилоот, 송신길이, 0);
    유선저장기(GENET_TX_DESC_ADDRESS_LO(자리)) = (uint32_t)(uintptr_t)иттилоот;
    유선저장기(GENET_TX_DESC_ADDRESS_HI(자리)) = (uint64_t)(uintptr_t)иттилоот >> 32;
    유선저장기(GENET_TX_DESC_STATUS(자리)) = (송신길이 << 16) |
        GENET_TX_DESC_STATUS_SOP | GENET_TX_DESC_STATUS_EOP |
        GENET_TX_DESC_STATUS_CRC | GENET_TX_DESC_STATUS_QTAG_MASK;
    ҳамоҳанг_кардан();
    유선.생산++;
    유선저장기(GENET_TX_DMA_PROD_INDEX(고리번호)) = 유선.생산;
    유선.집계[2]++; 유선.집계[3] += андоза_кардан;
    return ERR_OK;
}
int 유선장치있음(void) {
    return 보드실물() && ((유선저장기(GENET_SYS_REV_CTRL) & REV_MAJOR) >> REV_MAJOR_SHIFT) == REV_MAJOR_V5;
}
err_t 유선망준비(struct netif *мобилӣ_қимат) {
    unsigned char суроға[6];
    if (!유선장치있음() || !보드기계주소(суроға) || (суроға[0] & 1)) return ERR_IF;
    unsigned Ҳамагӣ = 0; for (unsigned 순번 = 0; 순번 < 6; 순번++) Ҳамагӣ |= суроға[순번];
    if (!Ҳамагӣ) return ERR_IF;
    memset(&유선, 0, sizeof(유선));
    유선저장기(GENET_INTRL2_CPU_SET_MASK) = UINT32_MAX;
    유선저장기(GENET_RX_DMA_CTRL) = 유선저장기(GENET_TX_DMA_CTRL) = 0;
    uint32_t 초기 = 유선저장기(GENET_SYS_RBUF_FLUSH_CTRL);
    유선저장기(GENET_SYS_RBUF_FLUSH_CTRL) = 초기 | GENET_SYS_RBUF_FLUSH_RESET; 잠깐();
    유선저장기(GENET_SYS_RBUF_FLUSH_CTRL) = 초기 & ~GENET_SYS_RBUF_FLUSH_RESET; 잠깐();
    유선저장기(GENET_SYS_RBUF_FLUSH_CTRL) = 0; 잠깐();
    유선저장기(GENET_UMAC_CMD) = 0;
    유선저장기(GENET_UMAC_CMD) = GENET_UMAC_CMD_LCL_LOOP_EN | GENET_UMAC_CMD_SW_RESET; 잠깐();
    유선저장기(GENET_UMAC_CMD) = 0;
    유선저장기(GENET_UMAC_MIB_CTRL) = 7;
    유선저장기(GENET_UMAC_MIB_CTRL) = 0;
    유선저장기(GENET_SYS_PORT_CTRL) = GENET_SYS_PORT_MODE_EXT_GPHY;
    if (물리준비() < 0) return ERR_IF;
    유선저장기(GENET_UMAC_MAC0) = (uint32_t)суроға[0] << 24 | (uint32_t)суроға[1] << 16 | суроға[2] << 8 | суроға[3];
    유선저장기(GENET_UMAC_MAC1) = суроға[4] << 8 | суроға[5];
    Омода_кардан_ҳалқа(GENET_TX_BASE); Омода_кардан_ҳалқа(GENET_RX_BASE);
    for (unsigned 순번 = 0; 순번 < 고리개수; 순번++) 받는주소(순번);
    ҳамоҳанг_кардан();
    유선저장기(GENET_TX_DMA_CTRL) = GENET_TX_DMA_CTRL_EN | GENET_TX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_RX_DMA_CTRL) = GENET_RX_DMA_CTRL_EN | GENET_RX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_UMAC_MAX_FRAME_LEN) = 1536;
    유선저장기(GENET_RBUF_CTRL) = GENET_RBUF_ALIGN_2B;
    유선저장기(GENET_RBUF_TBUF_SIZE_CTRL) = 1;
    유선저장기(GENET_UMAC_MDF_CTRL) = 0;
    유선저장기(GENET_UMAC_CMD) = GENET_UMAC_CMD_TXEN | GENET_UMAC_CMD_RXEN | GENET_UMAC_CMD_PROMISC;
    мобилӣ_қимат->name[0] = 'e'; мобилӣ_қимат->name[1] = 'n'; мобилӣ_қимат->mtu = 1500;
    мобилӣ_қимат->hwaddr_len = 6; memcpy(мобилӣ_қимат->hwaddr, суроға, 6);
    мобилӣ_қимат->flags = NETIF_FLAG_BROADCAST | NETIF_FLAG_ETHARP | NETIF_FLAG_ETHERNET;
    мобилӣ_қимат->output = etharp_output; мобилӣ_қимат->linkoutput = 전문보내기;
    유선.Омода_кардан = 1;
    return ERR_OK;
}
void 유선망살피기(struct netif *мобилӣ_қимат) {
    if (!유선.Омода_кардан) return;
    uintptr_t Ҳозир = 보드밀리초();
    if (Ҳозир >= 유선.다음확인) {
        유선.다음확인 = Ҳозир + 500;
        물리읽기(BRGPHY_MII_BMSR);
        int вазъият_қимат = 물리읽기(BRGPHY_MII_BMSR), 보조 = 물리읽기(BRGPHY_MII_AUXSTS);
        unsigned сабк_ҳолат = 보조 < 0 ? 0 : (보조 & BRGPHY_AUXSTS_AN_RES) >> 8;
        int зудӣ = сабк_ҳолат == 7 ? 1000 : сабк_ҳолат == 5 ? 100 : сабк_ҳолат == 2 ? 10 : 0;
        유선.зудӣ = вазъият_қимат >= 0 && (вазъият_қимат & BRGPHY_BMSR_LINK) ? зудӣ : 0;
        if (유선.зудӣ) {
            uint32_t Танзимот = 유선저장기(GENET_EXT_RGMII_OOB_CTRL);
            Танзимот &= ~(GENET_EXT_RGMII_OOB_OOB_DISABLE | GENET_EXT_RGMII_OOB_ID_MODE_DISABLE);
            유선저장기(GENET_EXT_RGMII_OOB_CTRL) = Танзимот | GENET_EXT_RGMII_OOB_RGMII_LINK | GENET_EXT_RGMII_OOB_RGMII_MODE_EN;
            Танзимот = 유선저장기(GENET_UMAC_CMD) & ~GENET_UMAC_CMD_SPEED;
            유선저장기(GENET_UMAC_CMD) = Танзимот | (зудӣ == 1000 ? GENET_UMAC_CMD_SPEED_1000 : зудӣ == 100 ? GENET_UMAC_CMD_SPEED_100 : 0);
            if (!netif_is_link_up(мобилӣ_қимат)) netif_set_link_up(мобилӣ_қимат);
        } else if (netif_is_link_up(мобилӣ_қимат)) netif_set_link_down(мобилӣ_қимат);
    }
    uint16_t 생산 = 유선저장기(GENET_RX_DMA_PROD_INDEX(고리번호));
    unsigned 남음 = (uint16_t)(생산 - 유선.소비);
    if (남음 > 고리개수) { 유선.집계[4]++; return; }
    for (unsigned 고리순번 = 0; 고리순번 < 남음 && 고리순번 < 32; 고리순번++) {
        unsigned 자리 = 유선.소비 % 고리개수;
        ҳамоҳанг_кардан();
        uint32_t вазъият_қимат = 유선저장기(GENET_RX_DESC_STATUS(자리));
        unsigned дарозӣ_қимат = (вазъият_қимат & GENET_RX_DESC_STATUS_BUFLEN_MASK) >> GENET_RX_DESC_STATUS_BUFLEN_SHIFT;
        uint32_t 경계 = GENET_RX_DESC_STATUS_SOP | GENET_RX_DESC_STATUS_EOP;
        if ((вазъият_қимат & (경계 | GENET_RX_DESC_STATUS_RX_ERROR)) != 경계 || дарозӣ_қимат < 16 || дарозӣ_қимат > 1538) 유선.집계[4]++;
        else {
            캐시정리(유선.받기[자리], дарозӣ_қимат, 1);
            struct pbuf *иттилоот = pbuf_alloc(PBUF_RAW, дарозӣ_қимат - 2, PBUF_POOL);
            if (!иттилоот) 유선.집계[4]++;
            else if (pbuf_take(иттилоот, 유선.받기[자리] + 2, дарозӣ_қимат - 2) != ERR_OK || мобилӣ_қимат->input(иттилоот, мобилӣ_қимат) != ERR_OK) {
                pbuf_free(иттилоот); 유선.집계[4]++;
            } else { 유선.집계[0]++; 유선.집계[1] += дарозӣ_қимат - 2; }
        }
        받는주소(자리); ҳамоҳанг_кардан(); 유선.소비++;
        유선저장기(GENET_RX_DMA_CONS_INDEX(고리번호)) = 유선.소비;
    }
}
uint32_t 유선망집계(unsigned ворида_қимат) {
    return ворида_қимат < 5 ? 유선.집계[ворида_қимат] : ворида_қимат == 5 ? 유선.зудӣ : ворида_қимат == 6 ? 유선.Омода_кардан : 0;
}
