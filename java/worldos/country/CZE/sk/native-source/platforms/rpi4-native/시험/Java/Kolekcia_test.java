// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class Kolekcia_test {
    public static void main(String[] a) {
        List<String> položka_Zoznam = new ArrayList<String>(); položka_Zoznam.add("한글"); položka_Zoznam.add("😀"); položka_Zoznam.add("日本語");
        System.out.println(položka_Zoznam.get(1)); System.out.println(položka_Zoznam.set(1, "zmeniť_VALUE")); System.out.println(položka_Zoznam.remove(0));
        System.out.println(položka_Zoznam.size()); System.out.println(položka_Zoznam.get(0));
        Map<String, Integer> slovník = new HashMap<String, Integer>();
        slovník.put("jeden", 1); slovník.put("둘", 2); System.out.println(slovník.put("jeden", 3).intValue());
        System.out.println(slovník.get("jeden").intValue()); System.out.println(slovník.containsKey("둘"));
        System.gc(); System.out.println(slovník.remove("둘").intValue()); System.out.println(slovník.size());
        položka_Zoznam.clear(); slovník.clear(); System.out.println(položka_Zoznam.isEmpty()); System.out.println(slovník.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("Spracovanie_textu")));
        String keep = "남는 Spracovanie_textu"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
