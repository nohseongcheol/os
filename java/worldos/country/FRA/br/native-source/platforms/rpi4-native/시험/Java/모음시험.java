// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> Roll = new ArrayList<String>(); Roll.add("한글"); Roll.add("😀"); Roll.add("日本語");
        System.out.println(Roll.get(1)); System.out.println(Roll.set(1, "변경")); System.out.println(Roll.remove(0));
        System.out.println(Roll.size()); System.out.println(Roll.get(0));
        Map<String, Integer> Geriadur = new HashMap<String, Integer>();
        Geriadur.put("unan", 1); Geriadur.put("둘", 2); System.out.println(Geriadur.put("unan", 3).intValue());
        System.out.println(Geriadur.get("unan").intValue()); System.out.println(Geriadur.containsKey("둘"));
        System.gc(); System.out.println(Geriadur.remove("둘").intValue()); System.out.println(Geriadur.size());
        Roll.clear(); Geriadur.clear(); System.out.println(Roll.isEmpty()); System.out.println(Geriadur.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("Testenn")));
        String keep = "남는 Testenn"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
