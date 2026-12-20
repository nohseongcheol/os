// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> لسٹ = new ArrayList<String>(); لسٹ.add("한글"); لسٹ.add("😀"); لسٹ.add("日本語");
        System.out.println(لسٹ.get(1)); System.out.println(لسٹ.set(1, "변경")); System.out.println(لسٹ.remove(0));
        System.out.println(لسٹ.size()); System.out.println(لسٹ.get(0));
        Map<String, Integer> لغت = new HashMap<String, Integer>();
        لغت.put("اَکھ", 1); لغت.put("둘", 2); System.out.println(لغت.put("اَکھ", 3).intValue());
        System.out.println(لغت.get("اَکھ").intValue()); System.out.println(لغت.containsKey("둘"));
        System.gc(); System.out.println(لغت.remove("둘").intValue()); System.out.println(لغت.size());
        لسٹ.clear(); لغت.clear(); System.out.println(لسٹ.isEmpty()); System.out.println(لغت.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("글")));
        String keep = "남는 글"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
