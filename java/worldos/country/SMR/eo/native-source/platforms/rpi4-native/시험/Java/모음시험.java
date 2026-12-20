// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> listo = new ArrayList<String>(); listo.add("한글"); listo.add("😀"); listo.add("日本語");
        System.out.println(listo.get(1)); System.out.println(listo.set(1, "변경")); System.out.println(listo.remove(0));
        System.out.println(listo.size()); System.out.println(listo.get(0));
        Map<String, Integer> Vortaro = new HashMap<String, Integer>();
        Vortaro.put("unu", 1); Vortaro.put("둘", 2); System.out.println(Vortaro.put("unu", 3).intValue());
        System.out.println(Vortaro.get("unu").intValue()); System.out.println(Vortaro.containsKey("둘"));
        System.gc(); System.out.println(Vortaro.remove("둘").intValue()); System.out.println(Vortaro.size());
        listo.clear(); Vortaro.clear(); System.out.println(listo.isEmpty()); System.out.println(Vortaro.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("Teksto")));
        String keep = "남는 Teksto"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
