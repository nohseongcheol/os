// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] аргументи) throws Exception {
        int сума = 0;
        int числівник = 1;
        while (числівник <= 10) {
            сума = сума + числівник;
            числівник = числівник + 1;
        }
        українська.своє.Вивід.수쓰기(сума);
        українська.своє.файл.Запис("aot.txt", "한글 AOT файл 😀");
        українська.своє.Вивід.записування_рядок(українська.своє.файл.Читання("aot.txt"));
    }
}
