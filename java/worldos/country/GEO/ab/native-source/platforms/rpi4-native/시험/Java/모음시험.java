// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> Асиа = new ArrayList<String>(); Асиа.add("한글"); Асиа.add("😀"); Асиа.add("日本語");
        System.out.println(Асиа.get(1)); System.out.println(Асиа.set(1, "변경")); System.out.println(Асиа.remove(0));
        System.out.println(Асиа.size()); System.out.println(Асиа.get(0));
        Map<String, Integer> Ажәар = new HashMap<String, Integer>();
        Ажәар.put("акы", 1); Ажәар.put("둘", 2); System.out.println(Ажәар.put("акы", 3).intValue());
        System.out.println(Ажәар.get("акы").intValue()); System.out.println(Ажәар.containsKey("둘"));
        System.gc(); System.out.println(Ажәар.remove("둘").intValue()); System.out.println(Ажәар.size());
        Асиа.clear(); Ажәар.clear(); System.out.println(Асиа.isEmpty()); System.out.println(Ажәар.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("글")));
        String keep = "남는 글"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
