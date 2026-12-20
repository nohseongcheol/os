// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package الإمارات_العربية_المتحدة.JAreOS.مضيف;

import java.util.HashMap;
import java.util.Map;
import الإمارات_العربية_المتحدة.JAreOS.نواة.أجهزة_قيمة;

/** 일반 JVM에서 관리 커널을 결정적으로 시험하는 أجهزة_قيمة 대역이다. */
public final class مضيف_أجهزة implements أجهزة_قيمة {
    private final Map<Integer, Integer> أجهزة_منفذ_قيمة = new HashMap<Integer, Integer>();
    private final StringBuilder سجل_المنفذ_التسلسلي = new StringBuilder();

    @Override
    public void خرج_تسلسلي(String محتوى_قيمة) {
        سجل_المنفذ_التسلسلي.append(محتوى_قيمة);
        System.out.print(محتوى_قيمة);
    }

    @Override
    public int يقرأ_منفذ_بايت(int أجهزة_رقم_المنفذ) {
        Integer قيمة = أجهزة_منفذ_قيمة.get(Integer.valueOf(أجهزة_رقم_المنفذ));
        return قيمة == null ? 0 : قيمة.intValue();
    }

    @Override
    public void كتابة_منفذ_بايت(int أجهزة_رقم_المنفذ, int قيمة) {
        أجهزة_منفذ_قيمة.put(Integer.valueOf(أجهزة_رقم_المنفذ), Integer.valueOf(قيمة & 0xff));
    }

    @Override
    public void إيقاف_المعالج() {
        // مضيف 시험에서는 التالي_عنصر 사건을 기다리지 않고 즉시 반환한다.
    }

    public String سجل_المنفذ_التسلسلي() {
        return سجل_المنفذ_التسلسلي.toString();
    }
}

