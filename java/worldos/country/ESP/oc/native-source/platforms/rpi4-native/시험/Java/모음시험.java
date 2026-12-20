// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> Lista = new ArrayList<String>(); Lista.add("한글"); Lista.add("😀"); Lista.add("日本語");
        System.out.println(Lista.get(1)); System.out.println(Lista.set(1, "변경")); System.out.println(Lista.remove(0));
        System.out.println(Lista.size()); System.out.println(Lista.get(0));
        Map<String, Integer> Diccionari = new HashMap<String, Integer>();
        Diccionari.put("un", 1); Diccionari.put("둘", 2); System.out.println(Diccionari.put("un", 3).intValue());
        System.out.println(Diccionari.get("un").intValue()); System.out.println(Diccionari.containsKey("둘"));
        System.gc(); System.out.println(Diccionari.remove("둘").intValue()); System.out.println(Diccionari.size());
        Lista.clear(); Diccionari.clear(); System.out.println(Lista.isEmpty()); System.out.println(Diccionari.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("Tèxte")));
        String keep = "남는 Tèxte"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
