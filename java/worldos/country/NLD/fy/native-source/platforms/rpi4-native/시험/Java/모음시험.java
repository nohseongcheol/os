// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> List = new ArrayList<String>(); List.add("한글"); List.add("😀"); List.add("日本語");
        System.out.println(List.get(1)); System.out.println(List.set(1, "변경")); System.out.println(List.remove(0));
        System.out.println(List.size()); System.out.println(List.get(0));
        Map<String, Integer> Wurdboek = new HashMap<String, Integer>();
        Wurdboek.put("ien", 1); Wurdboek.put("둘", 2); System.out.println(Wurdboek.put("ien", 3).intValue());
        System.out.println(Wurdboek.get("ien").intValue()); System.out.println(Wurdboek.containsKey("둘"));
        System.gc(); System.out.println(Wurdboek.remove("둘").intValue()); System.out.println(Wurdboek.size());
        List.clear(); Wurdboek.clear(); System.out.println(List.isEmpty()); System.out.println(Wurdboek.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("Tekst")));
        String keep = "남는 Tekst"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
