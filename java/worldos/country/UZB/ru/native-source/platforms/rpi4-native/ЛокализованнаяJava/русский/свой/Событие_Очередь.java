// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package русский.свой;
/** свой экран Событие 큐에 실행할 일을 맡긴다. */
public final class Событие_Очередь {
    private Событие_Очередь() {}
    public static native void вызватьПозже(ИсполняемаяЗадача дело_задача);
    public static native boolean идётРассылкаСобытий();
}
