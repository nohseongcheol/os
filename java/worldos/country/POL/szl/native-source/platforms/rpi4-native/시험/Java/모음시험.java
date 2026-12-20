// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> Wykoz = new ArrayList<String>(); Wykoz.add("한글"); Wykoz.add("😀"); Wykoz.add("日本語");
        System.out.println(Wykoz.get(1)); System.out.println(Wykoz.set(1, "변경")); System.out.println(Wykoz.remove(0));
        System.out.println(Wykoz.size()); System.out.println(Wykoz.get(0));
        Map<String, Integer> Słownik = new HashMap<String, Integer>();
        Słownik.put("jedyn", 1); Słownik.put("둘", 2); System.out.println(Słownik.put("jedyn", 3).intValue());
        System.out.println(Słownik.get("jedyn").intValue()); System.out.println(Słownik.containsKey("둘"));
        System.gc(); System.out.println(Słownik.remove("둘").intValue()); System.out.println(Słownik.size());
        Wykoz.clear(); Słownik.clear(); System.out.println(Wykoz.isEmpty()); System.out.println(Słownik.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("글")));
        String keep = "남는 글"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
