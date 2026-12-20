/* ຕົວ_ຈິງ_ຂໍ້ມູນ ຫນ້າຈໍ 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 ແຫຼ່ງທີ່ມາ/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ){
    return 화소들&&가로<화면너비&&ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ<화면높이?화소들[ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ,uintptr_t ສີ){
    if(화소들&&가로<화면너비&&ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ<화면높이)화소들[ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ*화면줄낱말수+가로]=(uint32_t)ສີ;
}
void ກະດານ_ກະ_ກຽມ_ການ_ແຕ້ມ(volatile uint32_t *ຂໍ້ມູນ,unsigned 폭,unsigned ຄວາມຍາວ_ຄ່າ,unsigned ໄລ_ຍະ_ຫວ່າງ_ຄ່າ){
    화소들=ຂໍ້ມູນ;화면너비=폭;화면높이=ຄວາມຍາວ_ຄ່າ;화면줄낱말수=ໄລ_ຍະ_ຫວ່າງ_ຄ່າ/4;자바그림준비((int)폭,(int)ຄວາມຍາວ_ຄ່າ);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ){return (uint32_t)보드표시화소읽기(가로,ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ);}
int 보드그림범위(int *가로,int *ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ,int *폭,int *ຄວາມຍາວ_ຄ່າ){
    if(!자바그림범위(*가로,*ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ,*폭,*ຄວາມຍາວ_ຄ່າ))return 0;
    *가로=자바그림범위값(0);*ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ=자바그림범위값(1);*폭=자바그림범위값(2);*ຄວາມຍາວ_ຄ່າ=자바그림범위값(3);return 1;
}
int ກະດານ_ເລີ່ມ_ການ_ແຕ້ມ(int 가로,int ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ,int 폭,int ຄວາມຍາວ_ຄ່າ){return 자바그림시작(가로,ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ,폭,ຄວາມຍາວ_ຄ່າ);}
void ກະດານ_ສໍາ_ເລັດ_ການ_ແຕ້ມ(void){자바그림마침();}
uintptr_t ກະດານ_ເປ_ລ(uintptr_t 가로,uintptr_t ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ,uintptr_t ສີ){return (unsigned)자바그림화소((int)가로,(int)ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ,(int)ສີ);}
void 보드사각그림(int 가로,int ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ,int 폭,int ຄວາມຍາວ_ຄ່າ,uint32_t ສີ){자바사각그림(가로,ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ,폭,ຄວາມຍາວ_ຄ່າ,(int)ສີ);}
void ກະດານ_ລູກສອນເມົ້າ(int 가로,int ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ,unsigned ຮູບ_ຮ່າງ_ຄ່າ){자바포인터(가로,ລວງຕັ້ງ_ຈັດຕໍາແຫນ່ງ,(int)ຮູບ_ຮ່າງ_ຄ່າ);}

extern __typeof__(ກະດານ_ເປ_ລ) board_pixel __attribute__((alias("ກະດານ_ເປ_ລ")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
