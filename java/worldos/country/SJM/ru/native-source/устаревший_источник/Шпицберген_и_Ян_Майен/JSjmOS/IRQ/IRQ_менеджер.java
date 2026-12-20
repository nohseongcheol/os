// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Шпицберген_и_Ян_Майен.JSjmOS.IRQ;

import java.util.Arrays;

/** IDT의 Java 관리 측 обработчик 등록과 분배를 담당한다. */
public final class IRQ_менеджер {
    private final IRQ_обработчик[] обработчик_Список = new IRQ_обработчик[256];
    private boolean В_сети;

    public void регистр_ввод(int ИНДЕКС, IRQ_обработчик обработчик) {
        проверитьЧисло(ИНДЕКС);
        обработчик_Список[ИНДЕКС] = обработчик;
    }

    public void выпуск_Память_293182ec(int ИНДЕКС) {
        проверитьЧисло(ИНДЕКС);
        обработчик_Список[ИНДЕКС] = null;
    }

    public int распределять_ЗНАЧЕН(int ИНДЕКС, int сохранённыйАдресСтека) {
        проверитьЧисло(ИНДЕКС);
        if (!В_сети) {
            return сохранённыйАдресСтека;
        }
        IRQ_обработчик обработчик = обработчик_Список[ИНДЕКС];
        return обработчик == null ? сохранённыйАдресСтека : обработчик.Процесс_ЗНАЧЕН_ввод(сохранённыйАдресСтека);
    }

    public void включить() {
        В_сети = true;
    }

    public void отключить_9fd8413e() {
        В_сети = false;
    }

    public boolean ИТ_службы_В_сети() {
        return В_сети;
    }

    public void освободитьВсё() {
        Arrays.fill(обработчик_Список, null);
    }

    private void проверитьЧисло(int ИНДЕКС) {
        if (ИНДЕКС < 0 || ИНДЕКС >= обработчик_Список.length) {
            throw new IllegalArgumentException("IRQ 번호가 올바르지 않습니다.");
        }
    }
}

