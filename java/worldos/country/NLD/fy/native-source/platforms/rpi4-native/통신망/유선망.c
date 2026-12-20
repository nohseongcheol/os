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
#define 유선저장기(Adres) (*(volatile uint32_t *)(uintptr_t)(0xfd580000ul + (Adres)))
#endif
enum { 고리번호 = 16, 고리개수 = 256, 완충크기 = 2048 };
static struct {
    unsigned char 받기[고리개수][완충크기];
    unsigned char Ferstjoere[고리개수][완충크기];
    uint16_t 소비, 생산;
    int 물리주소, 준비, snelheid;
    uint32_t 집계[5];
    uintptr_t 다음확인;
} 유선 __attribute__((aligned(64)));

static void Syngronisearje(void) {
#ifndef JKOROS_GENET_TEST
    __asm__ volatile("dsb sy" ::: "memory");
#endif
}
static void 캐시정리(void *자료, unsigned lingtemaat, int 받기) {
#ifndef JKOROS_GENET_TEST
    uintptr_t 끝 = (uintptr_t)자료 + lingtemaat;
    for (uintptr_t Adres = (uintptr_t)자료 & ~(uintptr_t)63; Adres < 끝; Adres += 64) {
        if (받기) __asm__ volatile("dc ivac, %0" :: "r"(Adres) : "memory");
        else __asm__ volatile("dc cvac, %0" :: "r"(Adres) : "memory");
    }
#else
    (void)자료; (void)lingtemaat; (void)받기;
#endif
    Syngronisearje();
}
static void 잠깐(void) {
    uintptr_t 끝 = 보드밀리초() + 1;
    while (보드밀리초() < 끝) {}
}
static int 물리전송(unsigned Adres, unsigned 번호, int Skriuwe, unsigned Wearde) {
    uint32_t Kommando = (Skriuwe ? GENET_MDIO_WRITE : GENET_MDIO_READ) |
        (Adres << GENET_MDIO_ADDR_SHIFT) | (번호 << GENET_MDIO_REG_SHIFT) | (Wearde & 65535);
    유선저장기(GENET_MDIO_CMD) = Kommando;
    유선저장기(GENET_MDIO_CMD) = Kommando | GENET_MDIO_START_BUSY;
    uintptr_t 끝 = 보드밀리초() + 20;
    for (;;) {
        uint32_t 상태 = 유선저장기(GENET_MDIO_CMD);
        if (!(상태 & GENET_MDIO_START_BUSY))
            return 상태 & GENET_MDIO_READ_FAILED ? -1 : (int)(상태 & 65535);
        if (보드밀리초() >= 끝) return -1;
    }
}
static int 물리읽기(unsigned 번호) { return 물리전송(유선.물리주소, 번호, 0, 0); }
static int 물리쓰기(unsigned 번호, unsigned Wearde) { return 물리전송(유선.물리주소, 번호, 1, Wearde); }
static int 물리준비(void) {
    유선.물리주소 = -1;
    for (unsigned Adres = 0; Adres < 32; Adres++) {
        int 식별 = 물리전송(Adres, 2, 0, 0);
        if (식별 > 0 && 식별 != 65535) { 유선.물리주소 = Adres; break; }
    }
    if (유선.물리주소 < 0) return -1;
    /* FreeBSD brgphy_bcm54xx_clock_delay: Pi4 uses RGMII-RXID. */
    if (물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_SHADOW_MISC |
        BRGPHY_AUXCTL_SHADOW_MISC << BRGPHY_AUXCTL_MISC_READ_SHIFT) < 0) return -1;
    int Wearde = 물리읽기(BRGPHY_MII_AUXCTL);
    if (Wearde < 0 || 물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_MISC_WRITE_EN |
        BRGPHY_AUXCTL_SHADOW_MISC | (Wearde & BRGPHY_AUXCTL_MISC_DATA_MASK) |
        BRGPHY_AUXCTL_MISC_RGMII_SKEW_EN) < 0) return -1;
    if (물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_CLK_CTRL) < 0) return -1;
    Wearde = 물리읽기(BRGPHY_MII_SHADOW_1C);
    if (Wearde < 0 || 물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_WRITE_EN |
        BRGPHY_SHADOW_1C_CLK_CTRL | (Wearde & BRGPHY_SHADOW_1C_DATA_MASK & ~BRGPHY_SHADOW_1C_GTXCLK_EN)) < 0) return -1;
    /* IEEE 802.3 autonegotiation: advertise full duplex 10/100/1000. */
    if (물리쓰기(4, 0x0141) < 0 || 물리쓰기(9, 0x0200) < 0) return -1;
    return 물리쓰기(BRGPHY_MII_BMCR, BRGPHY_BMCR_AUTOEN | BRGPHY_BMCR_STARTNEG);
}
static void 고리준비(unsigned 바탕) {
    /* Default queue layout from FreeBSD gen_init_{rx,tx}ring. */
    unsigned 고리 = 바탕 + 0xc00 + GENET_DMA_RING_SIZE * 고리번호;
    for (unsigned plak = 0; plak <= 0x30; plak += 4) 유선저장기(고리 + plak) = 0;
    유선저장기(고리 + 0x10) = (고리개수 << 16) | 완충크기;
    유선저장기(고리 + 0x1c) = 고리개수 * GENET_DMA_DESC_SIZE / 4 - 1;
    if (바탕 == GENET_RX_BASE) 유선저장기(고리 + 0x28) = (5 << 16) | (고리개수 >> 4);
    else 유선저장기(고리 + 0x24) = 1;
    유선저장기(바탕 + 0x104c) = 8;
    유선저장기(바탕 + 0x1040) = __BIT(고리번호);
}
static void 받는주소(unsigned 자리) {
    uintptr_t Adres = (uintptr_t)유선.받기[자리];
    캐시정리((void *)Adres, 완충크기, 0);
    유선저장기(GENET_RX_DESC_ADDRESS_LO(자리)) = (uint32_t)Adres;
    유선저장기(GENET_RX_DESC_ADDRESS_HI(자리)) = (uint64_t)Adres >> 32;
    유선저장기(GENET_RX_DESC_STATUS(자리)) = 완충크기 << 16;
}
static err_t 전문보내기(struct netif *Apparaat, struct pbuf *전문) {
    if (!유선.준비 || !netif_is_link_up(Apparaat)) return ERR_RTE;
    unsigned Grutte = 전문->tot_len;
    if (!Grutte || Grutte > 1536) return ERR_BUF;
    uint16_t 소비 = 유선저장기(GENET_TX_DMA_CONS_INDEX(고리번호));
    if ((uint16_t)(유선.생산 - 소비) >= 고리개수 - 1) return ERR_MEM;
    unsigned 자리 = 유선.생산 % 고리개수, 송신길이 = Grutte < 60 ? 60 : Grutte;
    unsigned char *자료 = 유선.Ferstjoere[자리];
    memset(자료, 0, 송신길이);
    if (pbuf_copy_partial(전문, 자료, Grutte, 0) != Grutte) return ERR_BUF;
    캐시정리(자료, 송신길이, 0);
    유선저장기(GENET_TX_DESC_ADDRESS_LO(자리)) = (uint32_t)(uintptr_t)자료;
    유선저장기(GENET_TX_DESC_ADDRESS_HI(자리)) = (uint64_t)(uintptr_t)자료 >> 32;
    유선저장기(GENET_TX_DESC_STATUS(자리)) = (송신길이 << 16) |
        GENET_TX_DESC_STATUS_SOP | GENET_TX_DESC_STATUS_EOP |
        GENET_TX_DESC_STATUS_CRC | GENET_TX_DESC_STATUS_QTAG_MASK;
    Syngronisearje();
    유선.생산++;
    유선저장기(GENET_TX_DMA_PROD_INDEX(고리번호)) = 유선.생산;
    유선.집계[2]++; 유선.집계[3] += Grutte;
    return ERR_OK;
}
int 유선장치있음(void) {
    return 보드실물() && ((유선저장기(GENET_SYS_REV_CTRL) & REV_MAJOR) >> REV_MAJOR_SHIFT) == REV_MAJOR_V5;
}
err_t 유선망준비(struct netif *Apparaat) {
    unsigned char Adres[6];
    if (!유선장치있음() || !보드기계주소(Adres) || (Adres[0] & 1)) return ERR_IF;
    unsigned Som = 0; for (unsigned 순번 = 0; 순번 < 6; 순번++) Som |= Adres[순번];
    if (!Som) return ERR_IF;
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
    유선저장기(GENET_UMAC_MAC0) = (uint32_t)Adres[0] << 24 | (uint32_t)Adres[1] << 16 | Adres[2] << 8 | Adres[3];
    유선저장기(GENET_UMAC_MAC1) = Adres[4] << 8 | Adres[5];
    고리준비(GENET_TX_BASE); 고리준비(GENET_RX_BASE);
    for (unsigned 순번 = 0; 순번 < 고리개수; 순번++) 받는주소(순번);
    Syngronisearje();
    유선저장기(GENET_TX_DMA_CTRL) = GENET_TX_DMA_CTRL_EN | GENET_TX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_RX_DMA_CTRL) = GENET_RX_DMA_CTRL_EN | GENET_RX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_UMAC_MAX_FRAME_LEN) = 1536;
    유선저장기(GENET_RBUF_CTRL) = GENET_RBUF_ALIGN_2B;
    유선저장기(GENET_RBUF_TBUF_SIZE_CTRL) = 1;
    유선저장기(GENET_UMAC_MDF_CTRL) = 0;
    유선저장기(GENET_UMAC_CMD) = GENET_UMAC_CMD_TXEN | GENET_UMAC_CMD_RXEN | GENET_UMAC_CMD_PROMISC;
    Apparaat->name[0] = 'e'; Apparaat->name[1] = 'n'; Apparaat->mtu = 1500;
    Apparaat->hwaddr_len = 6; memcpy(Apparaat->hwaddr, Adres, 6);
    Apparaat->flags = NETIF_FLAG_BROADCAST | NETIF_FLAG_ETHARP | NETIF_FLAG_ETHERNET;
    Apparaat->output = etharp_output; Apparaat->linkoutput = 전문보내기;
    유선.준비 = 1;
    return ERR_OK;
}
void 유선망살피기(struct netif *Apparaat) {
    if (!유선.준비) return;
    uintptr_t 지금 = 보드밀리초();
    if (지금 >= 유선.다음확인) {
        유선.다음확인 = 지금 + 500;
        물리읽기(BRGPHY_MII_BMSR);
        int 상태 = 물리읽기(BRGPHY_MII_BMSR), 보조 = 물리읽기(BRGPHY_MII_AUXSTS);
        unsigned 방식 = 보조 < 0 ? 0 : (보조 & BRGPHY_AUXSTS_AN_RES) >> 8;
        int snelheid = 방식 == 7 ? 1000 : 방식 == 5 ? 100 : 방식 == 2 ? 10 : 0;
        유선.snelheid = 상태 >= 0 && (상태 & BRGPHY_BMSR_LINK) ? snelheid : 0;
        if (유선.snelheid) {
            uint32_t Ynstellings = 유선저장기(GENET_EXT_RGMII_OOB_CTRL);
            Ynstellings &= ~(GENET_EXT_RGMII_OOB_OOB_DISABLE | GENET_EXT_RGMII_OOB_ID_MODE_DISABLE);
            유선저장기(GENET_EXT_RGMII_OOB_CTRL) = Ynstellings | GENET_EXT_RGMII_OOB_RGMII_LINK | GENET_EXT_RGMII_OOB_RGMII_MODE_EN;
            Ynstellings = 유선저장기(GENET_UMAC_CMD) & ~GENET_UMAC_CMD_SPEED;
            유선저장기(GENET_UMAC_CMD) = Ynstellings | (snelheid == 1000 ? GENET_UMAC_CMD_SPEED_1000 : snelheid == 100 ? GENET_UMAC_CMD_SPEED_100 : 0);
            if (!netif_is_link_up(Apparaat)) netif_set_link_up(Apparaat);
        } else if (netif_is_link_up(Apparaat)) netif_set_link_down(Apparaat);
    }
    uint16_t 생산 = 유선저장기(GENET_RX_DMA_PROD_INDEX(고리번호));
    unsigned 남음 = (uint16_t)(생산 - 유선.소비);
    if (남음 > 고리개수) { 유선.집계[4]++; return; }
    for (unsigned 고리순번 = 0; 고리순번 < 남음 && 고리순번 < 32; 고리순번++) {
        unsigned 자리 = 유선.소비 % 고리개수;
        Syngronisearje();
        uint32_t 상태 = 유선저장기(GENET_RX_DESC_STATUS(자리));
        unsigned lingtemaat = (상태 & GENET_RX_DESC_STATUS_BUFLEN_MASK) >> GENET_RX_DESC_STATUS_BUFLEN_SHIFT;
        uint32_t 경계 = GENET_RX_DESC_STATUS_SOP | GENET_RX_DESC_STATUS_EOP;
        if ((상태 & (경계 | GENET_RX_DESC_STATUS_RX_ERROR)) != 경계 || lingtemaat < 16 || lingtemaat > 1538) 유선.집계[4]++;
        else {
            캐시정리(유선.받기[자리], lingtemaat, 1);
            struct pbuf *자료 = pbuf_alloc(PBUF_RAW, lingtemaat - 2, PBUF_POOL);
            if (!자료) 유선.집계[4]++;
            else if (pbuf_take(자료, 유선.받기[자리] + 2, lingtemaat - 2) != ERR_OK || Apparaat->input(자료, Apparaat) != ERR_OK) {
                pbuf_free(자료); 유선.집계[4]++;
            } else { 유선.집계[0]++; 유선.집계[1] += lingtemaat - 2; }
        }
        받는주소(자리); Syngronisearje(); 유선.소비++;
        유선저장기(GENET_RX_DMA_CONS_INDEX(고리번호)) = 유선.소비;
    }
}
uint32_t 유선망집계(unsigned 항목) {
    return 항목 < 5 ? 유선.집계[항목] : 항목 == 5 ? 유선.snelheid : 항목 == 6 ? 유선.준비 : 0;
}
