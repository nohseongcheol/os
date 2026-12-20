// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> পরিং = new ArrayList<String>(); পরিং.add("한글"); পরিং.add("😀"); পরিং.add("日本語");
        System.out.println(পরিং.get(1)); System.out.println(পরিং.set(1, "변경")); System.out.println(পরিং.remove(0));
        System.out.println(পরিং.size()); System.out.println(পরিং.get(0));
        Map<String, Integer> দিক্সনারী = new HashMap<String, Integer>();
        দিক্সনারী.put("하나", 1); দিক্সনারী.put("둘", 2); System.out.println(দিক্সনারী.put("하나", 3).intValue());
        System.out.println(দিক্সনারী.get("하나").intValue()); System.out.println(দিক্সনারী.containsKey("둘"));
        System.gc(); System.out.println(দিক্সনারী.remove("둘").intValue()); System.out.println(দিক্সনারী.size());
        পরিং.clear(); দিক্সনারী.clear(); System.out.println(পরিং.isEmpty()); System.out.println(দিক্সনারী.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("글")));
        String keep = "남는 글"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
