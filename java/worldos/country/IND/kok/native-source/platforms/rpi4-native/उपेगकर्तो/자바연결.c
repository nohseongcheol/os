#include "../명명/기계연결이름.h"
// AOT 슬롯은 uintptr_t. Java 도구의 फायल/출력/인수는 모두 EL0 SVC를 거친다.
#include "호출.h"
#include "java-resources.h"
#include "रास.h"
typedef uintptr_t यंत्र_Word;
static int वर्ग_मोल;
static int 꾸러미사용중, 꾸러미인수이동;
static यंत्र_Word 전달인수[8][257];
static unsigned 대기중짝글자;
extern int32_t 자바진입(void);
static intptr_t 호출(unsigned आयटम_COUNT, यंत्र_Word 첫째값, यंत्र_Word SECOND_मोल, यंत्र_Word वर्ण_कोड) {
    return 사용자호출(आयटम_COUNT, 첫째값, SECOND_मोल, वर्ण_कोड, 0, 0, 0);
}
static void 바이트들(const char *डेटा_स्थिती, size_t आयटम_COUNT) { 호출(1, 1, (यंत्र_Word)डेटा_स्थिती, आयटम_COUNT); }
static void वर्ण(unsigned वर्ण_कोड) {
    unsigned char डेटा[4]; unsigned आयटम_COUNT = 0;
    if (वर्ण_कोड < 128) डेटा[आयटम_COUNT++] = वर्ण_कोड;
    else if (वर्ण_कोड < 2048) { डेटा[आयटम_COUNT++] = 0xc0 | (वर्ण_कोड >> 6); डेटा[आयटम_COUNT++] = 0x80 | (वर्ण_कोड & 63); }
    else if (वर्ण_कोड < 65536) { डेटा[आयटम_COUNT++] = 0xe0 | (वर्ण_कोड >> 12); डेटा[आयटम_COUNT++] = 0x80 | ((वर्ण_कोड >> 6) & 63); डेटा[आयटम_COUNT++] = 0x80 | (वर्ण_कोड & 63); }
    else { डेटा[आयटम_COUNT++] = 0xf0 | (वर्ण_कोड >> 18); डेटा[आयटम_COUNT++] = 0x80 | ((वर्ण_कोड >> 12) & 63); डेटा[आयटम_COUNT++] = 0x80 | ((वर्ण_कोड >> 6) & 63); डेटा[आयटम_COUNT++] = 0x80 | (वर्ण_कोड & 63); }
    바이트들((const char *)डेटा, आयटम_COUNT);
}
यंत्र_Word साधन_वर्ण(यंत्र_Word मोल) {
    unsigned वर्ण_कोड = मोल;
    if (대기중짝글자) {
        unsigned 높은부분 = 대기중짝글자; 대기중짝글자 = 0;
        if (वर्ण_कोड >= 0xdc00 && वर्ण_कोड <= 0xdfff) { वर्ण(0x10000 + ((높은부분 - 0xd800) << 10) + वर्ण_कोड - 0xdc00); return 1; }
        वर्ण(0xfffd);
    }
    if (वर्ण_कोड >= 0xd800 && वर्ण_कोड <= 0xdbff) 대기중짝글자 = वर्ण_कोड;
    else वर्ण(वर्ण_कोड > 0x10ffff || (वर्ण_कोड >= 0xdc00 && वर्ण_कोड <= 0xdfff) ? 0xfffd : वर्ण_कोड);
    return 1;
}
यंत्र_Word 도구출력(यंत्र_Word मोल) {
    const यंत्र_Word *स्ट्रिंग_डेटा = (const यंत्र_Word *)मोल;
    for (यंत्र_Word 순번 = 0; 순번 < स्ट्रिंग_डेटा[0]; 순번++) साधन_वर्ण(स्ट्रिंग_डेटा[순번 + 1]);
    return स्ट्रिंग_डेटा[0];
}
static int पाथ(यंत्र_Word ऑब्जॅक्ट_संदर्भ, char मेजप_डेटा[512]) {
    const यंत्र_Word *첫째값 = (const यंत्र_Word *)ऑब्जॅक्ट_संदर्भ;
    unsigned 사용량 = 0;
    for (यंत्र_Word 순번 = 1; 순번 <= 첫째값[0] && 첫째값[순번]; 순번++) {
        unsigned वर्ण_कोड = 첫째값[순번];
        // UTF-16 -> UTF-8. 기존 도구의 char[] पद्दत_मोड 경로와 호환한다.
        if (वर्ण_कोड >= 0xd800 && वर्ण_कोड <= 0xdbff && 순번 < 첫째값[0] && 첫째값[순번 + 1] >= 0xdc00 && 첫째값[순번 + 1] <= 0xdfff)
            { unsigned 낮은값 = 첫째값[++순번]; वर्ण_कोड = 0x10000 + ((वर्ण_कोड - 0xd800) << 10) + 낮은값 - 0xdc00; }
        else if (वर्ण_कोड >= 0xd800 && वर्ण_कोड <= 0xdfff) return -22;
        unsigned आयटम_COUNT = वर्ण_कोड < 128 ? 1 : वर्ण_कोड < 2048 ? 2 : वर्ण_कोड < 65536 ? 3 : 4;
        if (사용량 + आयटम_COUNT > 511) return -36;
        if (आयटम_COUNT == 1) मेजप_डेटा[사용량++] = वर्ण_कोड;
        else {
            मेजप_डेटा[사용량++] = (आयटम_COUNT == 2 ? 0xc0 : आयटम_COUNT == 3 ? 0xe0 : 0xf0) | (वर्ण_कोड >> (6 * (आयटम_COUNT - 1)));
            for (unsigned 안쪽순번 = आयटम_COUNT - 1; 안쪽순번; 안쪽순번--) मेजप_डेटा[사용량++] = 0x80 | ((वर्ण_कोड >> (6 * (안쪽순번 - 1))) & 63);
        }
    }
    मेजप_डेटा[사용량] = 0; return 사용량 ? 0 : -22;
}
यंत्र_Word साधन_उगडचें(यंत्र_Word नांव, यंत्र_Word 설정비트) {
    char डेटा_स्थिती[512]; int चूक = पाथ(नांव, डेटा_स्थिती);
    return (uint32_t)(चूक ? चूक : 호출(3, (यंत्र_Word)डेटा_स्थिती, 설정비트, 0));
}
यंत्र_Word साधन_शेवट(यंत्र_Word फायल_हँडल) { return (uint32_t)호출(4, फायल_हँडल, 0, 0); }
यंत्र_Word 도구바이트읽기(यंत्र_Word फायल_हँडल) {
    unsigned char SECOND_मोल; intptr_t आयटम_COUNT = 호출(2, फायल_हँडल, (यंत्र_Word)&SECOND_मोल, 1);
    return (uint32_t)(आयटम_COUNT == 1 ? SECOND_मोल : आयटम_COUNT == 0 ? 256 : आयटम_COUNT);
}
यंत्र_Word साधन_बरोवचें_बायट(यंत्र_Word फायल_हँडल, यंत्र_Word मोल) {
    unsigned char SECOND_मोल = मोल; return (uint32_t)호출(1, फायल_हँडल, (यंत्र_Word)&SECOND_मोल, 1);
}
यंत्र_Word 도구읽기(यंत्र_Word नांव, यंत्र_Word नियुक्त_स्थान_डेटा_नामो) {
    if (꾸러미사용중) {
        char डेटा_स्थिती[512]; int चूक = पाथ(नांव, डेटा_स्थिती); if (चूक) return (uint32_t)चूक;
        unsigned आयटम_COUNT = 0; while (डेटा_स्थिती[आयटम_COUNT]) आयटम_COUNT++;
        if (आयटम_COUNT >= 6) for (unsigned 순번 = 0; 순번 < आयटम_COUNT - 6; 순번++) if (डेटा_स्थिती[순번] == '.') डेटा_स्थिती[순번] = '/';
        unsigned char 바이트들[16384]; यंत्र_Word *नियुक्त_स्थान_मोल_स्थिती = (यंत्र_Word *)नियुक्त_स्थान_डेटा_नामो;
        int RECEIVED_COUNT = 꾸러미읽기(डेटा_स्थिती, 바이트들, नियुक्त_स्थान_मोल_स्थिती[0] < sizeof(바이트들) ? नियुक्त_स्थान_मोल_स्थिती[0] : sizeof(바이트들));
        if (RECEIVED_COUNT >= 0) { for (int 순번 = 0; 순번 < RECEIVED_COUNT; 순번++) नियुक्त_स्थान_मोल_स्थिती[순번 + 1] = 바이트들[순번]; return RECEIVED_COUNT; }
        if (RECEIVED_COUNT != -2) return (uint32_t)RECEIVED_COUNT;
    }
    int फायल_हँडल = 꾸러미사용중 ? -2 : (int32_t)साधन_उगडचें(नांव, 0);
    if (फायल_हँडल < 0) {
        char डेटा_स्थिती[512]; int चूक = पाथ(नांव, डेटा_स्थिती); if (चूक) return (uint32_t)चूक;
        for (unsigned 순번 = 0; 순번 < sizeof(자바클래스들) / sizeof(자바클래스들[0]); 순번++) {
            const char *फुडलें_ऑफसॅट = 자바클래스들[순번].नांव; unsigned 안쪽순번 = 0;
            while (डेटा_स्थिती[안쪽순번] && डेटा_स्थिती[안쪽순번] == फुडलें_ऑफसॅट[안쪽순번]) 안쪽순번++;
            if (डेटा_स्थिती[안쪽순번] || फुडलें_ऑफसॅट[안쪽순번]) continue;
            यंत्र_Word *नियुक्त_स्थान_मोल_स्थिती = (यंत्र_Word *)नियुक्त_स्थान_डेटा_नामो;
            if (नियुक्त_स्थान_मोल_स्थिती[0] < 자바클래스들[순번].आवाठ) return (uint32_t)-27;
            for (안쪽순번 = 0; 안쪽순번 < 자바클래스들[순번].आवाठ; 안쪽순번++) नियुक्त_स्थान_मोल_स्थिती[안쪽순번 + 1] = 자바클래스들[순번].डेटा[안쪽순번];
            return 자바클래스들[순번].आवाठ;
        }
        return (uint32_t)फायल_हँडल;
    }
    यंत्र_Word *첫째값 = (यंत्र_Word *)नियुक्त_स्थान_डेटा_नामो;
    intptr_t आवाठ = 호출(9, फायल_हँडल, 0, 0), 완료량 = 0;
    if (आवाठ < 0 || (यंत्र_Word)आवाठ > 첫째값[0]) { साधन_शेवट(फायल_हँडल); return (uint32_t)(आवाठ < 0 ? आवाठ : -27); }
    unsigned char डेटा_आडावचें[256];
    while (완료량 < आवाठ) {
        intptr_t आयटम_COUNT = 호출(2, फायल_हँडल, (यंत्र_Word)डेटा_आडावचें, आवाठ - 완료량 < 256 ? आवाठ - 완료량 : 256);
        if (आयटम_COUNT <= 0) { साधन_शेवट(फायल_हँडल); return (uint32_t)(आयटम_COUNT ? आयटम_COUNT : -5); }
        for (intptr_t 순번 = 0; 순번 < आयटम_COUNT; 순번++) 첫째값[1 + 완료량 + 순번] = डेटा_आडावचें[순번];
        완료량 += आयटम_COUNT;
    }
    साधन_शेवट(फायल_हँडल); return 완료량;
}
यंत्र_Word साधन_बरोवचें(यंत्र_Word नांव, यंत्र_Word 원본자료, यंत्र_Word प्रवेश_COUNT) {
    const यंत्र_Word *첫째값 = (const यंत्र_Word *)원본자료;
    if (प्रवेश_COUNT > 첫째값[0] || प्रवेश_COUNT > 16384) return (uint32_t)-27;
    int फायल_हँडल = (int32_t)साधन_उगडचें(नांव, 577); if (फायल_हँडल < 0) return (uint32_t)फायल_हँडल;
    unsigned char डेटा_आडावचें[256]; यंत्र_Word 완료량 = 0;
    while (완료량 < प्रवेश_COUNT) {
        यंत्र_Word आयटम_COUNT = प्रवेश_COUNT - 완료량 < 256 ? प्रवेश_COUNT - 완료량 : 256;
        for (यंत्र_Word 순번 = 0; 순번 < आयटम_COUNT; 순번++) डेटा_आडावचें[순번] = 첫째값[1 + 완료량 + 순번];
        intptr_t मेजप = 호출(1, फायल_हँडल, (यंत्र_Word)डेटा_आडावचें, आयटम_COUNT);
        if (मेजप <= 0) { साधन_शेवट(फायल_हँडल); return (uint32_t)(मेजप ? मेजप : -5); }
        완료량 += मेजप;
    }
    साधन_शेवट(फायल_हँडल); return प्रवेश_COUNT;
}
यंत्र_Word 도구인수개수(void) { return 호출(15, UINTPTR_MAX, 0, 0) - (꾸러미사용중 ? 꾸러미인수이동 : 0); }
यंत्र_Word साधन_युक्तीवाद(यंत्र_Word लूकअप_INDEX) {
    static const यंत्र_Word रिकामें_मोल[1] = {0};
    if (लूकअप_INDEX >= 8) return (यंत्र_Word)रिकामें_मोल;
    unsigned char 입력결과[256]; intptr_t आयटम_COUNT;
    if (꾸러미사용중 && लूकअप_INDEX == 0) { const char *डेटा_स्थिती = 꾸러미진입클래스(); आयटम_COUNT = 0; while (डेटा_स्थिती[आयटम_COUNT] && आयटम_COUNT < 255) { 입력결과[आयटम_COUNT] = डेटा_स्थिती[आयटम_COUNT]; आयटम_COUNT++; } }
    else आयटम_COUNT = 호출(15, लूकअप_INDEX + (꾸러미사용중 ? 꾸러미인수이동 : 0), (यंत्र_Word)입력결과, sizeof(입력결과));
    if (आयटम_COUNT < 0) return (यंत्र_Word)रिकामें_मोल;
    यंत्र_Word *मेजप_डेटा = 전달인수[लूकअप_INDEX]; unsigned प्रवेश_COUNT = 0;
    for (intptr_t 순번 = 0; 순번 < आयटम_COUNT;) {
        unsigned वर्ण_कोड = 입력결과[순번++], 더있음 = वर्ण_कोड < 128 ? 0 : वर्ण_कोड >= 0xc2 && वर्ण_कोड < 0xe0 ? 1 : वर्ण_कोड < 0xf0 && वर्ण_कोड >= 0xe0 ? 2 : वर्ण_कोड >= 0xf0 && वर्ण_कोड <= 0xf4 ? 3 : 4;
        if (더있음 == 4 || 순번 + 더있음 > आयटम_COUNT) { मेजप_डेटा[++प्रवेश_COUNT] = 0xfffd; continue; }
        unsigned 최소값 = 더있음 == 1 ? 128 : 더있음 == 2 ? 2048 : 더있음 == 3 ? 65536 : 0;
        if (더있음) वर्ण_कोड &= (1u << (6 - 더있음)) - 1;
        unsigned 안쪽순번 = 0;
        while (안쪽순번 < 더있음 && (입력결과[순번] & 0xc0) == 0x80) { वर्ण_कोड = (वर्ण_कोड << 6) | (입력결과[순번++] & 63); 안쪽순번++; }
        if (안쪽순번 != 더있음 || वर्ण_कोड < 최소값 || वर्ण_कोड > 0x10ffff || (वर्ण_कोड >= 0xd800 && वर्ण_कोड <= 0xdfff)) वर्ण_कोड = 0xfffd;
        if (वर्ण_कोड >= 65536) { वर्ण_कोड -= 65536; मेजप_डेटा[++प्रवेश_COUNT] = 0xd800 | (वर्ण_कोड >> 10); मेजप_डेटा[++प्रवेश_COUNT] = 0xdc00 | (वर्ण_कोड & 1023); }
        else मेजप_डेटा[++प्रवेश_COUNT] = वर्ण_कोड;
    }
    मेजप_डेटा[0] = प्रवेश_COUNT; return (यंत्र_Word)मेजप_डेटा;
}
यंत्र_Word 도구분류(void) { return वर्ग_मोल; }
void 커널중단(const char *알림문) {
    const char *डेटा_स्थिती = 알림문; while (*डेटा_स्थिती) डेटा_स्थिती++;
    바이트들("Java tool runtime error: ", 25); 바이트들(알림문, डेटा_स्थिती - 알림문); वर्ण(10);
    호출(6, 1, 0, 0); for (;;) {}
}
int Start_उपेगकर्तो_एप्लिकेशन(int पद्दत_मोड) {
    वर्ग_मोल = पद्दत_मोड;
    unsigned char 첫항목[256]; intptr_t आयटम_COUNT = 호출(15, 0, (यंत्र_Word)첫항목, sizeof(첫항목));
    if (पद्दत_मोड == 2 || (पद्दत_मोड == 1 && आयटम_COUNT == 4 && 첫항목[0] == '-' && 첫항목[1] == 'j' && 첫항목[2] == 'a' && 첫항목[3] == 'r')) {
        꾸러미인수이동 = पद्दत_मोड == 2 ? 0 : 1;
        char फायल_प्रवेश_नांव[256]; intptr_t लांबाय_डेटा = 호출(15, 꾸러미인수이동, (यंत्र_Word)फायल_प्रवेश_नांव, sizeof(फायल_प्रवेश_नांव));
        if (लांबाय_डेटा <= 0 || 꾸러미열기(फायल_प्रवेश_नांव) < 0) {
            static const char चूक[] = "JAR error: invalid/unsupported archive or Main-Class\n";
            바이트들(चूक, sizeof(चूक) - 1); return 1;
        }
        꾸러미사용중 = 1;
    }
    int मेजप = 자바진입();
    if (대기중짝글자) वर्ण(0xfffd);
    return मेजप;
}

// UDP는 자체 커널의 SVC를 통과하며 현재 127.0.0.1만 제공한다.
struct 자바주소 { uint16_t कुटुंब, 접속번호; uint32_t नामो; unsigned char 영값[8]; };
static struct 자바주소 UDP_नामो(unsigned 접속번호) {
    struct 자바주소 첫째값 = {2, (uint16_t)((접속번호 << 8) | (접속번호 >> 8)), 0x0100007f, {0}}; return 첫째값;
}
यंत्र_Word साधन_UDP_उगडचें(यंत्र_Word 접속번호) {
    intptr_t फायल_हँडल = 호출(32, 2, 2, 17); if (फायल_हँडल < 0) return (uint32_t)फायल_हँडल;
    struct 자바주소 첫째값 = UDP_नामो(접속번호);
    첫째값.नामो = 0;
    intptr_t स्थिती_मोल_e10195a1 = 호출(33, फायल_हँडल, (यंत्र_Word)&첫째값, sizeof(첫째값));
    if (स्थिती_मोल_e10195a1 < 0) { साधन_शेवट(फायल_हँडल); return (uint32_t)स्थिती_मोल_e10195a1; }
    return फायल_हँडल;
}
यंत्र_Word साधन_UDP_धाडचें(यंत्र_Word फायल_हँडल, यंत्र_Word 접속번호, यंत्र_Word क्रम_मोल_ed437109, यंत्र_Word लांबाय_मोल) {
    const यंत्र_Word *원본주소 = (const यंत्र_Word *)क्रम_मोल_ed437109; unsigned char डेटा[512];
    if (लांबाय_मोल > 512 || लांबाय_मोल > 원본주소[0]) return (uint32_t)-90;
    for (यंत्र_Word 순번 = 0; 순번 < लांबाय_मोल; 순번++) डेटा[순번] = 원본주소[순번 + 1];
    struct 자바주소 첫째값 = UDP_नामो(접속번호);
    return (uint32_t)사용자호출(34, फायल_हँडल, (यंत्र_Word)डेटा, लांबाय_मोल, 0, (यंत्र_Word)&첫째값, sizeof(첫째값));
}
static uint32_t 바이트순서뒤집기(uint32_t आयटम_COUNT) { return (आयटम_COUNT>>24)|((आयटम_COUNT>>8)&0xff00)|((आयटम_COUNT<<8)&0xff0000)|(आयटम_COUNT<<24); }
यंत्र_Word साधन_UDP_धाडचें_नामो(यंत्र_Word फायल_हँडल, यंत्र_Word नामो, यंत्र_Word 접속번호, यंत्र_Word क्रम_मोल_ed437109, यंत्र_Word लांबाय_मोल) {
    const यंत्र_Word *원본주소 = (const यंत्र_Word *)क्रम_मोल_ed437109; unsigned char डेटा[512];
    if (लांबाय_मोल > 512 || लांबाय_मोल > 원본주소[0]) return (uint32_t)-90;
    for (यंत्र_Word 순번 = 0; 순번 < लांबाय_मोल; 순번++) डेटा[순번] = 원본주소[순번 + 1];
    struct 자바주소 첫째값 = UDP_नामो(접속번호); 첫째값.नामो = 바이트순서뒤집기(नामो);
    return (uint32_t)사용자호출(34, फायल_हँडल, (यंत्र_Word)डेटा, लांबाय_मोल, 0, (यंत्र_Word)&첫째값, sizeof(첫째값));
}
यंत्र_Word साधन_कनॅक्ट(यंत्र_Word फायल_हँडल, यंत्र_Word नामो, यंत्र_Word 접속번호) {
    struct 자바주소 첫째값 = UDP_नामो(접속번호); 첫째값.नामो = 바이트순서뒤집기(नामो);
    uint32_t चलोवप = 호출(7, 0, 0, 0);
    for (;;) {
        intptr_t मेजप = 호출(37, फायल_हँडल, (यंत्र_Word)&첫째값, sizeof(첫째값));
        if (मेजप != -115) return (uint32_t)मेजप;
        if ((uint32_t)(호출(7, 0, 0, 0) - चलोवप) >= 1000) return (uint32_t)-110;
    }
}
यंत्र_Word 도구전문받기(यंत्र_Word फायल_हँडल, यंत्र_Word क्रम_मोल_ed437109, यंत्र_Word 수용량) {
    यंत्र_Word *नियुक्त_स्थान_नामो = (यंत्र_Word *)क्रम_मोल_ed437109; unsigned char डेटा[512];
    if (수용량 > 512 || नियुक्त_स्थान_नामो[0] < 514) return (uint32_t)-90;
    struct 자바주소 첫째값; unsigned लांबाय_डेटा = sizeof(첫째값);
    intptr_t आयटम_COUNT = 사용자호출(35, फायल_हँडल, (यंत्र_Word)डेटा, 수용량, 0, (यंत्र_Word)&첫째값, (यंत्र_Word)&लांबाय_डेटा);
    if (आयटम_COUNT >= 0) { for (intptr_t 순번 = 0; 순번 < आयटम_COUNT; 순번++) नियुक्त_स्थान_नामो[순번 + 1] = डेटा[순번]; नियुक्त_स्थान_नामो[513] = (첫째값.접속번호 << 8 | 첫째값.접속번호 >> 8) & 65535; नियुक्त_स्थान_नामो[514] = 바이트순서뒤집기(첫째값.नामो); }
    return (uint32_t)आयटम_COUNT;
}
यंत्र_Word साधन_UDP_पोर्ट(यंत्र_Word फायल_हँडल) {
    struct 자바주소 첫째값; unsigned लांबाय_डेटा = sizeof(첫째값);
    intptr_t 반환값 = 호출(36, फायल_हँडल, (यंत्र_Word)&첫째값, (यंत्र_Word)&लांबाय_डेटा);
    return (uint32_t)(반환값 < 0 ? 반환값 : (첫째값.접속번호 << 8 | 첫째값.접속번호 >> 8) & 65535);
}
यंत्र_Word 도구밀리초(void) { return (uint32_t)호출(7, 0, 0, 0); }
यंत्र_Word 도구화면너비(void) { return (uint32_t)화면너비읽기(); }
यंत्र_Word 도구화면높이(void) { return (uint32_t)화면높이읽기(); }
यंत्र_Word 도구화면기다리기(void) { return (uint32_t)화면키기다리기(); }
यंत्र_Word 도구사각형(यंत्र_Word x_coordinate, यंत्र_Word 세로좌표, यंत्र_Word 너비값, यंत्र_Word 높이값, यंत्र_Word 색상) {
    return (uint32_t)사용자호출(13, x_coordinate, 세로좌표, 색상, 너비값, 높이값, 0);
}

यंत्र_Word साधन_Stream(यंत्र_Word कृती,यंत्र_Word फायल_हँडल,यंत्र_Word मोल){
    if(कृती==0)return (uint32_t)호출(32,2,1,6);
    struct 자바주소 첫째값=UDP_नामो(मोल);
    if(कृती==1){첫째값.नामो=0;intptr_t 반환값=호출(33,फायल_हँडल,(यंत्र_Word)&첫째값,sizeof(첫째값));return (uint32_t)(반환값<0?반환값:호출(38,फायल_हँडल,4,0));}
    if(कृती==2)return (uint32_t)호출(37,फायल_हँडल,(यंत्र_Word)&첫째값,sizeof(첫째값));
    if(कृती==3)return (uint32_t)호출(39,फायल_हँडल,0,0);
    if(कृती==4)return साधन_UDP_पोर्ट(फायल_हँडल);
    if(कृती==5)return (uint32_t)호출(40,फायल_हँडल,0,0);
    return (uint32_t)-22;
}
यंत्र_Word साधन_GUI(यंत्र_Word कृती,यंत्र_Word वळखुपी_मोल,यंत्र_Word 첫째값,यंत्र_Word SECOND_मोल,यंत्र_Word वर्ण_कोड,यंत्र_Word नियुक्त_स्थान_डेटा){return (uint32_t)사용자호출(20,कृती,वळखुपी_मोल,첫째값,SECOND_मोल,वर्ण_कोड,नियुक्त_स्थान_डेटा);}
यंत्र_Word साधन_GUI_SMS(यंत्र_Word वळखुपी_मोल,यंत्र_Word क्रम_मोल_ed437109,यंत्र_Word आयटम_COUNT){
    const यंत्र_Word *원본주소=(const यंत्र_Word *)क्रम_मोल_ed437109;uint32_t डेटा[127];unsigned प्रवेश_COUNT=0;
    if(आयटम_COUNT>원본주소[0])return (uint32_t)-22;
    for(यंत्र_Word 순번=0;순번<आयटम_COUNT;순번++){unsigned वर्ण_एनकोडिंग=원본주소[순번+1];if(वर्ण_एनकोडिंग>=0xd800&&वर्ण_एनकोडिंग<=0xdbff&&순번+1<आयटम_COUNT){unsigned 낮은값=원본주소[++순번+1];if(낮은값<0xdc00||낮은값>0xdfff)return (uint32_t)-22;वर्ण_एनकोडिंग=0x10000+((वर्ण_एनकोडिंग-0xd800)<<10)+낮은값-0xdc00;}if(प्रवेश_COUNT==127)return (uint32_t)-22;डेटा[प्रवेश_COUNT++]=वर्ण_एनकोडिंग;}
    return (uint32_t)사용자호출(21,वळखुपी_मोल,(यंत्र_Word)डेटा,प्रवेश_COUNT,0,0,0);
}

extern __typeof__(साधन_GUI) tool_gui __attribute__((alias("साधन_GUI")));
extern __typeof__(साधन_GUI_SMS) tool_gui_text __attribute__((alias("साधन_GUI_SMS")));
extern __typeof__(साधन_Stream) tool_stream __attribute__((alias("साधन_Stream")));
extern __typeof__(साधन_UDP_उगडचें) tool_udp_open __attribute__((alias("साधन_UDP_उगडचें")));
extern __typeof__(साधन_UDP_धाडचें) tool_udp_send __attribute__((alias("साधन_UDP_धाडचें")));
extern __typeof__(साधन_UDP_धाडचें_नामो) tool_udp_send_address __attribute__((alias("साधन_UDP_धाडचें_नामो")));
extern __typeof__(साधन_UDP_पोर्ट) tool_udp_port __attribute__((alias("साधन_UDP_पोर्ट")));
extern __typeof__(साधन_उगडचें) tool_open __attribute__((alias("साधन_उगडचें")));
extern __typeof__(साधन_कनॅक्ट) tool_connect __attribute__((alias("साधन_कनॅक्ट")));
extern __typeof__(साधन_बरोवचें) tool_write __attribute__((alias("साधन_बरोवचें")));
extern __typeof__(साधन_बरोवचें_बायट) tool_write_byte __attribute__((alias("साधन_बरोवचें_बायट")));
extern __typeof__(साधन_युक्तीवाद) tool_argument __attribute__((alias("साधन_युक्तीवाद")));
extern __typeof__(साधन_वर्ण) tool_character __attribute__((alias("साधन_वर्ण")));
extern __typeof__(साधन_शेवट) tool_close __attribute__((alias("साधन_शेवट")));
extern __typeof__(도구밀리초) tool_millis __attribute__((alias("도구밀리초")));
extern __typeof__(도구바이트읽기) tool_read_byte __attribute__((alias("도구바이트읽기")));
extern __typeof__(도구분류) tool_kind __attribute__((alias("도구분류")));
extern __typeof__(도구사각형) tool_rectangle __attribute__((alias("도구사각형")));
extern __typeof__(도구인수개수) tool_argc __attribute__((alias("도구인수개수")));
extern __typeof__(도구읽기) tool_read __attribute__((alias("도구읽기")));
extern __typeof__(도구전문받기) tool_udp_recv __attribute__((alias("도구전문받기")));
extern __typeof__(도구출력) tool_print __attribute__((alias("도구출력")));
extern __typeof__(도구화면기다리기) tool_graphics_wait __attribute__((alias("도구화면기다리기")));
extern __typeof__(커널중단) kernel_panic __attribute__((alias("커널중단")));
