// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package русский.свой;

/** 한국어로 декларация·던지기·잡기를 할 числоЗаписи 있는 ИсключениеОтсутствующегоФайла. */
public class ИсключениеОтсутствующегоФайла extends входные_данные_выход_исключение {
    public ИсключениеОтсутствующегоФайла() { super(); }
    public ИсключениеОтсутствующегоФайла(String описание) { super(описание); }
    public String описание() { return getMessage(); }
}
