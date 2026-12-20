// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package русский.свой;

/** Проверки(檢査): ВыполнитьСистемнуюКоманду 예제와 시험에서 기대한 조건을 확인한다. */
public final class Проверки {
    private Проверки() {}
    public static void потребоватьУсловие(boolean условие, String описаниеПричины) {
        if (!условие) throw new неверный_аргумент_исключение(описаниеПричины);
    }
}
