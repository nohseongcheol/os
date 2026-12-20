// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> फारिलाइ = new ArrayList<String>(); फारिलाइ.add("한글"); फारिलाइ.add("😀"); फारिलाइ.add("日本語");
        System.out.println(फारिलाइ.get(1)); System.out.println(फारिलाइ.set(1, "변경")); System.out.println(फारिलाइ.remove(0));
        System.out.println(फारिलाइ.size()); System.out.println(फारिलाइ.get(0));
        Map<String, Integer> सोदोब_बिहुं = new HashMap<String, Integer>();
        सोदोब_बिहुं.put("से", 1); सोदोब_बिहुं.put("둘", 2); System.out.println(सोदोब_बिहुं.put("से", 3).intValue());
        System.out.println(सोदोब_बिहुं.get("से").intValue()); System.out.println(सोदोब_बिहुं.containsKey("둘"));
        System.gc(); System.out.println(सोदोब_बिहुं.remove("둘").intValue()); System.out.println(सोदोब_बिहुं.size());
        फारिलाइ.clear(); सोदोब_बिहुं.clear(); System.out.println(फारिलाइ.isEmpty()); System.out.println(सोदोब_बिहुं.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("글")));
        String keep = "남는 글"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
