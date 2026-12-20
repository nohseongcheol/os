// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> Tabdart = new ArrayList<String>(); Tabdart.add("한글"); Tabdart.add("😀"); Tabdart.add("日本語");
        System.out.println(Tabdart.get(1)); System.out.println(Tabdart.set(1, "변경")); System.out.println(Tabdart.remove(0));
        System.out.println(Tabdart.size()); System.out.println(Tabdart.get(0));
        Map<String, Integer> Amawal = new HashMap<String, Integer>();
        Amawal.put("yiwen", 1); Amawal.put("둘", 2); System.out.println(Amawal.put("yiwen", 3).intValue());
        System.out.println(Amawal.get("yiwen").intValue()); System.out.println(Amawal.containsKey("둘"));
        System.gc(); System.out.println(Amawal.remove("둘").intValue()); System.out.println(Amawal.size());
        Tabdart.clear(); Amawal.clear(); System.out.println(Tabdart.isEmpty()); System.out.println(Amawal.isEmpty());
        System.out.println("한글😀asekkil".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("글")));
        String keep = "남는 글"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
