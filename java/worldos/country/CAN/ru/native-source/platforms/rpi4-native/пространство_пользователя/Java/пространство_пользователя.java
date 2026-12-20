// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Java инструменты 전용 SVC Подключить. 기존 x86 инструменты 원문을 함께 빌드한다. */
public final class пространство_пользователя {
    public static native int открыть_файл_дескриптор(int[] Название, int Настройки);
    public static native int прочитатьОдинБайтИзФайла(int дескриптор_ввод);
    public static native int записатьОдинБайтВФайл(int дескриптор_ввод, int ЗНАЧЕН);
    public static native int Close_файл_дескриптор(int дескриптор_ввод);
    public static native int чтение_файл(int[] Название, int[] данные);
    public static native int запись_файл(int[] Название, int[] данные, int длина_ЗНАЧЕН);
    public static native int Запись(String текст);
    public static native int запись_знак_ЗНАЧЕН(int ЗНАЧЕН);
    public static native int числоАргументов();
    public static native String аргументы(int ИНДЕКС);
    public static native int номерИнструмента();
    public static native int экран_контакт(int Действие, int ИНДЕКС, int первыйОперанд, int СЕКУНДЫ_операнд, int третийОперанд, int четвёртыйОперанд);
    public static native int экран_SMS(int ИНДЕКС, int[] текст, int длина_ЗНАЧЕН);
    public static native int ширинаЭкрана();
    public static native int высотаЭкрана();
    public static native int поток_управление(int Действие, int дескриптор_ввод, int ЗНАЧЕН);
    public static native int Connect_поток(int дескриптор_ввод, int АДРЕС, int порт_ЗНАЧЕН);
    public static native int открыть_сеть(int порт_ЗНАЧЕН);
    public static native int написать_сеть(int дескриптор_ввод, int АДРЕС, int порт_ЗНАЧЕН, int[] данные, int длина_ЗНАЧЕН);
    public static native int получить_сеть(int дескриптор_ввод, int[] данные, int длина_ЗНАЧЕН);
    public static native int сеть_порт(int дескриптор_ввод);
    public static native int миллисекунда();
    public static native int дождатьсяИзображения();
    public static native int прямоугольник(int горизонтальнаяПозиция, int Вертикаль_позиция, int горизонтальнаяПротяжённость, int высота, int цвет);
}
