/* ដែលពិត_ទិន្នន័យ អេក្រង់ 메모리와 기존 C 호출 규약만 연결한다. 합성 구현은 ប្រភព/화면합성.java. */
#include "../명명/기계연결이름.h"
#include "화면정보.h"
static volatile uint32_t *화소들;
static unsigned 화면줄낱말수, 화면너비, 화면높이;
extern void 자바그림준비(int,int),자바그림마침(void),자바사각그림(int,int,int,int,int),자바포인터(int,int,int);
extern int 자바그림너비(void),자바그림높이(void),자바그림기록아래(void),자바그림기록위(void);
extern int 자바그림범위(int,int,int,int),자바그림범위값(int),자바그림시작(int,int,int,int),자바그림화소(int,int,int);
uintptr_t 보드표시화소읽기(uintptr_t 가로,uintptr_t បញ្ឈរ_កំណត់ទីតាំង){
    return 화소들&&가로<화면너비&&បញ្ឈរ_កំណត់ទីតាំង<화면높이?화소들[បញ្ឈរ_កំណត់ទីតាំង*화면줄낱말수+가로]:0;
}
void 보드표시화소쓰기(uintptr_t 가로,uintptr_t បញ្ឈរ_កំណត់ទីតាំង,uintptr_t ពណ៌){
    if(화소들&&가로<화면너비&&បញ្ឈរ_កំណត់ទីតាំង<화면높이)화소들[បញ្ឈរ_កំណត់ទីតាំង*화면줄낱말수+가로]=(uint32_t)ពណ៌;
}
void ផ្ទាំង_រៀបចំ_ការគូរ(volatile uint32_t *ទិន្នន័យ,unsigned 폭,unsigned ប្រវែង_តំលៃ,unsigned ការនាំមុខ_តំលៃ){
    화소들=ទិន្នន័យ;화면너비=폭;화면높이=ប្រវែង_តំលៃ;화면줄낱말수=ការនាំមុខ_តំលៃ/4;자바그림준비((int)폭,(int)ប្រវែង_តំលៃ);
}
uintptr_t 보드화면너비(void){return (unsigned)자바그림너비();}
uintptr_t 보드화면높이(void){return (unsigned)자바그림높이();}
uint64_t 보드그림기록수(void){return ((uint64_t)(uint32_t)자바그림기록위()<<32)|(uint32_t)자바그림기록아래();}
uint32_t 보드화면읽기(unsigned 가로,unsigned បញ្ឈរ_កំណត់ទីតាំង){return (uint32_t)보드표시화소읽기(가로,បញ្ឈរ_កំណត់ទីតាំង);}
int 보드그림범위(int *가로,int *បញ្ឈរ_កំណត់ទីតាំង,int *폭,int *ប្រវែង_តំលៃ){
    if(!자바그림범위(*가로,*បញ្ឈរ_កំណត់ទីតាំង,*폭,*ប្រវែង_តំលៃ))return 0;
    *가로=자바그림범위값(0);*បញ្ឈរ_កំណត់ទីតាំង=자바그림범위값(1);*폭=자바그림범위값(2);*ប្រវែង_តំលៃ=자바그림범위값(3);return 1;
}
int ផ្ទាំង_ផ្តើម_ការគូរ(int 가로,int បញ្ឈរ_កំណត់ទីតាំង,int 폭,int ប្រវែង_តំលៃ){return 자바그림시작(가로,បញ្ឈរ_កំណត់ទីតាំង,폭,ប្រវែង_តំលៃ);}
void ផ្ទាំង_បញ្ចប់_ការគូរ(void){자바그림마침();}
uintptr_t ផ្ទាំង_ចំនុចតូចៗ(uintptr_t 가로,uintptr_t បញ្ឈរ_កំណត់ទីតាំង,uintptr_t ពណ៌){return (unsigned)자바그림화소((int)가로,(int)បញ្ឈរ_កំណត់ទីតាំង,(int)ពណ៌);}
void 보드사각그림(int 가로,int បញ្ឈរ_កំណត់ទីតាំង,int 폭,int ប្រវែង_តំលៃ,uint32_t ពណ៌){자바사각그림(가로,បញ្ឈរ_កំណត់ទីតាំង,폭,ប្រវែង_តំលៃ,(int)ពណ៌);}
void ផ្ទាំង_អង្គ_ចង្អុល_កណ្ដុរ(int 가로,int បញ្ឈរ_កំណត់ទីតាំង,unsigned រូបរាង_តំលៃ){자바포인터(가로,បញ្ឈរ_កំណត់ទីតាំង,(int)រូបរាង_តំលៃ);}

extern __typeof__(ផ្ទាំង_ចំនុចតូចៗ) board_pixel __attribute__((alias("ផ្ទាំង_ចំនុចតូចៗ")));
extern __typeof__(보드표시화소쓰기) board_framebuffer_write __attribute__((alias("보드표시화소쓰기")));
extern __typeof__(보드표시화소읽기) board_framebuffer_read __attribute__((alias("보드표시화소읽기")));
