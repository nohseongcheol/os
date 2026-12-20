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

#include "../التسمية/أسماء_الربط_الآلي.h"
#include "سلكي_شبكة.h"
#include "string.h"
#include "lwip/etharp.h"
#define __BIT(ترتيب_الدورة) (UINT32_C(1) << (ترتيب_الدورة))
#include "../vendor/freebsd-genet/if_genetreg.h"
#include "../vendor/freebsd-genet/brgphyreg.h"

extern uintptr_t ملي_ثانية_اللوحة(void);
extern int عتاد_اللوحة_الفعلي(void);
extern int لوحة_عنوان_حقيقي(unsigned char *);
#ifndef مسجلات_الشبكة_السلكية
#define مسجلات_الشبكة_السلكية(عنوان) (*(volatile uint32_t *)(uintptr_t)(0xfd580000ul + (عنوان)))
#endif
enum { يكرر_رقم = 16, عدد_الدورات = 256, حجم_المخزن_المؤقت = 2048 };
static struct {
    unsigned char يستلم[عدد_الدورات][حجم_المخزن_المؤقت];
    unsigned char يرسل[عدد_الدورات][حجم_المخزن_المؤقت];
    uint16_t يستخدم_قيمة_84aa75c8, إنتاج_قيمة;
    int العنوان_المادي, إعداد, سُرْعَة;
    uint32_t قيمة_إحصائية[5];
    uintptr_t يتحقق_التالي_عنصر;
} سلكي_قيمة __attribute__((aligned(64)));

static void تزامن(void) {
#ifndef JKOROS_GENET_TEST
    __asm__ volatile("dsb sy" ::: "memory");
#endif
}
static void نظيف_يخزن_مؤقتا(void *بيانات, unsigned الطُّول, int يستلم) {
#ifndef JKOROS_GENET_TEST
    uintptr_t النهاية = (uintptr_t)بيانات + الطُّول;
    for (uintptr_t عنوان = (uintptr_t)بيانات & ~(uintptr_t)63; عنوان < النهاية; عنوان += 64) {
        if (يستلم) __asm__ volatile("dc ivac, %0" :: "r"(عنوان) : "memory");
        else __asm__ volatile("dc cvac, %0" :: "r"(عنوان) : "memory");
    }
#else
    (void)بيانات; (void)الطُّول; (void)يستلم;
#endif
    تزامن();
}
static void تأخير_قصير(void) {
    uintptr_t النهاية = ملي_ثانية_اللوحة() + 1;
    while (ملي_ثانية_اللوحة() < النهاية) {}
}
static int نقل_في_الذاكرة_المادية(unsigned عنوان, unsigned فهرس, int كتابة, unsigned قيمة) {
    uint32_t أمر = (كتابة ? GENET_MDIO_WRITE : GENET_MDIO_READ) |
        (عنوان << GENET_MDIO_ADDR_SHIFT) | (فهرس << GENET_MDIO_REG_SHIFT) | (قيمة & 65535);
    مسجلات_الشبكة_السلكية(GENET_MDIO_CMD) = أمر;
    مسجلات_الشبكة_السلكية(GENET_MDIO_CMD) = أمر | GENET_MDIO_START_BUSY;
    uintptr_t النهاية = ملي_ثانية_اللوحة() + 20;
    for (;;) {
        uint32_t حالة_قيمة = مسجلات_الشبكة_السلكية(GENET_MDIO_CMD);
        if (!(حالة_قيمة & GENET_MDIO_START_BUSY))
            return حالة_قيمة & GENET_MDIO_READ_FAILED ? -1 : (int)(حالة_قيمة & 65535);
        if (ملي_ثانية_اللوحة() >= النهاية) return -1;
    }
}
static int القراءة_من_الذاكرة_المادية(unsigned فهرس) { return نقل_في_الذاكرة_المادية(سلكي_قيمة.العنوان_المادي, فهرس, 0, 0); }
static int الكتابة_في_الذاكرة_المادية(unsigned فهرس, unsigned قيمة) { return نقل_في_الذاكرة_المادية(سلكي_قيمة.العنوان_المادي, فهرس, 1, قيمة); }
static int تهيئة_الذاكرة_المادية(void) {
    سلكي_قيمة.العنوان_المادي = -1;
    for (unsigned عنوان = 0; عنوان < 32; عنوان++) {
        int تحديد_القيمة = نقل_في_الذاكرة_المادية(عنوان, 2, 0, 0);
        if (تحديد_القيمة > 0 && تحديد_القيمة != 65535) { سلكي_قيمة.العنوان_المادي = عنوان; break; }
    }
    if (سلكي_قيمة.العنوان_المادي < 0) return -1;
    /* FreeBSD brgphy_bcm54xx_clock_delay: Pi4 uses RGMII-RXID. */
    if (الكتابة_في_الذاكرة_المادية(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_SHADOW_MISC |
        BRGPHY_AUXCTL_SHADOW_MISC << BRGPHY_AUXCTL_MISC_READ_SHIFT) < 0) return -1;
    int قيمة = القراءة_من_الذاكرة_المادية(BRGPHY_MII_AUXCTL);
    if (قيمة < 0 || الكتابة_في_الذاكرة_المادية(BRGPHY_MII_AUXCTL, BRGPHY_AUXCTL_MISC_WRITE_EN |
        BRGPHY_AUXCTL_SHADOW_MISC | (قيمة & BRGPHY_AUXCTL_MISC_DATA_MASK) |
        BRGPHY_AUXCTL_MISC_RGMII_SKEW_EN) < 0) return -1;
    if (الكتابة_في_الذاكرة_المادية(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_CLK_CTRL) < 0) return -1;
    قيمة = القراءة_من_الذاكرة_المادية(BRGPHY_MII_SHADOW_1C);
    if (قيمة < 0 || الكتابة_في_الذاكرة_المادية(BRGPHY_MII_SHADOW_1C, BRGPHY_SHADOW_1C_WRITE_EN |
        BRGPHY_SHADOW_1C_CLK_CTRL | (قيمة & BRGPHY_SHADOW_1C_DATA_MASK & ~BRGPHY_SHADOW_1C_GTXCLK_EN)) < 0) return -1;
    /* IEEE 802.3 autonegotiation: advertise full duplex 10/100/1000. */
    if (الكتابة_في_الذاكرة_المادية(4, 0x0141) < 0 || الكتابة_في_الذاكرة_المادية(9, 0x0200) < 0) return -1;
    return الكتابة_في_الذاكرة_المادية(BRGPHY_MII_BMCR, BRGPHY_BMCR_AUTOEN | BRGPHY_BMCR_STARTNEG);
}
static void إعداد_يكرر(unsigned خلفية_قيمة) {
    /* Default queue layout from FreeBSD gen_init_{rx,tx}ring. */
    unsigned يكرر_قيمة = خلفية_قيمة + 0xc00 + GENET_DMA_RING_SIZE * يكرر_رقم;
    for (unsigned موضع = 0; موضع <= 0x30; موضع += 4) مسجلات_الشبكة_السلكية(يكرر_قيمة + موضع) = 0;
    مسجلات_الشبكة_السلكية(يكرر_قيمة + 0x10) = (عدد_الدورات << 16) | حجم_المخزن_المؤقت;
    مسجلات_الشبكة_السلكية(يكرر_قيمة + 0x1c) = عدد_الدورات * GENET_DMA_DESC_SIZE / 4 - 1;
    if (خلفية_قيمة == GENET_RX_BASE) مسجلات_الشبكة_السلكية(يكرر_قيمة + 0x28) = (5 << 16) | (عدد_الدورات >> 4);
    else مسجلات_الشبكة_السلكية(يكرر_قيمة + 0x24) = 1;
    مسجلات_الشبكة_السلكية(خلفية_قيمة + 0x104c) = 8;
    مسجلات_الشبكة_السلكية(خلفية_قيمة + 0x1040) = __BIT(يكرر_رقم);
}
static void عنوان_الاستقبال(unsigned منصب_فهرس) {
    uintptr_t عنوان = (uintptr_t)سلكي_قيمة.يستلم[منصب_فهرس];
    نظيف_يخزن_مؤقتا((void *)عنوان, حجم_المخزن_المؤقت, 0);
    مسجلات_الشبكة_السلكية(GENET_RX_DESC_ADDRESS_LO(منصب_فهرس)) = (uint32_t)عنوان;
    مسجلات_الشبكة_السلكية(GENET_RX_DESC_ADDRESS_HI(منصب_فهرس)) = (uint64_t)عنوان >> 32;
    مسجلات_الشبكة_السلكية(GENET_RX_DESC_STATUS(منصب_فهرس)) = حجم_المخزن_المؤقت << 16;
}
static err_t يرسل_مخطط_بيانات(struct netif *جهاز_قيمة, struct pbuf *رزمةمستقلة) {
    if (!سلكي_قيمة.إعداد || !netif_is_link_up(جهاز_قيمة)) return ERR_RTE;
    unsigned حجم = رزمةمستقلة->tot_len;
    if (!حجم || حجم > 1536) return ERR_BUF;
    uint16_t يستخدم_قيمة_84aa75c8 = مسجلات_الشبكة_السلكية(GENET_TX_DMA_CONS_INDEX(يكرر_رقم));
    if ((uint16_t)(سلكي_قيمة.إنتاج_قيمة - يستخدم_قيمة_84aa75c8) >= عدد_الدورات - 1) return ERR_MEM;
    unsigned منصب_فهرس = سلكي_قيمة.إنتاج_قيمة % عدد_الدورات, طول_الإرسال = حجم < 60 ? 60 : حجم;
    unsigned char *بيانات = سلكي_قيمة.يرسل[منصب_فهرس];
    memset(بيانات, 0, طول_الإرسال);
    if (pbuf_copy_partial(رزمةمستقلة, بيانات, حجم, 0) != حجم) return ERR_BUF;
    نظيف_يخزن_مؤقتا(بيانات, طول_الإرسال, 0);
    مسجلات_الشبكة_السلكية(GENET_TX_DESC_ADDRESS_LO(منصب_فهرس)) = (uint32_t)(uintptr_t)بيانات;
    مسجلات_الشبكة_السلكية(GENET_TX_DESC_ADDRESS_HI(منصب_فهرس)) = (uint64_t)(uintptr_t)بيانات >> 32;
    مسجلات_الشبكة_السلكية(GENET_TX_DESC_STATUS(منصب_فهرس)) = (طول_الإرسال << 16) |
        GENET_TX_DESC_STATUS_SOP | GENET_TX_DESC_STATUS_EOP |
        GENET_TX_DESC_STATUS_CRC | GENET_TX_DESC_STATUS_QTAG_MASK;
    تزامن();
    سلكي_قيمة.إنتاج_قيمة++;
    مسجلات_الشبكة_السلكية(GENET_TX_DMA_PROD_INDEX(يكرر_رقم)) = سلكي_قيمة.إنتاج_قيمة;
    سلكي_قيمة.قيمة_إحصائية[2]++; سلكي_قيمة.قيمة_إحصائية[3] += حجم;
    return ERR_OK;
}
int يوجد_جهاز_سلكي(void) {
    return عتاد_اللوحة_الفعلي() && ((مسجلات_الشبكة_السلكية(GENET_SYS_REV_CTRL) & REV_MAJOR) >> REV_MAJOR_SHIFT) == REV_MAJOR_V5;
}
err_t إعداد_سلكي_شبكة(struct netif *جهاز_قيمة) {
    unsigned char عنوان[6];
    if (!يوجد_جهاز_سلكي() || !لوحة_عنوان_حقيقي(عنوان) || (عنوان[0] & 1)) return ERR_IF;
    unsigned مَجْمُوع = 0; for (unsigned الفهرس_الترتيبي = 0; الفهرس_الترتيبي < 6; الفهرس_الترتيبي++) مَجْمُوع |= عنوان[الفهرس_الترتيبي];
    if (!مَجْمُوع) return ERR_IF;
    memset(&سلكي_قيمة, 0, sizeof(سلكي_قيمة));
    مسجلات_الشبكة_السلكية(GENET_INTRL2_CPU_SET_MASK) = UINT32_MAX;
    مسجلات_الشبكة_السلكية(GENET_RX_DMA_CTRL) = مسجلات_الشبكة_السلكية(GENET_TX_DMA_CTRL) = 0;
    uint32_t حالة_أولية = مسجلات_الشبكة_السلكية(GENET_SYS_RBUF_FLUSH_CTRL);
    مسجلات_الشبكة_السلكية(GENET_SYS_RBUF_FLUSH_CTRL) = حالة_أولية | GENET_SYS_RBUF_FLUSH_RESET; تأخير_قصير();
    مسجلات_الشبكة_السلكية(GENET_SYS_RBUF_FLUSH_CTRL) = حالة_أولية & ~GENET_SYS_RBUF_FLUSH_RESET; تأخير_قصير();
    مسجلات_الشبكة_السلكية(GENET_SYS_RBUF_FLUSH_CTRL) = 0; تأخير_قصير();
    مسجلات_الشبكة_السلكية(GENET_UMAC_CMD) = 0;
    مسجلات_الشبكة_السلكية(GENET_UMAC_CMD) = GENET_UMAC_CMD_LCL_LOOP_EN | GENET_UMAC_CMD_SW_RESET; تأخير_قصير();
    مسجلات_الشبكة_السلكية(GENET_UMAC_CMD) = 0;
    مسجلات_الشبكة_السلكية(GENET_UMAC_MIB_CTRL) = 7;
    مسجلات_الشبكة_السلكية(GENET_UMAC_MIB_CTRL) = 0;
    مسجلات_الشبكة_السلكية(GENET_SYS_PORT_CTRL) = GENET_SYS_PORT_MODE_EXT_GPHY;
    if (تهيئة_الذاكرة_المادية() < 0) return ERR_IF;
    مسجلات_الشبكة_السلكية(GENET_UMAC_MAC0) = (uint32_t)عنوان[0] << 24 | (uint32_t)عنوان[1] << 16 | عنوان[2] << 8 | عنوان[3];
    مسجلات_الشبكة_السلكية(GENET_UMAC_MAC1) = عنوان[4] << 8 | عنوان[5];
    إعداد_يكرر(GENET_TX_BASE); إعداد_يكرر(GENET_RX_BASE);
    for (unsigned الفهرس_الترتيبي = 0; الفهرس_الترتيبي < عدد_الدورات; الفهرس_الترتيبي++) عنوان_الاستقبال(الفهرس_الترتيبي);
    تزامن();
    مسجلات_الشبكة_السلكية(GENET_TX_DMA_CTRL) = GENET_TX_DMA_CTRL_EN | GENET_TX_DMA_CTRL_RBUF_EN(يكرر_رقم);
    مسجلات_الشبكة_السلكية(GENET_RX_DMA_CTRL) = GENET_RX_DMA_CTRL_EN | GENET_RX_DMA_CTRL_RBUF_EN(يكرر_رقم);
    مسجلات_الشبكة_السلكية(GENET_UMAC_MAX_FRAME_LEN) = 1536;
    مسجلات_الشبكة_السلكية(GENET_RBUF_CTRL) = GENET_RBUF_ALIGN_2B;
    مسجلات_الشبكة_السلكية(GENET_RBUF_TBUF_SIZE_CTRL) = 1;
    مسجلات_الشبكة_السلكية(GENET_UMAC_MDF_CTRL) = 0;
    مسجلات_الشبكة_السلكية(GENET_UMAC_CMD) = GENET_UMAC_CMD_TXEN | GENET_UMAC_CMD_RXEN | GENET_UMAC_CMD_PROMISC;
    جهاز_قيمة->name[0] = 'e'; جهاز_قيمة->name[1] = 'n'; جهاز_قيمة->mtu = 1500;
    جهاز_قيمة->hwaddr_len = 6; memcpy(جهاز_قيمة->hwaddr, عنوان, 6);
    جهاز_قيمة->flags = NETIF_FLAG_BROADCAST | NETIF_FLAG_ETHARP | NETIF_FLAG_ETHERNET;
    جهاز_قيمة->output = etharp_output; جهاز_قيمة->linkoutput = يرسل_مخطط_بيانات;
    سلكي_قيمة.إعداد = 1;
    return ERR_OK;
}
void فحص_الشبكة_السلكية(struct netif *جهاز_قيمة) {
    if (!سلكي_قيمة.إعداد) return;
    uintptr_t الآن_قيمة = ملي_ثانية_اللوحة();
    if (الآن_قيمة >= سلكي_قيمة.يتحقق_التالي_عنصر) {
        سلكي_قيمة.يتحقق_التالي_عنصر = الآن_قيمة + 500;
        القراءة_من_الذاكرة_المادية(BRGPHY_MII_BMSR);
        int حالة_قيمة = القراءة_من_الذاكرة_المادية(BRGPHY_MII_BMSR), قيمة_مساعدة = القراءة_من_الذاكرة_المادية(BRGPHY_MII_AUXSTS);
        unsigned أسلوب_الوضع = قيمة_مساعدة < 0 ? 0 : (قيمة_مساعدة & BRGPHY_AUXSTS_AN_RES) >> 8;
        int سُرْعَة = أسلوب_الوضع == 7 ? 1000 : أسلوب_الوضع == 5 ? 100 : أسلوب_الوضع == 2 ? 10 : 0;
        سلكي_قيمة.سُرْعَة = حالة_قيمة >= 0 && (حالة_قيمة & BRGPHY_BMSR_LINK) ? سُرْعَة : 0;
        if (سلكي_قيمة.سُرْعَة) {
            uint32_t إعدادات = مسجلات_الشبكة_السلكية(GENET_EXT_RGMII_OOB_CTRL);
            إعدادات &= ~(GENET_EXT_RGMII_OOB_OOB_DISABLE | GENET_EXT_RGMII_OOB_ID_MODE_DISABLE);
            مسجلات_الشبكة_السلكية(GENET_EXT_RGMII_OOB_CTRL) = إعدادات | GENET_EXT_RGMII_OOB_RGMII_LINK | GENET_EXT_RGMII_OOB_RGMII_MODE_EN;
            إعدادات = مسجلات_الشبكة_السلكية(GENET_UMAC_CMD) & ~GENET_UMAC_CMD_SPEED;
            مسجلات_الشبكة_السلكية(GENET_UMAC_CMD) = إعدادات | (سُرْعَة == 1000 ? GENET_UMAC_CMD_SPEED_1000 : سُرْعَة == 100 ? GENET_UMAC_CMD_SPEED_100 : 0);
            if (!netif_is_link_up(جهاز_قيمة)) netif_set_link_up(جهاز_قيمة);
        } else if (netif_is_link_up(جهاز_قيمة)) netif_set_link_down(جهاز_قيمة);
    }
    uint16_t إنتاج_قيمة = مسجلات_الشبكة_السلكية(GENET_RX_DMA_PROD_INDEX(يكرر_رقم));
    unsigned بيانات_الباقي = (uint16_t)(إنتاج_قيمة - سلكي_قيمة.يستخدم_قيمة_84aa75c8);
    if (بيانات_الباقي > عدد_الدورات) { سلكي_قيمة.قيمة_إحصائية[4]++; return; }
    for (unsigned ترتيب_الدورة = 0; ترتيب_الدورة < بيانات_الباقي && ترتيب_الدورة < 32; ترتيب_الدورة++) {
        unsigned منصب_فهرس = سلكي_قيمة.يستخدم_قيمة_84aa75c8 % عدد_الدورات;
        تزامن();
        uint32_t حالة_قيمة = مسجلات_الشبكة_السلكية(GENET_RX_DESC_STATUS(منصب_فهرس));
        unsigned الطُّول = (حالة_قيمة & GENET_RX_DESC_STATUS_BUFLEN_MASK) >> GENET_RX_DESC_STATUS_BUFLEN_SHIFT;
        uint32_t حَدّ = GENET_RX_DESC_STATUS_SOP | GENET_RX_DESC_STATUS_EOP;
        if ((حالة_قيمة & (حَدّ | GENET_RX_DESC_STATUS_RX_ERROR)) != حَدّ || الطُّول < 16 || الطُّول > 1538) سلكي_قيمة.قيمة_إحصائية[4]++;
        else {
            نظيف_يخزن_مؤقتا(سلكي_قيمة.يستلم[منصب_فهرس], الطُّول, 1);
            struct pbuf *بيانات = pbuf_alloc(PBUF_RAW, الطُّول - 2, PBUF_POOL);
            if (!بيانات) سلكي_قيمة.قيمة_إحصائية[4]++;
            else if (pbuf_take(بيانات, سلكي_قيمة.يستلم[منصب_فهرس] + 2, الطُّول - 2) != ERR_OK || جهاز_قيمة->input(بيانات, جهاز_قيمة) != ERR_OK) {
                pbuf_free(بيانات); سلكي_قيمة.قيمة_إحصائية[4]++;
            } else { سلكي_قيمة.قيمة_إحصائية[0]++; سلكي_قيمة.قيمة_إحصائية[1] += الطُّول - 2; }
        }
        عنوان_الاستقبال(منصب_فهرس); تزامن(); سلكي_قيمة.يستخدم_قيمة_84aa75c8++;
        مسجلات_الشبكة_السلكية(GENET_RX_DMA_CONS_INDEX(يكرر_رقم)) = سلكي_قيمة.يستخدم_قيمة_84aa75c8;
    }
}
uint32_t إحصاءات_الشبكة_السلكية(unsigned إدخال_قيمة_962f286b) {
    return إدخال_قيمة_962f286b < 5 ? سلكي_قيمة.قيمة_إحصائية[إدخال_قيمة_962f286b] : إدخال_قيمة_962f286b == 5 ? سلكي_قيمة.سُرْعَة : إدخال_قيمة_962f286b == 6 ? سلكي_قيمة.إعداد : 0;
}
