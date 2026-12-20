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
#include "तार_सहितको_सञ्जाल.h"
#include "string.h"
#include "lwip/etharp.h"
#define __BIT(고리순번) (UINT32_C(1) << (고리순번))
#include "../vendor/freebsd-genet/if_genetreg.h"
#include "../vendor/freebsd-genet/brgphyreg.h"

extern uintptr_t 보드밀리초(void);
extern int 보드실물(void);
extern int बोर्ड_मेशिन_ठेगाना(unsigned char *);
#ifndef 유선저장기
#define 유선저장기(ठेगाना) (*(volatile uint32_t *)(uintptr_t)(0xfd580000ul + (ठेगाना)))
#endif
enum { 고리번호 = 16, 고리개수 = 256, बफर_साइज = 2048 };
static struct {
    unsigned char 받기[고리개수][बफर_साइज];
    unsigned char पठाउनुहोस्[고리개수][बफर_साइज];
    uint16_t 소비, 생산;
    int 물리주소, तयार_गर्नुहोस्, 속도;
    uint32_t 집계[5];
    uintptr_t रुजू_गर्नुहोस्_अर्को_वस्तु;
} तार_सहितको_मान __attribute__((aligned(64)));

static void समक्रमित(void) {
#ifndef JKOROS_GENET_TEST
    __asm__ volatile("dsb sy" ::: "memory");
#endif
}
static void स्पष्ट_क्यास(void *लगत, unsigned लम्बाइ_मान, int 받기) {
#ifndef JKOROS_GENET_TEST
    uintptr_t 끝 = (uintptr_t)लगत + लम्बाइ_मान;
    for (uintptr_t ठेगाना = (uintptr_t)लगत & ~(uintptr_t)63; ठेगाना < 끝; ठेगाना += 64) {
        if (받기) __asm__ volatile("dc ivac, %0" :: "r"(ठेगाना) : "memory");
        else __asm__ volatile("dc cvac, %0" :: "r"(ठेगाना) : "memory");
    }
#else
    (void)लगत; (void)लम्बाइ_मान; (void)받기;
#endif
    समक्रमित();
}
static void 잠깐(void) {
    uintptr_t 끝 = 보드밀리초() + 1;
    while (보드밀리초() < 끝) {}
}
static int 물리전송(unsigned ठेगाना, unsigned अनुक्रमणिका, int लेख्नुहोस्, unsigned मान) {
    uint32_t आदेश = (लेख्नुहोस् ? GENET_MDIO_WRITE : GENET_MDIO_READ) |
        (ठेगाना << GENET_MDIO_ADDR_SHIFT) | (अनुक्रमणिका << GENET_MDIO_REG_SHIFT) | (मान & 65535);
    유선저장기(GENET_MDIO_CMD) = आदेश;
    유선저장기(GENET_MDIO_CMD) = आदेश | GENET_MDIO_START_BUSY;
    uintptr_t 끝 = 보드밀리초() + 20;
    for (;;) {
        uint32_t स्थिति_मान = 유선저장기(GENET_MDIO_CMD);
        if (!(स्थिति_मान & GENET_MDIO_START_BUSY))
            return स्थिति_मान & GENET_MDIO_READ_FAILED ? -1 : (int)(स्थिति_मान & 65535);
        if (보드밀리초() >= 끝) return -1;
    }
}
static int 물리읽기(unsigned अनुक्रमणिका) { return 물리전송(तार_सहितको_मान.물리주소, अनुक्रमणिका, 0, 0); }
static int 물리쓰기(unsigned अनुक्रमणिका, unsigned मान) { return 물리전송(तार_सहितको_मान.물리주소, अनुक्रमणिका, 1, मान); }
static int 물리준비(void) {
    तार_सहितको_मान.물리주소 = -1;
    for (unsigned ठेगाना = 0; ठेगाना < 32; ठेगाना++) {
        int 식별 = 물리전송(ठेगाना, 2, 0, 0);
        if (식별 > 0 && 식별 != 65535) { तार_सहितको_मान.물리주소 = ठेगाना; break; }
    }
    if (तार_सहितको_मान.물리주소 < 0) return -1;
    /* FreeBSD brgphy_bcm54xx_clock_delay: Pi4 uses RGMII-RXID. */
    if (물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_SHADOW_MISC |
        BRGPHY_AUXCTL_SHADOW_MISC << BRGPHY_AUXCTL_MISC_READ_SHIFT) < 0) return -1;
    int मान = 물리읽기(BRGPHY_MII_AUXCTL);
    if (मान < 0 || 물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_MISC_WRITE_EN |
        BRGPHY_AUXCTL_SHADOW_MISC | (मान & BRGPHY_AUXCTL_MISC_DATA_MASK) |
        BRGPHY_AUXCTL_MISC_RGMII_SKEW_EN) < 0) return -1;
    if (물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_CLK_CTRL) < 0) return -1;
    मान = 물리읽기(BRGPHY_MII_SHADOW_1C);
    if (मान < 0 || 물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_WRITE_EN |
        BRGPHY_SHADOW_1C_CLK_CTRL | (मान & BRGPHY_SHADOW_1C_DATA_MASK & ~BRGPHY_SHADOW_1C_GTXCLK_EN)) < 0) return -1;
    /* IEEE 802.3 autonegotiation: advertise full duplex 10/100/1000. */
    if (물리쓰기(4, 0x0141) < 0 || 물리쓰기(9, 0x0200) < 0) return -1;
    return 물리쓰기(BRGPHY_MII_BMCR, BRGPHY_BMCR_AUTOEN | BRGPHY_BMCR_STARTNEG);
}
static void तयार_गर्नुहोस्_लुप(unsigned वालपेपर_मान) {
    /* Default queue layout from FreeBSD gen_init_{rx,tx}ring. */
    unsigned लुप_मान = वालपेपर_मान + 0xc00 + GENET_DMA_RING_SIZE * 고리번호;
    for (unsigned स्थिति = 0; स्थिति <= 0x30; स्थिति += 4) 유선저장기(लुप_मान + स्थिति) = 0;
    유선저장기(लुप_मान + 0x10) = (고리개수 << 16) | बफर_साइज;
    유선저장기(लुप_मान + 0x1c) = 고리개수 * GENET_DMA_DESC_SIZE / 4 - 1;
    if (वालपेपर_मान == GENET_RX_BASE) 유선저장기(लुप_मान + 0x28) = (5 << 16) | (고리개수 >> 4);
    else 유선저장기(लुप_मान + 0x24) = 1;
    유선저장기(वालपेपर_मान + 0x104c) = 8;
    유선저장기(वालपेपर_मान + 0x1040) = __BIT(고리번호);
}
static void 받는주소(unsigned राख्नुहोस्_अनुक्रमणिका) {
    uintptr_t ठेगाना = (uintptr_t)तार_सहितको_मान.받기[राख्नुहोस्_अनुक्रमणिका];
    स्पष्ट_क्यास((void *)ठेगाना, बफर_साइज, 0);
    유선저장기(GENET_RX_DESC_ADDRESS_LO(राख्नुहोस्_अनुक्रमणिका)) = (uint32_t)ठेगाना;
    유선저장기(GENET_RX_DESC_ADDRESS_HI(राख्नुहोस्_अनुक्रमणिका)) = (uint64_t)ठेगाना >> 32;
    유선저장기(GENET_RX_DESC_STATUS(राख्नुहोस्_अनुक्रमणिका)) = बफर_साइज << 16;
}
static err_t 전문보내기(struct netif *मोबाइल_मान, struct pbuf *전문) {
    if (!तार_सहितको_मान.तयार_गर्नुहोस् || !netif_is_link_up(मोबाइल_मान)) return ERR_RTE;
    unsigned आकार = 전문->tot_len;
    if (!आकार || आकार > 1536) return ERR_BUF;
    uint16_t 소비 = 유선저장기(GENET_TX_DMA_CONS_INDEX(고리번호));
    if ((uint16_t)(तार_सहितको_मान.생산 - 소비) >= 고리개수 - 1) return ERR_MEM;
    unsigned राख्नुहोस्_अनुक्रमणिका = तार_सहितको_मान.생산 % 고리개수, 송신길이 = आकार < 60 ? 60 : आकार;
    unsigned char *लगत = तार_सहितको_मान.पठाउनुहोस्[राख्नुहोस्_अनुक्रमणिका];
    memset(लगत, 0, 송신길이);
    if (pbuf_copy_partial(전문, लगत, आकार, 0) != आकार) return ERR_BUF;
    स्पष्ट_क्यास(लगत, 송신길이, 0);
    유선저장기(GENET_TX_DESC_ADDRESS_LO(राख्नुहोस्_अनुक्रमणिका)) = (uint32_t)(uintptr_t)लगत;
    유선저장기(GENET_TX_DESC_ADDRESS_HI(राख्नुहोस्_अनुक्रमणिका)) = (uint64_t)(uintptr_t)लगत >> 32;
    유선저장기(GENET_TX_DESC_STATUS(राख्नुहोस्_अनुक्रमणिका)) = (송신길이 << 16) |
        GENET_TX_DESC_STATUS_SOP | GENET_TX_DESC_STATUS_EOP |
        GENET_TX_DESC_STATUS_CRC | GENET_TX_DESC_STATUS_QTAG_MASK;
    समक्रमित();
    तार_सहितको_मान.생산++;
    유선저장기(GENET_TX_DMA_PROD_INDEX(고리번호)) = तार_सहितको_मान.생산;
    तार_सहितको_मान.집계[2]++; तार_सहितको_मान.집계[3] += आकार;
    return ERR_OK;
}
int 유선장치있음(void) {
    return 보드실물() && ((유선저장기(GENET_SYS_REV_CTRL) & REV_MAJOR) >> REV_MAJOR_SHIFT) == REV_MAJOR_V5;
}
err_t तयार_गर्नुहोस्_तार_सहितको_सञ्जाल(struct netif *मोबाइल_मान) {
    unsigned char ठेगाना[6];
    if (!유선장치있음() || !बोर्ड_मेशिन_ठेगाना(ठेगाना) || (ठेगाना[0] & 1)) return ERR_IF;
    unsigned योगफल = 0; for (unsigned 순번 = 0; 순번 < 6; 순번++) योगफल |= ठेगाना[순번];
    if (!योगफल) return ERR_IF;
    memset(&तार_सहितको_मान, 0, sizeof(तार_सहितको_मान));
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
    유선저장기(GENET_UMAC_MAC0) = (uint32_t)ठेगाना[0] << 24 | (uint32_t)ठेगाना[1] << 16 | ठेगाना[2] << 8 | ठेगाना[3];
    유선저장기(GENET_UMAC_MAC1) = ठेगाना[4] << 8 | ठेगाना[5];
    तयार_गर्नुहोस्_लुप(GENET_TX_BASE); तयार_गर्नुहोस्_लुप(GENET_RX_BASE);
    for (unsigned 순번 = 0; 순번 < 고리개수; 순번++) 받는주소(순번);
    समक्रमित();
    유선저장기(GENET_TX_DMA_CTRL) = GENET_TX_DMA_CTRL_EN | GENET_TX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_RX_DMA_CTRL) = GENET_RX_DMA_CTRL_EN | GENET_RX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_UMAC_MAX_FRAME_LEN) = 1536;
    유선저장기(GENET_RBUF_CTRL) = GENET_RBUF_ALIGN_2B;
    유선저장기(GENET_RBUF_TBUF_SIZE_CTRL) = 1;
    유선저장기(GENET_UMAC_MDF_CTRL) = 0;
    유선저장기(GENET_UMAC_CMD) = GENET_UMAC_CMD_TXEN | GENET_UMAC_CMD_RXEN | GENET_UMAC_CMD_PROMISC;
    मोबाइल_मान->name[0] = 'e'; मोबाइल_मान->name[1] = 'n'; मोबाइल_मान->mtu = 1500;
    मोबाइल_मान->hwaddr_len = 6; memcpy(मोबाइल_मान->hwaddr, ठेगाना, 6);
    मोबाइल_मान->flags = NETIF_FLAG_BROADCAST | NETIF_FLAG_ETHARP | NETIF_FLAG_ETHERNET;
    मोबाइल_मान->output = etharp_output; मोबाइल_मान->linkoutput = 전문보내기;
    तार_सहितको_मान.तयार_गर्नुहोस् = 1;
    return ERR_OK;
}
void 유선망살피기(struct netif *मोबाइल_मान) {
    if (!तार_सहितको_मान.तयार_गर्नुहोस्) return;
    uintptr_t अहिले = 보드밀리초();
    if (अहिले >= तार_सहितको_मान.रुजू_गर्नुहोस्_अर्को_वस्तु) {
        तार_सहितको_मान.रुजू_गर्नुहोस्_अर्को_वस्तु = अहिले + 500;
        물리읽기(BRGPHY_MII_BMSR);
        int स्थिति_मान = 물리읽기(BRGPHY_MII_BMSR), 보조 = 물리읽기(BRGPHY_MII_AUXSTS);
        unsigned तरिका_मोड = 보조 < 0 ? 0 : (보조 & BRGPHY_AUXSTS_AN_RES) >> 8;
        int 속도 = तरिका_मोड == 7 ? 1000 : तरिका_मोड == 5 ? 100 : तरिका_मोड == 2 ? 10 : 0;
        तार_सहितको_मान.속도 = स्थिति_मान >= 0 && (स्थिति_मान & BRGPHY_BMSR_LINK) ? 속도 : 0;
        if (तार_सहितको_मान.속도) {
            uint32_t सेटिङ = 유선저장기(GENET_EXT_RGMII_OOB_CTRL);
            सेटिङ &= ~(GENET_EXT_RGMII_OOB_OOB_DISABLE | GENET_EXT_RGMII_OOB_ID_MODE_DISABLE);
            유선저장기(GENET_EXT_RGMII_OOB_CTRL) = सेटिङ | GENET_EXT_RGMII_OOB_RGMII_LINK | GENET_EXT_RGMII_OOB_RGMII_MODE_EN;
            सेटिङ = 유선저장기(GENET_UMAC_CMD) & ~GENET_UMAC_CMD_SPEED;
            유선저장기(GENET_UMAC_CMD) = सेटिङ | (속도 == 1000 ? GENET_UMAC_CMD_SPEED_1000 : 속도 == 100 ? GENET_UMAC_CMD_SPEED_100 : 0);
            if (!netif_is_link_up(मोबाइल_मान)) netif_set_link_up(मोबाइल_मान);
        } else if (netif_is_link_up(मोबाइल_मान)) netif_set_link_down(मोबाइल_मान);
    }
    uint16_t 생산 = 유선저장기(GENET_RX_DMA_PROD_INDEX(고리번호));
    unsigned 남음 = (uint16_t)(생산 - तार_सहितको_मान.소비);
    if (남음 > 고리개수) { तार_सहितको_मान.집계[4]++; return; }
    for (unsigned 고리순번 = 0; 고리순번 < 남음 && 고리순번 < 32; 고리순번++) {
        unsigned राख्नुहोस्_अनुक्रमणिका = तार_सहितको_मान.소비 % 고리개수;
        समक्रमित();
        uint32_t स्थिति_मान = 유선저장기(GENET_RX_DESC_STATUS(राख्नुहोस्_अनुक्रमणिका));
        unsigned लम्बाइ_मान = (स्थिति_मान & GENET_RX_DESC_STATUS_BUFLEN_MASK) >> GENET_RX_DESC_STATUS_BUFLEN_SHIFT;
        uint32_t 경계 = GENET_RX_DESC_STATUS_SOP | GENET_RX_DESC_STATUS_EOP;
        if ((स्थिति_मान & (경계 | GENET_RX_DESC_STATUS_RX_ERROR)) != 경계 || लम्बाइ_मान < 16 || लम्बाइ_मान > 1538) तार_सहितको_मान.집계[4]++;
        else {
            स्पष्ट_क्यास(तार_सहितको_मान.받기[राख्नुहोस्_अनुक्रमणिका], लम्बाइ_मान, 1);
            struct pbuf *लगत = pbuf_alloc(PBUF_RAW, लम्बाइ_मान - 2, PBUF_POOL);
            if (!लगत) तार_सहितको_मान.집계[4]++;
            else if (pbuf_take(लगत, तार_सहितको_मान.받기[राख्नुहोस्_अनुक्रमणिका] + 2, लम्बाइ_मान - 2) != ERR_OK || मोबाइल_मान->input(लगत, मोबाइल_मान) != ERR_OK) {
                pbuf_free(लगत); तार_सहितको_मान.집계[4]++;
            } else { तार_सहितको_मान.집계[0]++; तार_सहितको_मान.집계[1] += लम्बाइ_मान - 2; }
        }
        받는주소(राख्नुहोस्_अनुक्रमणिका); समक्रमित(); तार_सहितको_मान.소비++;
        유선저장기(GENET_RX_DMA_CONS_INDEX(고리번호)) = तार_सहितको_मान.소비;
    }
}
uint32_t 유선망집계(unsigned प्रविष्टि_मान) {
    return प्रविष्टि_मान < 5 ? तार_सहितको_मान.집계[प्रविष्टि_मान] : प्रविष्टि_मान == 5 ? तार_सहितको_मान.속도 : प्रविष्टि_मान == 6 ? तार_सहितको_मान.तयार_गर्नुहोस् : 0;
}
