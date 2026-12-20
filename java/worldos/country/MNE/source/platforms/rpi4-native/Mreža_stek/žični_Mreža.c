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
#include "žični_Mreža.h"
#include "string.h"
#include "lwip/etharp.h"
#define __BIT(고리순번) (UINT32_C(1) << (고리순번))
#include "../vendor/freebsd-genet/if_genetreg.h"
#include "../vendor/freebsd-genet/brgphyreg.h"

extern uintptr_t 보드밀리초(void);
extern int 보드실물(void);
extern int Tabla_apsolutna_adresa(unsigned char *);
#ifndef 유선저장기
#define 유선저장기(adresa) (*(volatile uint32_t *)(uintptr_t)(0xfd580000ul + (adresa)))
#endif
enum { 고리번호 = 16, Loop_COUNT = 256, veličina_bafera = 2048 };
static struct {
    unsigned char primiti[Loop_COUNT][veličina_bafera];
    unsigned char poslati[Loop_COUNT][veličina_bafera];
    uint16_t iskoristiti_VALUE, 생산;
    int 물리주소, Pripremi, brzina;
    uint32_t 집계[5];
    uintptr_t verifikovati_Dalje_stavka;
} žični_VALUE __attribute__((aligned(64)));

static void sinhronizovati(void) {
#ifndef JKOROS_GENET_TEST
    __asm__ volatile("dsb sy" ::: "memory");
#endif
}
static void CLEAN_keš(void *podaci, unsigned 길이, int primiti) {
#ifndef JKOROS_GENET_TEST
    uintptr_t 끝 = (uintptr_t)podaci + 길이;
    for (uintptr_t adresa = (uintptr_t)podaci & ~(uintptr_t)63; adresa < 끝; adresa += 64) {
        if (primiti) __asm__ volatile("dc ivac, %0" :: "r"(adresa) : "memory");
        else __asm__ volatile("dc cvac, %0" :: "r"(adresa) : "memory");
    }
#else
    (void)podaci; (void)길이; (void)primiti;
#endif
    sinhronizovati();
}
static void 잠깐(void) {
    uintptr_t 끝 = 보드밀리초() + 1;
    while (보드밀리초() < 끝) {}
}
static int 물리전송(unsigned adresa, unsigned INDEX, int 쓰기, unsigned VALUE) {
    uint32_t komanda = (쓰기 ? GENET_MDIO_WRITE : GENET_MDIO_READ) |
        (adresa << GENET_MDIO_ADDR_SHIFT) | (INDEX << GENET_MDIO_REG_SHIFT) | (VALUE & 65535);
    유선저장기(GENET_MDIO_CMD) = komanda;
    유선저장기(GENET_MDIO_CMD) = komanda | GENET_MDIO_START_BUSY;
    uintptr_t 끝 = 보드밀리초() + 20;
    for (;;) {
        uint32_t Status_VALUE = 유선저장기(GENET_MDIO_CMD);
        if (!(Status_VALUE & GENET_MDIO_START_BUSY))
            return Status_VALUE & GENET_MDIO_READ_FAILED ? -1 : (int)(Status_VALUE & 65535);
        if (보드밀리초() >= 끝) return -1;
    }
}
static int 물리읽기(unsigned INDEX) { return 물리전송(žični_VALUE.물리주소, INDEX, 0, 0); }
static int 물리쓰기(unsigned INDEX, unsigned VALUE) { return 물리전송(žični_VALUE.물리주소, INDEX, 1, VALUE); }
static int 물리준비(void) {
    žični_VALUE.물리주소 = -1;
    for (unsigned adresa = 0; adresa < 32; adresa++) {
        int 식별 = 물리전송(adresa, 2, 0, 0);
        if (식별 > 0 && 식별 != 65535) { žični_VALUE.물리주소 = adresa; break; }
    }
    if (žični_VALUE.물리주소 < 0) return -1;
    /* FreeBSD brgphy_bcm54xx_clock_delay: Pi4 uses RGMII-RXID. */
    if (물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_SHADOW_MISC |
        BRGPHY_AUXCTL_SHADOW_MISC << BRGPHY_AUXCTL_MISC_READ_SHIFT) < 0) return -1;
    int VALUE = 물리읽기(BRGPHY_MII_AUXCTL);
    if (VALUE < 0 || 물리쓰기(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_MISC_WRITE_EN |
        BRGPHY_AUXCTL_SHADOW_MISC | (VALUE & BRGPHY_AUXCTL_MISC_DATA_MASK) |
        BRGPHY_AUXCTL_MISC_RGMII_SKEW_EN) < 0) return -1;
    if (물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_CLK_CTRL) < 0) return -1;
    VALUE = 물리읽기(BRGPHY_MII_SHADOW_1C);
    if (VALUE < 0 || 물리쓰기(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_WRITE_EN |
        BRGPHY_SHADOW_1C_CLK_CTRL | (VALUE & BRGPHY_SHADOW_1C_DATA_MASK & ~BRGPHY_SHADOW_1C_GTXCLK_EN)) < 0) return -1;
    /* IEEE 802.3 autonegotiation: advertise full duplex 10/100/1000. */
    if (물리쓰기(4, 0x0141) < 0 || 물리쓰기(9, 0x0200) < 0) return -1;
    return 물리쓰기(BRGPHY_MII_BMCR, BRGPHY_BMCR_AUTOEN | BRGPHY_BMCR_STARTNEG);
}
static void Pripremi_Loop(unsigned poster_VALUE) {
    /* Default queue layout from FreeBSD gen_init_{rx,tx}ring. */
    unsigned Loop_VALUE = poster_VALUE + 0xc00 + GENET_DMA_RING_SIZE * 고리번호;
    for (unsigned pozicija = 0; pozicija <= 0x30; pozicija += 4) 유선저장기(Loop_VALUE + pozicija) = 0;
    유선저장기(Loop_VALUE + 0x10) = (Loop_COUNT << 16) | veličina_bafera;
    유선저장기(Loop_VALUE + 0x1c) = Loop_COUNT * GENET_DMA_DESC_SIZE / 4 - 1;
    if (poster_VALUE == GENET_RX_BASE) 유선저장기(Loop_VALUE + 0x28) = (5 << 16) | (Loop_COUNT >> 4);
    else 유선저장기(Loop_VALUE + 0x24) = 1;
    유선저장기(poster_VALUE + 0x104c) = 8;
    유선저장기(poster_VALUE + 0x1040) = __BIT(고리번호);
}
static void 받는주소(unsigned indeks_pozicije) {
    uintptr_t adresa = (uintptr_t)žični_VALUE.primiti[indeks_pozicije];
    CLEAN_keš((void *)adresa, veličina_bafera, 0);
    유선저장기(GENET_RX_DESC_ADDRESS_LO(indeks_pozicije)) = (uint32_t)adresa;
    유선저장기(GENET_RX_DESC_ADDRESS_HI(indeks_pozicije)) = (uint64_t)adresa >> 32;
    유선저장기(GENET_RX_DESC_STATUS(indeks_pozicije)) = veličina_bafera << 16;
}
static err_t poslati_datagram(struct netif *uređaj_VALUE, struct pbuf *datagram) {
    if (!žični_VALUE.Pripremi || !netif_is_link_up(uređaj_VALUE)) return ERR_RTE;
    unsigned promeniti_veličinu = datagram->tot_len;
    if (!promeniti_veličinu || promeniti_veličinu > 1536) return ERR_BUF;
    uint16_t iskoristiti_VALUE = 유선저장기(GENET_TX_DMA_CONS_INDEX(고리번호));
    if ((uint16_t)(žični_VALUE.생산 - iskoristiti_VALUE) >= Loop_COUNT - 1) return ERR_MEM;
    unsigned indeks_pozicije = žični_VALUE.생산 % Loop_COUNT, 송신길이 = promeniti_veličinu < 60 ? 60 : promeniti_veličinu;
    unsigned char *podaci = žični_VALUE.poslati[indeks_pozicije];
    memset(podaci, 0, 송신길이);
    if (pbuf_copy_partial(datagram, podaci, promeniti_veličinu, 0) != promeniti_veličinu) return ERR_BUF;
    CLEAN_keš(podaci, 송신길이, 0);
    유선저장기(GENET_TX_DESC_ADDRESS_LO(indeks_pozicije)) = (uint32_t)(uintptr_t)podaci;
    유선저장기(GENET_TX_DESC_ADDRESS_HI(indeks_pozicije)) = (uint64_t)(uintptr_t)podaci >> 32;
    유선저장기(GENET_TX_DESC_STATUS(indeks_pozicije)) = (송신길이 << 16) |
        GENET_TX_DESC_STATUS_SOP | GENET_TX_DESC_STATUS_EOP |
        GENET_TX_DESC_STATUS_CRC | GENET_TX_DESC_STATUS_QTAG_MASK;
    sinhronizovati();
    žični_VALUE.생산++;
    유선저장기(GENET_TX_DMA_PROD_INDEX(고리번호)) = žični_VALUE.생산;
    žični_VALUE.집계[2]++; žični_VALUE.집계[3] += promeniti_veličinu;
    return ERR_OK;
}
int 유선장치있음(void) {
    return 보드실물() && ((유선저장기(GENET_SYS_REV_CTRL) & REV_MAJOR) >> REV_MAJOR_SHIFT) == REV_MAJOR_V5;
}
err_t Pripremi_žični_Mreža(struct netif *uređaj_VALUE) {
    unsigned char adresa[6];
    if (!유선장치있음() || !Tabla_apsolutna_adresa(adresa) || (adresa[0] & 1)) return ERR_IF;
    unsigned SUM_VALUE = 0; for (unsigned 순번 = 0; 순번 < 6; 순번++) SUM_VALUE |= adresa[순번];
    if (!SUM_VALUE) return ERR_IF;
    memset(&žični_VALUE, 0, sizeof(žični_VALUE));
    유선저장기(GENET_INTRL2_CPU_SET_MASK) = UINT32_MAX;
    유선저장기(GENET_RX_DMA_CTRL) = 유선저장기(GENET_TX_DMA_CTRL) = 0;
    uint32_t početno_stanje = 유선저장기(GENET_SYS_RBUF_FLUSH_CTRL);
    유선저장기(GENET_SYS_RBUF_FLUSH_CTRL) = početno_stanje | GENET_SYS_RBUF_FLUSH_RESET; 잠깐();
    유선저장기(GENET_SYS_RBUF_FLUSH_CTRL) = početno_stanje & ~GENET_SYS_RBUF_FLUSH_RESET; 잠깐();
    유선저장기(GENET_SYS_RBUF_FLUSH_CTRL) = 0; 잠깐();
    유선저장기(GENET_UMAC_CMD) = 0;
    유선저장기(GENET_UMAC_CMD) = GENET_UMAC_CMD_LCL_LOOP_EN | GENET_UMAC_CMD_SW_RESET; 잠깐();
    유선저장기(GENET_UMAC_CMD) = 0;
    유선저장기(GENET_UMAC_MIB_CTRL) = 7;
    유선저장기(GENET_UMAC_MIB_CTRL) = 0;
    유선저장기(GENET_SYS_PORT_CTRL) = GENET_SYS_PORT_MODE_EXT_GPHY;
    if (물리준비() < 0) return ERR_IF;
    유선저장기(GENET_UMAC_MAC0) = (uint32_t)adresa[0] << 24 | (uint32_t)adresa[1] << 16 | adresa[2] << 8 | adresa[3];
    유선저장기(GENET_UMAC_MAC1) = adresa[4] << 8 | adresa[5];
    Pripremi_Loop(GENET_TX_BASE); Pripremi_Loop(GENET_RX_BASE);
    for (unsigned 순번 = 0; 순번 < Loop_COUNT; 순번++) 받는주소(순번);
    sinhronizovati();
    유선저장기(GENET_TX_DMA_CTRL) = GENET_TX_DMA_CTRL_EN | GENET_TX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_RX_DMA_CTRL) = GENET_RX_DMA_CTRL_EN | GENET_RX_DMA_CTRL_RBUF_EN(고리번호);
    유선저장기(GENET_UMAC_MAX_FRAME_LEN) = 1536;
    유선저장기(GENET_RBUF_CTRL) = GENET_RBUF_ALIGN_2B;
    유선저장기(GENET_RBUF_TBUF_SIZE_CTRL) = 1;
    유선저장기(GENET_UMAC_MDF_CTRL) = 0;
    유선저장기(GENET_UMAC_CMD) = GENET_UMAC_CMD_TXEN | GENET_UMAC_CMD_RXEN | GENET_UMAC_CMD_PROMISC;
    uređaj_VALUE->name[0] = 'e'; uređaj_VALUE->name[1] = 'n'; uređaj_VALUE->mtu = 1500;
    uređaj_VALUE->hwaddr_len = 6; memcpy(uređaj_VALUE->hwaddr, adresa, 6);
    uređaj_VALUE->flags = NETIF_FLAG_BROADCAST | NETIF_FLAG_ETHARP | NETIF_FLAG_ETHERNET;
    uređaj_VALUE->output = etharp_output; uređaj_VALUE->linkoutput = poslati_datagram;
    žični_VALUE.Pripremi = 1;
    return ERR_OK;
}
void 유선망살피기(struct netif *uređaj_VALUE) {
    if (!žični_VALUE.Pripremi) return;
    uintptr_t NOW_VALUE = 보드밀리초();
    if (NOW_VALUE >= žični_VALUE.verifikovati_Dalje_stavka) {
        žični_VALUE.verifikovati_Dalje_stavka = NOW_VALUE + 500;
        물리읽기(BRGPHY_MII_BMSR);
        int Status_VALUE = 물리읽기(BRGPHY_MII_BMSR), 보조 = 물리읽기(BRGPHY_MII_AUXSTS);
        unsigned metod_MODE = 보조 < 0 ? 0 : (보조 & BRGPHY_AUXSTS_AN_RES) >> 8;
        int brzina = metod_MODE == 7 ? 1000 : metod_MODE == 5 ? 100 : metod_MODE == 2 ? 10 : 0;
        žični_VALUE.brzina = Status_VALUE >= 0 && (Status_VALUE & BRGPHY_BMSR_LINK) ? brzina : 0;
        if (žični_VALUE.brzina) {
            uint32_t Postavke = 유선저장기(GENET_EXT_RGMII_OOB_CTRL);
            Postavke &= ~(GENET_EXT_RGMII_OOB_OOB_DISABLE | GENET_EXT_RGMII_OOB_ID_MODE_DISABLE);
            유선저장기(GENET_EXT_RGMII_OOB_CTRL) = Postavke | GENET_EXT_RGMII_OOB_RGMII_LINK | GENET_EXT_RGMII_OOB_RGMII_MODE_EN;
            Postavke = 유선저장기(GENET_UMAC_CMD) & ~GENET_UMAC_CMD_SPEED;
            유선저장기(GENET_UMAC_CMD) = Postavke | (brzina == 1000 ? GENET_UMAC_CMD_SPEED_1000 : brzina == 100 ? GENET_UMAC_CMD_SPEED_100 : 0);
            if (!netif_is_link_up(uređaj_VALUE)) netif_set_link_up(uređaj_VALUE);
        } else if (netif_is_link_up(uređaj_VALUE)) netif_set_link_down(uređaj_VALUE);
    }
    uint16_t 생산 = 유선저장기(GENET_RX_DMA_PROD_INDEX(고리번호));
    unsigned 남음 = (uint16_t)(생산 - žični_VALUE.iskoristiti_VALUE);
    if (남음 > Loop_COUNT) { žični_VALUE.집계[4]++; return; }
    for (unsigned 고리순번 = 0; 고리순번 < 남음 && 고리순번 < 32; 고리순번++) {
        unsigned indeks_pozicije = žični_VALUE.iskoristiti_VALUE % Loop_COUNT;
        sinhronizovati();
        uint32_t Status_VALUE = 유선저장기(GENET_RX_DESC_STATUS(indeks_pozicije));
        unsigned 길이 = (Status_VALUE & GENET_RX_DESC_STATUS_BUFLEN_MASK) >> GENET_RX_DESC_STATUS_BUFLEN_SHIFT;
        uint32_t 경계 = GENET_RX_DESC_STATUS_SOP | GENET_RX_DESC_STATUS_EOP;
        if ((Status_VALUE & (경계 | GENET_RX_DESC_STATUS_RX_ERROR)) != 경계 || 길이 < 16 || 길이 > 1538) žični_VALUE.집계[4]++;
        else {
            CLEAN_keš(žični_VALUE.primiti[indeks_pozicije], 길이, 1);
            struct pbuf *podaci = pbuf_alloc(PBUF_RAW, 길이 - 2, PBUF_POOL);
            if (!podaci) žični_VALUE.집계[4]++;
            else if (pbuf_take(podaci, žični_VALUE.primiti[indeks_pozicije] + 2, 길이 - 2) != ERR_OK || uređaj_VALUE->input(podaci, uređaj_VALUE) != ERR_OK) {
                pbuf_free(podaci); žični_VALUE.집계[4]++;
            } else { žični_VALUE.집계[0]++; žični_VALUE.집계[1] += 길이 - 2; }
        }
        받는주소(indeks_pozicije); sinhronizovati(); žični_VALUE.iskoristiti_VALUE++;
        유선저장기(GENET_RX_DMA_CONS_INDEX(고리번호)) = žični_VALUE.iskoristiti_VALUE;
    }
}
uint32_t 유선망집계(unsigned stavka_VALUE) {
    return stavka_VALUE < 5 ? žični_VALUE.집계[stavka_VALUE] : stavka_VALUE == 5 ? žični_VALUE.brzina : stavka_VALUE == 6 ? žični_VALUE.Pripremi : 0;
}
