#include "вызватьПодпрограмму.h"
extern void _start(void);
int Пуск_пользователь_программа(int область_ЗНАЧЕН) {
    switch (область_ЗНАЧЕН) {
    case 0: *(volatile unsigned *)0x80000 = 1; break; // ядро_ЗНАЧЕН Запись
    case 1: *(volatile unsigned *)(uintptr_t)_start = 0; break; // RX text Запись
    case 2: { // NX stack ВыполнитьСистемнуюКоманду
        volatile unsigned инструкция = 0xd65f03c0; // ret
        ((void (*)(void))(uintptr_t)&инструкция)(); break;
    }
    case 3: return *(volatile unsigned *)0x02eff000; // stack guard
    case 4: __asm__ volatile("msr sctlr_el1, xzr"); break;
    case 5: for (;;) __asm__ volatile("nop"); // SVC 없는 무한 반복도 IRQ로 회수
    case 6: return *(volatile unsigned *)0xfe201000; // MMIO 직접 Чтение
    case 7: __asm__ volatile("br xzr"); break; // ядро_ЗНАЧЕН/NULL ВыполнитьСистемнуюКоманду
    }
    return 99;
}
