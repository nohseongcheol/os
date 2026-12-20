// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.IRQ;

@FunctionalInterface
public interface IRQ_işleyici {
    int işlem_değer_girdi(int saklananYığınAdresi);
}

