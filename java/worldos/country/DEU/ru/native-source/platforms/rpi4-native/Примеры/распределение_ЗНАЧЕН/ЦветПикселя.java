// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class ЦветПикселя {
    public static void main(String[] аргументы) throws Exception {
        int SUM_ЗНАЧЕН = 0;
        int числоЗаписи = 1;
        while (числоЗаписи <= 10) {
            SUM_ЗНАЧЕН = SUM_ЗНАЧЕН + числоЗаписи;
            числоЗаписи = числоЗаписи + 1;
        }
        русский.свой.текстовыйВывод.записатьЧисло(SUM_ЗНАЧЕН);
        русский.свой.файл.Запись("aot.txt", "한글 AOT файл 😀");
        русский.свой.текстовыйВывод.запись_линия(русский.свой.файл.Чтение("aot.txt"));
    }
}
