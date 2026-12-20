// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> Łista = new ArrayList<String>(); Łista.add("한글"); Łista.add("😀"); Łista.add("日本語");
        System.out.println(Łista.get(1)); System.out.println(Łista.set(1, "변경")); System.out.println(Łista.remove(0));
        System.out.println(Łista.size()); System.out.println(Łista.get(0));
        Map<String, Integer> Disionaro = new HashMap<String, Integer>();
        Disionaro.put("uno", 1); Disionaro.put("둘", 2); System.out.println(Disionaro.put("uno", 3).intValue());
        System.out.println(Disionaro.get("uno").intValue()); System.out.println(Disionaro.containsKey("둘"));
        System.gc(); System.out.println(Disionaro.remove("둘").intValue()); System.out.println(Disionaro.size());
        Łista.clear(); Disionaro.clear(); System.out.println(Łista.isEmpty()); System.out.println(Disionaro.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("글")));
        String keep = "남는 글"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
