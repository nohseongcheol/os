// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> Dirto = new ArrayList<String>(); Dirto.add("한글"); Dirto.add("😀"); Dirto.add("日本語");
        System.out.println(Dirto.get(1)); System.out.println(Dirto.set(1, "변경")); System.out.println(Dirto.remove(0));
        System.out.println(Dirto.size()); System.out.println(Dirto.get(0));
        Map<String, Integer> Qaallate_Fichaancho = new HashMap<String, Integer>();
        Qaallate_Fichaancho.put("mitte", 1); Qaallate_Fichaancho.put("둘", 2); System.out.println(Qaallate_Fichaancho.put("mitte", 3).intValue());
        System.out.println(Qaallate_Fichaancho.get("mitte").intValue()); System.out.println(Qaallate_Fichaancho.containsKey("둘"));
        System.gc(); System.out.println(Qaallate_Fichaancho.remove("둘").intValue()); System.out.println(Qaallate_Fichaancho.size());
        Dirto.clear(); Qaallate_Fichaancho.clear(); System.out.println(Dirto.isEmpty()); System.out.println(Qaallate_Fichaancho.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("글")));
        String keep = "남는 글"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
