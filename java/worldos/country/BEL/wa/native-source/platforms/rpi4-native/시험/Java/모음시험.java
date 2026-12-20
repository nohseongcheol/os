// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> lisse = new ArrayList<String>(); lisse.add("한글"); lisse.add("😀"); lisse.add("日本語");
        System.out.println(lisse.get(1)); System.out.println(lisse.set(1, "변경")); System.out.println(lisse.remove(0));
        System.out.println(lisse.size()); System.out.println(lisse.get(0));
        Map<String, Integer> 사전 = new HashMap<String, Integer>();
        사전.put("onk", 1); 사전.put("둘", 2); System.out.println(사전.put("onk", 3).intValue());
        System.out.println(사전.get("onk").intValue()); System.out.println(사전.containsKey("둘"));
        System.gc(); System.out.println(사전.remove("둘").intValue()); System.out.println(사전.size());
        lisse.clear(); 사전.clear(); System.out.println(lisse.isEmpty()); System.out.println(사전.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("Tecse")));
        String keep = "남는 Tecse"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
