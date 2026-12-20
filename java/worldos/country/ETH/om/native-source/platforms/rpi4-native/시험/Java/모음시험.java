// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> Tarree = new ArrayList<String>(); Tarree.add("한글"); Tarree.add("😀"); Tarree.add("日本語");
        System.out.println(Tarree.get(1)); System.out.println(Tarree.set(1, "변경")); System.out.println(Tarree.remove(0));
        System.out.println(Tarree.size()); System.out.println(Tarree.get(0));
        Map<String, Integer> Galmee_jechootaa = new HashMap<String, Integer>();
        Galmee_jechootaa.put("tokko", 1); Galmee_jechootaa.put("둘", 2); System.out.println(Galmee_jechootaa.put("tokko", 3).intValue());
        System.out.println(Galmee_jechootaa.get("tokko").intValue()); System.out.println(Galmee_jechootaa.containsKey("둘"));
        System.gc(); System.out.println(Galmee_jechootaa.remove("둘").intValue()); System.out.println(Galmee_jechootaa.size());
        Tarree.clear(); Galmee_jechootaa.clear(); System.out.println(Tarree.isEmpty()); System.out.println(Galmee_jechootaa.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("글")));
        String keep = "남는 글"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
