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
#define 유선저장기(Аҭыӡҭыԥ) (*(volatile uint32_t *)(uintptr_t)(0xfd580000ul + (Аҭыӡҭыԥ)))
#endif
enum { 고리번호 = 16, 고리개수 = 256, 완충크기 = 2048 };
static struct {
    unsigned char 받기[고리개수][완충크기];
    unsigned char Идәықәҵатәуп[고리개수][완충크기];
    uint16_t 소비, 생산;
    int 물리주소, 준비, 속도;
    uint32_t 집계[5];
    uintptr_t 다음확인;
} 유선 __attribute__((aligned(64)));

static void Исинхронтәуп(void) {
#ifndef JKOROS_GENET_TEST
    __asm__ volatile("dsb sy" ::: "memory");
#endif
}
static void 캐시정리(void *자료, unsigned Аура, int 받기) {
#ifndef JKOROS_GENET_TEST
    uintptr_t 끝 = (uintptr_t)자료 + Аура;
    for (uintptr_t Аҭыӡҭыԥ = (uintptr_t)자료 & ~(uintptr_t)63; Аҭыӡҭыԥ < 끝; Аҭыӡҭыԥ += 64) {
        if (받기) __asm__ volatile("dc ivac, %0" :: "r"(Аҭыӡҭыԥ) : "memory");
        else __asm__ volatile("dc cvac, %0" :: "r"(Аҭыӡҭыԥ) : "memory");
    }
#else
    (void)자료; (void)Аура; (void)받기;
#endif
    Исинхронтәуп();
}
static void 잠깐(void) {
    uintptr_t 끝 = 보드밀리초() + 1;
    while (보드밀리초() < 끝) {}
}
static int 물리전송(unsigned Аҭыӡҭыԥ, unsigned аиндекс, int 쓰기, unsigned Аҵакы) {
    uint32_t 명령 = (쓰기 ? GENET_MDIO_WRITE : GENET_MDIO_READ) |
        (Аҭыӡҭыԥ << GENET_MDIO_ADDR_SHIFT) | (аиндекс << GENET_MDIO_REG_SHIFT) | (Аҵакы & 65535);
    유선저장기(GENET_MDIO_CMD) = 명령;
    유선저장기(GENET_MDIO_CMD) = 명령 | GENET_MDIO_START_BUSY;
    uintptr_t 끝 = 보드밀리초() + 20;
    for (;;) {
        uint32_t Аҵакыра = 유선저장기(GENET_MDIO_CMD);
        if (!(Аҵакыра & GENET_MDIO_START_BUSY))
            return Аҵакыра & GENET_MDIO_READ_FAILED ? -1 : (int)(Аҵакыра & 65535);
        if (보드밀리초() >= 끝) return -1;
    }
}
static int 물리읽기(unsigned аиндекс) { return 물리전송(유선.물리주소, аиндекс, 0, 0); }
static int 물리쓰기(unsigned аиндекс, unsigned Аҵакы) { return 물리전송(유선.물리주소, аиндекс, 1, Аҵакы); }
static int 물리준비(void) {
    유선.물리주소 = -1;
    for (unsigned Аҭыӡҭыԥ = 0; Аҭыӡҭыԥ < 32; Аҭыӡҭыԥ++) {
        int 식별 = 물리전송(Аҭыӡҭыԥ, 2, 0, 0);
        if (식별 > 0 && 식별 != 65535) { 유선.물리주소 = Аҭыӡҭыԥ; break; }
    }
    if (유선.물리주소 < 0) return -1;
    /* FreeBSD brgphy_bcm54xx_clock_delay: Pi4 uses RGMII-RXID. */
    if (물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_SHADOW_MISC |
        BRGPHY_AUXCTL_SHADOW_MISC << BRGPHY_AUXCTL_MISC_READ_SHIFT) < 0) return -1;
    int Аҵакы = 물리읽기(BRGPHY_MII_AUXCTL);
    if (Аҵакы < 0 || 물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_MISC_WRITE_EN |
        BRGPHY_AUXCTL_SHADOW_MISC | (Аҵакы & BRGPHY_AUXCTL_MISC_DATA_MASK) |
        BRGPHY_AUXCTL_MISC_RGMII_SKEW_EN) < 0) return -1;
    if (물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_CLK_CTRL) < 0) return -1;
    Аҵакы = 물리읽기(BRGPHY_MII_SHADOW_1C);
    if (Аҵакы < 0 || 물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_WRITE_EN |
        BRGPHY_SHADOW_1C_CLK_CTRL | (Аҵакы & BRGPHY_SHADOW_1C_DATA_MASK & ~BRGPHY_SHADOW_1C_GTXCLK_EN)) < 0) return -1;
    /* IEEE 802.3 autonegotiation: advertise full duplex 10/100/1000. */
    if (물리쓰기(4, 0x0141) < 0 || 물리쓰기(9, 0x0200) < 0) return -1;
    return 물리쓰기(BRGPHY_MII_BMCR, BRGPHY_BMCR_AUTOEN | BRGPHY_BMCR_STARTNEG);
}
static void 고리준비(unsigned 바탕) {
    /* Default queue layout from FreeBSD gen_init_{rx,tx}ring. */
    unsigned 고리 = 바탕 + 0xc00 + GENET_DMA_RING_SIZE * 고리번호;
    for (unsigned Аҭагылазаашьа = 0; Аҭагылазаашьа <= 0x30; Аҭагылазаашьа += 4) 유선저장기(고리 + Аҭагылазаашьа) = 0;
    유선저장기(고리 + 0x10) = (고리개수 << 16) | 완충크기;
    유선저장기(고리 + 0x1c) = 고리개수 * GENET_DMA_DESC_SIZE / 4 - 1;
    if (바탕 == GENET_RX_BASE) 유선저장기(고리 + 0x28) = (5 << 16) | (고리개수 >> 4);
    else 유선저장기(고리 + 0x24) = 1;
    유선저장기(바탕 + 0x104c) = 8;
    유선저장기(바탕 + 0x1040) = __BIT(고리번호);
}
static void 받는주소(unsigned 자리) {
    uintptr_t Аҭыӡҭыԥ = (uintptr_t)유선.받기[자리];
    캐시정리((void *)Аҭыӡҭыԥ, 완충크기, 0);
    유선저장기(GENET_RX_DESC_ADDRESS_LO(자리)) = (uint32_t)Аҭыӡҭыԥ;
    유선저장기(GENET_RX_DESC_ADDRESS_HI(자리)) = (uint64_t)Аҭыӡҭыԥ >> 32;
    유선저장기(GENET_RX_DESC_STATUS(자리)) = 완충크기 << 16;
}
static err_t 전문보내기(struct netif *Аиҿартәыра, struct pbuf *전문) {
    if (!유선.준비 || !netif_is_link_up(Аиҿартәыра)) return ERR_RTE;
    unsigned Ашәага = 전문->tot_len;
    if (!Ашәага || Ашәага > 1536) return ERR_BUF;
    uint16_t 소비 = 유선저장기(GENET_TX_DMA_CONS_INDEX(고리번호));
    if ((uint16_t)(유선.생산 - 소비) >= 고리개수 - 1) return ERR_MEM;
    unsigned 자리 = 유선.생산 % 고리개수, 송신길이 = Ашәага < 60 ? 60 : Ашәага;
    unsigned char *자료 = 유선.Идәықәҵатәуп[자리];
    memset(자료, 0, 송신길이);
    if (pbuf_copy_partial(전문, 자료, Ашәага, 0) != Ашәага) return ERR_BUF;
    캐시정리(자료, 송신길이, 0);
    유선저장기(GENET_TX_DESC_ADDRESS_LO(자리)) = (uint32_t)(uintptr_t)자료;
    유선저장기(GENET_TX_DESC_ADDRESS_HI(자리)) = (uint64_t)(uintptr_t)자료 >> 32;
    유선저장기(GENET_TX_DESC_STATUS(자리)) = (송신길이 << 16) |
        GENET_TX_DESC_STATUS_SOP | GENET_TX_DESC_STATUS_EOP |
        GENET_TX_DESC_STATUS_CRC | GENET_TX_DESC_STATUS_QTAG_MASK;
    Исинхронтәуп();
    유선.생산++;
    유선저장기(GENET_TX_DMA_PROD_INDEX(고리번호)) = 유선.생산;
    유선.집계[2]++; 유선.집계[3] += Ашәага;
    return ERR_OK;
}
int 유선장치있음(void) {
    return 보드실물() && ((유선저장기(GENET_SYS_REV_CTRL) & REV_MAJOR) >> REV_MAJOR_SHIFT) == REV_MAJOR_V5;
}
err_t 유선망준비(struct netif *Аиҿартәыра) {
    unsigned char Аҭыӡҭыԥ[6];
    if (!유선장치있음() || !보드기계주소(Аҭыӡҭыԥ) || (Аҭыӡҭыԥ[0] & 1)) return ERR_IF;
    unsigned Аицҵалыҵ = 0; for (unsigned 순번 = 0; 순번 < 6; 순번++) Аицҵалыҵ |= Аҭыӡҭыԥ[순번];
    if (!Аицҵалыҵ) return ERR_IF;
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
    유선저장기(GENET_UMAC_MAC0) = (uint32_t)Аҭыӡҭыԥ[0] << 24 | (uint32_t)Аҭыӡҭыԥ[1] << 16 | Аҭыӡҭыԥ[2] << 8 | Аҭыӡҭыԥ[3];
    유선저장기(GENET_UMAC_MAC1) = Аҭыӡҭыԥ[4] << 8 | Аҭыӡҭыԥ[5];
    고리준비(GENET_TX_BASE); 고리준비(GENET_RX_BASE);
    for (unsigned 순번 = 0; 순번 < 고리개수; 순번++) 받는주소(순번);
    Исинхронтәуп();
    유선저장기(GENET_TX_DMA_CTRL) = GENET_TX_DMA_CTRL_EN | GENET_TX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_RX_DMA_CTRL) = GENET_RX_DMA_CTRL_EN | GENET_RX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_UMAC_MAX_FRAME_LEN) = 1536;
    유선저장기(GENET_RBUF_CTRL) = GENET_RBUF_ALIGN_2B;
    유선저장기(GENET_RBUF_TBUF_SIZE_CTRL) = 1;
    유선저장기(GENET_UMAC_MDF_CTRL) = 0;
    유선저장기(GENET_UMAC_CMD) = GENET_UMAC_CMD_TXEN | GENET_UMAC_CMD_RXEN | GENET_UMAC_CMD_PROMISC;
    Аиҿартәыра->name[0] = 'e'; Аиҿартәыра->name[1] = 'n'; Аиҿартәыра->mtu = 1500;
    Аиҿартәыра->hwaddr_len = 6; memcpy(Аиҿартәыра->hwaddr, Аҭыӡҭыԥ, 6);
    Аиҿартәыра->flags = NETIF_FLAG_BROADCAST | NETIF_FLAG_ETHARP | NETIF_FLAG_ETHERNET;
    Аиҿартәыра->output = etharp_output; Аиҿартәыра->linkoutput = 전문보내기;
    유선.준비 = 1;
    return ERR_OK;
}
void 유선망살피기(struct netif *Аиҿартәыра) {
    if (!유선.준비) return;
    uintptr_t 지금 = 보드밀리초();
    if (지금 >= 유선.다음확인) {
        유선.다음확인 = 지금 + 500;
        물리읽기(BRGPHY_MII_BMSR);
        int Аҵакыра = 물리읽기(BRGPHY_MII_BMSR), 보조 = 물리읽기(BRGPHY_MII_AUXSTS);
        unsigned 방식 = 보조 < 0 ? 0 : (보조 & BRGPHY_AUXSTS_AN_RES) >> 8;
        int 속도 = 방식 == 7 ? 1000 : 방식 == 5 ? 100 : 방식 == 2 ? 10 : 0;
        유선.속도 = Аҵакыра >= 0 && (Аҵакыра & BRGPHY_BMSR_LINK) ? 속도 : 0;
        if (유선.속도) {
            uint32_t Архиарақәа = 유선저장기(GENET_EXT_RGMII_OOB_CTRL);
            Архиарақәа &= ~(GENET_EXT_RGMII_OOB_OOB_DISABLE | GENET_EXT_RGMII_OOB_ID_MODE_DISABLE);
            유선저장기(GENET_EXT_RGMII_OOB_CTRL) = Архиарақәа | GENET_EXT_RGMII_OOB_RGMII_LINK | GENET_EXT_RGMII_OOB_RGMII_MODE_EN;
            Архиарақәа = 유선저장기(GENET_UMAC_CMD) & ~GENET_UMAC_CMD_SPEED;
            유선저장기(GENET_UMAC_CMD) = Архиарақәа | (속도 == 1000 ? GENET_UMAC_CMD_SPEED_1000 : 속도 == 100 ? GENET_UMAC_CMD_SPEED_100 : 0);
            if (!netif_is_link_up(Аиҿартәыра)) netif_set_link_up(Аиҿартәыра);
        } else if (netif_is_link_up(Аиҿартәыра)) netif_set_link_down(Аиҿартәыра);
    }
    uint16_t 생산 = 유선저장기(GENET_RX_DMA_PROD_INDEX(고리번호));
    unsigned 남음 = (uint16_t)(생산 - 유선.소비);
    if (남음 > 고리개수) { 유선.집계[4]++; return; }
    for (unsigned 고리순번 = 0; 고리순번 < 남음 && 고리순번 < 32; 고리순번++) {
        unsigned 자리 = 유선.소비 % 고리개수;
        Исинхронтәуп();
        uint32_t Аҵакыра = 유선저장기(GENET_RX_DESC_STATUS(자리));
        unsigned Аура = (Аҵакыра & GENET_RX_DESC_STATUS_BUFLEN_MASK) >> GENET_RX_DESC_STATUS_BUFLEN_SHIFT;
        uint32_t 경계 = GENET_RX_DESC_STATUS_SOP | GENET_RX_DESC_STATUS_EOP;
        if ((Аҵакыра & (경계 | GENET_RX_DESC_STATUS_RX_ERROR)) != 경계 || Аура < 16 || Аура > 1538) 유선.집계[4]++;
        else {
            캐시정리(유선.받기[자리], Аура, 1);
            struct pbuf *자료 = pbuf_alloc(PBUF_RAW, Аура - 2, PBUF_POOL);
            if (!자료) 유선.집계[4]++;
            else if (pbuf_take(자료, 유선.받기[자리] + 2, Аура - 2) != ERR_OK || Аиҿартәыра->input(자료, Аиҿартәыра) != ERR_OK) {
                pbuf_free(자료); 유선.집계[4]++;
            } else { 유선.집계[0]++; 유선.집계[1] += Аура - 2; }
        }
        받는주소(자리); Исинхронтәуп(); 유선.소비++;
        유선저장기(GENET_RX_DMA_CONS_INDEX(고리번호)) = 유선.소비;
    }
}
uint32_t 유선망집계(unsigned 항목) {
    return 항목 < 5 ? 유선.집계[항목] : 항목 == 5 ? 유선.속도 : 항목 == 6 ? 유선.준비 : 0;
}
