#include "invocaRoutine.h"
extern void _start(void);
int START_USER_app(int Valore_categoria) {
    switch (Valore_categoria) {
    case 0: *(volatile unsigned *)0x80000 = 1; break; // kernel_VALORE Scrittura
    case 1: *(volatile unsigned *)(uintptr_t)_start = 0; break; // RX text Scrittura
    case 2: { // NX stack Esegui_comando
        volatile unsigned istruzione_VALORE_4c26ea1b = 0xd65f03c0; // ret
        ((void (*)(void))(uintptr_t)&istruzione_VALORE_4c26ea1b)(); break;
    }
    case 3: return *(volatile unsigned *)0x02eff000; // stack guard
    case 4: __asm__ volatile("msr sctlr_el1, xzr"); break;
    case 5: for (;;) __asm__ volatile("nop"); // SVC 없는 무한 반복도 IRQ로 회수
    case 6: return *(volatile unsigned *)0xfe201000; // MMIO 직접 Lettura
    case 7: __asm__ volatile("br xzr"); break; // kernel_VALORE/NULL Esegui_comando
    }
    return 99;
}
