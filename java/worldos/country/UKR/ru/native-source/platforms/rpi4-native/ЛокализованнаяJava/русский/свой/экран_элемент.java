// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package русский.свой;
/** свой JVM экран 객체의 общееЗначение 계약. 표준 Swing 객체를 보관하지 않는다. */
public abstract class экран_элемент {
    public native String чтение_SMS();
    public native void запись_SMS(String текст);
    public native void установитьГраницы(int горизонтальнаяПозиция, int Вертикаль_позиция, int горизонтальнаяПротяжённость, int высота);
}
