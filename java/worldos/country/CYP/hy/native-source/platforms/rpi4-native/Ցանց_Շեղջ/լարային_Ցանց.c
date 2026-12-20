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
#include "լարային_Ցանց.h"
#include "string.h"
#include "lwip/etharp.h"
#define __BIT(고리순번) (UINT32_C(1) << (고리순번))
#include "../vendor/freebsd-genet/if_genetreg.h"
#include "../vendor/freebsd-genet/brgphyreg.h"

extern uintptr_t 보드밀리초(void);
extern int 보드실물(void);
extern int տախտակ_մեքենա_հասցե(unsigned char *);
#ifndef 유선저장기
#define 유선저장기(հասցե) (*(volatile uint32_t *)(uintptr_t)(0xfd580000ul + (հասցե)))
#endif
enum { 고리번호 = 16, 고리개수 = 256, պահնակ_չափափոխել = 2048 };
static struct {
    unsigned char 받기[고리개수][պահնակ_չափափոխել];
    unsigned char ուղարկել[고리개수][պահնակ_չափափոխել];
    uint16_t 소비, 생산;
    int 물리주소, Պատրաստել, արագություն;
    uint32_t 집계[5];
    uintptr_t հաստատել_Հաջորդը_միավոր;
} լարային_արժեք __attribute__((aligned(64)));

static void համաժամել(void) {
#ifndef JKOROS_GENET_TEST
    __asm__ volatile("dsb sy" ::: "memory");
#endif
}
static void Մաքուր_շտեմ(void *տվյալ, unsigned տեւողություն_արժեք, int 받기) {
#ifndef JKOROS_GENET_TEST
    uintptr_t 끝 = (uintptr_t)տվյալ + տեւողություն_արժեք;
    for (uintptr_t հասցե = (uintptr_t)տվյալ & ~(uintptr_t)63; հասցե < 끝; հասցե += 64) {
        if (받기) __asm__ volatile("dc ivac, %0" :: "r"(հասցե) : "memory");
        else __asm__ volatile("dc cvac, %0" :: "r"(հասցե) : "memory");
    }
#else
    (void)տվյալ; (void)տեւողություն_արժեք; (void)받기;
#endif
    համաժամել();
}
static void 잠깐(void) {
    uintptr_t 끝 = 보드밀리초() + 1;
    while (보드밀리초() < 끝) {}
}
static int 물리전송(unsigned հասցե, unsigned դասիչ, int Գրել, unsigned արժեք) {
    uint32_t Հրահանգ = (Գրել ? GENET_MDIO_WRITE : GENET_MDIO_READ) |
        (հասցե << GENET_MDIO_ADDR_SHIFT) | (դասիչ << GENET_MDIO_REG_SHIFT) | (արժեք & 65535);
    유선저장기(GENET_MDIO_CMD) = Հրահանգ;
    유선저장기(GENET_MDIO_CMD) = Հրահանգ | GENET_MDIO_START_BUSY;
    uintptr_t 끝 = 보드밀리초() + 20;
    for (;;) {
        uint32_t վիճակ_արժեք = 유선저장기(GENET_MDIO_CMD);
        if (!(վիճակ_արժեք & GENET_MDIO_START_BUSY))
            return վիճակ_արժեք & GENET_MDIO_READ_FAILED ? -1 : (int)(վիճակ_արժեք & 65535);
        if (보드밀리초() >= 끝) return -1;
    }
}
static int 물리읽기(unsigned դասիչ) { return 물리전송(լարային_արժեք.물리주소, դասիչ, 0, 0); }
static int 물리쓰기(unsigned դասիչ, unsigned արժեք) { return 물리전송(լարային_արժեք.물리주소, դասիչ, 1, արժեք); }
static int 물리준비(void) {
    լարային_արժեք.물리주소 = -1;
    for (unsigned հասցե = 0; հասցե < 32; հասցե++) {
        int 식별 = 물리전송(հասցե, 2, 0, 0);
        if (식별 > 0 && 식별 != 65535) { լարային_արժեք.물리주소 = հասցե; break; }
    }
    if (լարային_արժեք.물리주소 < 0) return -1;
    /* FreeBSD brgphy_bcm54xx_clock_delay: Pi4 uses RGMII-RXID. */
    if (물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_SHADOW_MISC |
        BRGPHY_AUXCTL_SHADOW_MISC << BRGPHY_AUXCTL_MISC_READ_SHIFT) < 0) return -1;
    int արժեք = 물리읽기(BRGPHY_MII_AUXCTL);
    if (արժեք < 0 || 물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_MISC_WRITE_EN |
        BRGPHY_AUXCTL_SHADOW_MISC | (արժեք & BRGPHY_AUXCTL_MISC_DATA_MASK) |
        BRGPHY_AUXCTL_MISC_RGMII_SKEW_EN) < 0) return -1;
    if (물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_CLK_CTRL) < 0) return -1;
    արժեք = 물리읽기(BRGPHY_MII_SHADOW_1C);
    if (արժեք < 0 || 물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_WRITE_EN |
        BRGPHY_SHADOW_1C_CLK_CTRL | (արժեք & BRGPHY_SHADOW_1C_DATA_MASK & ~BRGPHY_SHADOW_1C_GTXCLK_EN)) < 0) return -1;
    /* IEEE 802.3 autonegotiation: advertise full duplex 10/100/1000. */
    if (물리쓰기(4, 0x0141) < 0 || 물리쓰기(9, 0x0200) < 0) return -1;
    return 물리쓰기(BRGPHY_MII_BMCR, BRGPHY_BMCR_AUTOEN | BRGPHY_BMCR_STARTNEG);
}
static void Պատրաստել_օղակում(unsigned խորք_արժեք) {
    /* Default queue layout from FreeBSD gen_init_{rx,tx}ring. */
    unsigned օղակում_արժեք = խորք_արժեք + 0xc00 + GENET_DMA_RING_SIZE * 고리번호;
    for (unsigned Դիրք = 0; Դիրք <= 0x30; Դիրք += 4) 유선저장기(օղակում_արժեք + Դիրք) = 0;
    유선저장기(օղակում_արժեք + 0x10) = (고리개수 << 16) | պահնակ_չափափոխել;
    유선저장기(օղակում_արժեք + 0x1c) = 고리개수 * GENET_DMA_DESC_SIZE / 4 - 1;
    if (խորք_արժեք == GENET_RX_BASE) 유선저장기(օղակում_արժեք + 0x28) = (5 << 16) | (고리개수 >> 4);
    else 유선저장기(օղակում_արժեք + 0x24) = 1;
    유선저장기(խորք_արժեք + 0x104c) = 8;
    유선저장기(խորք_արժեք + 0x1040) = __BIT(고리번호);
}
static void 받는주소(unsigned դիրք_դասիչ) {
    uintptr_t հասցե = (uintptr_t)լարային_արժեք.받기[դիրք_դասիչ];
    Մաքուր_շտեմ((void *)հասցե, պահնակ_չափափոխել, 0);
    유선저장기(GENET_RX_DESC_ADDRESS_LO(դիրք_դասիչ)) = (uint32_t)հասցե;
    유선저장기(GENET_RX_DESC_ADDRESS_HI(դիրք_դասիչ)) = (uint64_t)հասցե >> 32;
    유선저장기(GENET_RX_DESC_STATUS(դիրք_դասիչ)) = պահնակ_չափափոխել << 16;
}
static err_t 전문보내기(struct netif *սարք_արժեք, struct pbuf *전문) {
    if (!լարային_արժեք.Պատրաստել || !netif_is_link_up(սարք_արժեք)) return ERR_RTE;
    unsigned Չափս = 전문->tot_len;
    if (!Չափս || Չափս > 1536) return ERR_BUF;
    uint16_t 소비 = 유선저장기(GENET_TX_DMA_CONS_INDEX(고리번호));
    if ((uint16_t)(լարային_արժեք.생산 - 소비) >= 고리개수 - 1) return ERR_MEM;
    unsigned դիրք_դասիչ = լարային_արժեք.생산 % 고리개수, 송신길이 = Չափս < 60 ? 60 : Չափս;
    unsigned char *տվյալ = լարային_արժեք.ուղարկել[դիրք_դասիչ];
    memset(տվյալ, 0, 송신길이);
    if (pbuf_copy_partial(전문, տվյալ, Չափս, 0) != Չափս) return ERR_BUF;
    Մաքուր_շտեմ(տվյալ, 송신길이, 0);
    유선저장기(GENET_TX_DESC_ADDRESS_LO(դիրք_դասիչ)) = (uint32_t)(uintptr_t)տվյալ;
    유선저장기(GENET_TX_DESC_ADDRESS_HI(դիրք_դասիչ)) = (uint64_t)(uintptr_t)տվյալ >> 32;
    유선저장기(GENET_TX_DESC_STATUS(դիրք_դասիչ)) = (송신길이 << 16) |
        GENET_TX_DESC_STATUS_SOP | GENET_TX_DESC_STATUS_EOP |
        GENET_TX_DESC_STATUS_CRC | GENET_TX_DESC_STATUS_QTAG_MASK;
    համաժամել();
    լարային_արժեք.생산++;
    유선저장기(GENET_TX_DMA_PROD_INDEX(고리번호)) = լարային_արժեք.생산;
    լարային_արժեք.집계[2]++; լարային_արժեք.집계[3] += Չափս;
    return ERR_OK;
}
int 유선장치있음(void) {
    return 보드실물() && ((유선저장기(GENET_SYS_REV_CTRL) & REV_MAJOR) >> REV_MAJOR_SHIFT) == REV_MAJOR_V5;
}
err_t Պատրաստել_լարային_Ցանց(struct netif *սարք_արժեք) {
    unsigned char հասցե[6];
    if (!유선장치있음() || !տախտակ_մեքենա_հասցե(հասցե) || (հասցե[0] & 1)) return ERR_IF;
    unsigned գումար = 0; for (unsigned 순번 = 0; 순번 < 6; 순번++) գումար |= հասցե[순번];
    if (!գումար) return ERR_IF;
    memset(&լարային_արժեք, 0, sizeof(լարային_արժեք));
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
    유선저장기(GENET_UMAC_MAC0) = (uint32_t)հասցե[0] << 24 | (uint32_t)հասցե[1] << 16 | հասցե[2] << 8 | հասցե[3];
    유선저장기(GENET_UMAC_MAC1) = հասցե[4] << 8 | հասցե[5];
    Պատրաստել_օղակում(GENET_TX_BASE); Պատրաստել_օղակում(GENET_RX_BASE);
    for (unsigned 순번 = 0; 순번 < 고리개수; 순번++) 받는주소(순번);
    համաժամել();
    유선저장기(GENET_TX_DMA_CTRL) = GENET_TX_DMA_CTRL_EN | GENET_TX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_RX_DMA_CTRL) = GENET_RX_DMA_CTRL_EN | GENET_RX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_UMAC_MAX_FRAME_LEN) = 1536;
    유선저장기(GENET_RBUF_CTRL) = GENET_RBUF_ALIGN_2B;
    유선저장기(GENET_RBUF_TBUF_SIZE_CTRL) = 1;
    유선저장기(GENET_UMAC_MDF_CTRL) = 0;
    유선저장기(GENET_UMAC_CMD) = GENET_UMAC_CMD_TXEN | GENET_UMAC_CMD_RXEN | GENET_UMAC_CMD_PROMISC;
    սարք_արժեք->name[0] = 'e'; սարք_արժեք->name[1] = 'n'; սարք_արժեք->mtu = 1500;
    սարք_արժեք->hwaddr_len = 6; memcpy(սարք_արժեք->hwaddr, հասցե, 6);
    սարք_արժեք->flags = NETIF_FLAG_BROADCAST | NETIF_FLAG_ETHARP | NETIF_FLAG_ETHERNET;
    սարք_արժեք->output = etharp_output; սարք_արժեք->linkoutput = 전문보내기;
    լարային_արժեք.Պատրաստել = 1;
    return ERR_OK;
}
void 유선망살피기(struct netif *սարք_արժեք) {
    if (!լարային_արժեք.Պատրաստել) return;
    uintptr_t Հիմա = 보드밀리초();
    if (Հիմա >= լարային_արժեք.հաստատել_Հաջորդը_միավոր) {
        լարային_արժեք.հաստատել_Հաջորդը_միավոր = Հիմա + 500;
        물리읽기(BRGPHY_MII_BMSR);
        int վիճակ_արժեք = 물리읽기(BRGPHY_MII_BMSR), 보조 = 물리읽기(BRGPHY_MII_AUXSTS);
        unsigned եղանակ_կերպ = 보조 < 0 ? 0 : (보조 & BRGPHY_AUXSTS_AN_RES) >> 8;
        int արագություն = եղանակ_կերպ == 7 ? 1000 : եղանակ_կերպ == 5 ? 100 : եղանակ_կերպ == 2 ? 10 : 0;
        լարային_արժեք.արագություն = վիճակ_արժեք >= 0 && (վիճակ_արժեք & BRGPHY_BMSR_LINK) ? արագություն : 0;
        if (լարային_արժեք.արագություն) {
            uint32_t Նախընտրանքներ = 유선저장기(GENET_EXT_RGMII_OOB_CTRL);
            Նախընտրանքներ &= ~(GENET_EXT_RGMII_OOB_OOB_DISABLE | GENET_EXT_RGMII_OOB_ID_MODE_DISABLE);
            유선저장기(GENET_EXT_RGMII_OOB_CTRL) = Նախընտրանքներ | GENET_EXT_RGMII_OOB_RGMII_LINK | GENET_EXT_RGMII_OOB_RGMII_MODE_EN;
            Նախընտրանքներ = 유선저장기(GENET_UMAC_CMD) & ~GENET_UMAC_CMD_SPEED;
            유선저장기(GENET_UMAC_CMD) = Նախընտրանքներ | (արագություն == 1000 ? GENET_UMAC_CMD_SPEED_1000 : արագություն == 100 ? GENET_UMAC_CMD_SPEED_100 : 0);
            if (!netif_is_link_up(սարք_արժեք)) netif_set_link_up(սարք_արժեք);
        } else if (netif_is_link_up(սարք_արժեք)) netif_set_link_down(սարք_արժեք);
    }
    uint16_t 생산 = 유선저장기(GENET_RX_DMA_PROD_INDEX(고리번호));
    unsigned 남음 = (uint16_t)(생산 - լարային_արժեք.소비);
    if (남음 > 고리개수) { լարային_արժեք.집계[4]++; return; }
    for (unsigned 고리순번 = 0; 고리순번 < 남음 && 고리순번 < 32; 고리순번++) {
        unsigned դիրք_դասիչ = լարային_արժեք.소비 % 고리개수;
        համաժամել();
        uint32_t վիճակ_արժեք = 유선저장기(GENET_RX_DESC_STATUS(դիրք_դասիչ));
        unsigned տեւողություն_արժեք = (վիճակ_արժեք & GENET_RX_DESC_STATUS_BUFLEN_MASK) >> GENET_RX_DESC_STATUS_BUFLEN_SHIFT;
        uint32_t սահման = GENET_RX_DESC_STATUS_SOP | GENET_RX_DESC_STATUS_EOP;
        if ((վիճակ_արժեք & (սահման | GENET_RX_DESC_STATUS_RX_ERROR)) != սահման || տեւողություն_արժեք < 16 || տեւողություն_արժեք > 1538) լարային_արժեք.집계[4]++;
        else {
            Մաքուր_շտեմ(լարային_արժեք.받기[դիրք_դասիչ], տեւողություն_արժեք, 1);
            struct pbuf *տվյալ = pbuf_alloc(PBUF_RAW, տեւողություն_արժեք - 2, PBUF_POOL);
            if (!տվյալ) լարային_արժեք.집계[4]++;
            else if (pbuf_take(տվյալ, լարային_արժեք.받기[դիրք_դասիչ] + 2, տեւողություն_արժեք - 2) != ERR_OK || սարք_արժեք->input(տվյալ, սարք_արժեք) != ERR_OK) {
                pbuf_free(տվյալ); լարային_արժեք.집계[4]++;
            } else { լարային_արժեք.집계[0]++; լարային_արժեք.집계[1] += տեւողություն_արժեք - 2; }
        }
        받는주소(դիրք_դասիչ); համաժամել(); լարային_արժեք.소비++;
        유선저장기(GENET_RX_DMA_CONS_INDEX(고리번호)) = լարային_արժեք.소비;
    }
}
uint32_t 유선망집계(unsigned մուտքագրում_արժեք) {
    return մուտքագրում_արժեք < 5 ? լարային_արժեք.집계[մուտքագրում_արժեք] : մուտքագրում_արժեք == 5 ? լարային_արժեք.արագություն : մուտքագրում_արժեք == 6 ? լարային_արժեք.Պատրաստել : 0;
}
