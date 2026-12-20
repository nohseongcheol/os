// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 ການປະກາດ·던지기·잡기를 할 수 있는 ຂໍ້ຍົກເວັ້ນ. */
public class ຂໍ້ຍົກເວັ້ນ extends java.lang.Exception {
    public ຂໍ້ຍົກເວັ້ນ() { super(); }
    public ຂໍ້ຍົກເວັ້ນ(String ລາຍລະອຽດ) { super(ລາຍລະອຽດ); }
    public String ລາຍລະອຽດ() { return getMessage(); }
}
