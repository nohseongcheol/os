// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> 목록 = new ArrayList<String>(); 목록.add("한글"); 목록.add("😀"); 목록.add("日本語");
        System.out.println(목록.get(1)); System.out.println(목록.set(1, "변경")); System.out.println(목록.remove(0));
        System.out.println(목록.size()); System.out.println(목록.get(0));
        Map<String, Integer> Речник = new HashMap<String, Integer>();
        Речник.put("један", 1); Речник.put("둘", 2); System.out.println(Речник.put("један", 3).intValue());
        System.out.println(Речник.get("један").intValue()); System.out.println(Речник.containsKey("둘"));
        System.gc(); System.out.println(Речник.remove("둘").intValue()); System.out.println(Речник.size());
        목록.clear(); Речник.clear(); System.out.println(목록.isEmpty()); System.out.println(Речник.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("Текст")));
        String keep = "남는 Текст"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
