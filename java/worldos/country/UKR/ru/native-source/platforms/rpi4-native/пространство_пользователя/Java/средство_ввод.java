// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class средство_ввод {
    public static int запустить() {
        return пространство_пользователя.номерИнструмента() == 0 ? КомпиляторJava.запустить() : ВиртуальнаяМашинаJava.запустить();
    }
}
