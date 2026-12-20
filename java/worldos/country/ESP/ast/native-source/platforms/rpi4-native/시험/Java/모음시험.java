// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
public class 모음시험 {
    public static void main(String[] a) {
        List<String> llista = new ArrayList<String>(); llista.add("한글"); llista.add("😀"); llista.add("日本語");
        System.out.println(llista.get(1)); System.out.println(llista.set(1, "변경")); System.out.println(llista.remove(0));
        System.out.println(llista.size()); System.out.println(llista.get(0));
        Map<String, Integer> Diccionariu = new HashMap<String, Integer>();
        Diccionariu.put("un", 1); Diccionariu.put("둘", 2); System.out.println(Diccionariu.put("un", 3).intValue());
        System.out.println(Diccionariu.get("un").intValue()); System.out.println(Diccionariu.containsKey("둘"));
        System.gc(); System.out.println(Diccionariu.remove("둘").intValue()); System.out.println(Diccionariu.size());
        llista.clear(); Diccionariu.clear(); System.out.println(llista.isEmpty()); System.out.println(Diccionariu.isEmpty());
        System.out.println("한글😀문자".substring(2, 4).concat("!")); System.out.println("한글".equals("한".concat("Testu")));
        String keep = "남는 Testu"; int sum = 0;
        for (int i = 0; i < 350; i++) { int[] garbage = new int[200]; garbage[0] = i; sum += garbage[0]; }
        System.out.println(sum); System.out.println(keep);
    }
}
