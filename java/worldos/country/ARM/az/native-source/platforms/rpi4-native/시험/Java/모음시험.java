// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> daxiletmə_Siyahı = new ArrayList<String>(); daxiletmə_Siyahı.add("한글"); daxiletmə_Siyahı.add("😀"); daxiletmə_Siyahı.add("日本語");
        System.out.println(daxiletmə_Siyahı.get(1)); System.out.println(daxiletmə_Siyahı.set(1, "dəyişdirmək_VALUE")); System.out.println(daxiletmə_Siyahı.remove(0));
        System.out.println(daxiletmə_Siyahı.size()); System.out.println(daxiletmə_Siyahı.get(0));
        Map<String, Integer> lüğət = new HashMap<String, Integer>();
        lüğət.put("bir", 1); lüğət.put("둘", 2); System.out.println(lüğət.put("bir", 3).intValue());
        System.out.println(lüğət.get("bir").intValue()); System.out.println(lüğət.containsKey("둘"));
        System.gc(); System.out.println(lüğət.remove("둘").intValue()); System.out.println(lüğət.size());
        daxiletmə_Siyahı.clear(); lüğət.clear(); System.out.println(daxiletmə_Siyahı.isEmpty()); System.out.println(lüğət.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("Mətn")));
        String keep = "남는 Mətn"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
