// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 통신시험 {
    public static int ᎠᎢᏎᏍᏗ() {
        int ᎢᎬᏱᎢ = ᎬᏗᏍᎩ.ᎯᏍᏚᎢ_ᏧᎾᏚᏓᎵ(45000);
        if (ᎢᎬᏱᎢ < 0) { ᎬᏗᏍᎩ.ᎪᏪᎶᏗ("NETWORK UNAVAILABLE\n"); return 3; }
        int[] ᎦᏟᏌᏅᎯ = new int[8];
        boolean 통과 = ᎬᏗᏍᎩ.ᎯᏍᏚᎢ_ᏧᎾᏚᏓᎵ(45000) == -98
            && ᎬᏗᏍᎩ.자료받기(ᎢᎬᏱᎢ, ᎦᏟᏌᏅᎯ, 0) == -11
            && ᎬᏗᏍᎩ.자료받기(ᎢᎬᏱᎢ, ᎦᏟᏌᏅᎯ, 50) == -110
            && ᎬᏗᏍᎩ.자료받기(ᎢᎬᏱᎢ, ᎦᏟᏌᏅᎯ, 3000) == -22
            && ᎬᏗᏍᎩ.ᏫᎦᏅᏗ_ᎦᏟᏌᏅᎯ(ᎢᎬᏱᎢ, 0x0a000202, 9, ᎦᏟᏌᏅᎯ, 9) == -90
            && ᎬᏗᏍᎩ.자료받기(ᎢᎬᏱᎢ, null, 0) == -14
            && ᎬᏗᏍᎩ.ᎯᏍᏚᎲᎦ_ᏧᎾᏚᏓᎵ(ᎢᎬᏱᎢ) == 0 && ᎬᏗᏍᎩ.ᎯᏍᏚᎲᎦ_ᏧᎾᏚᏓᎵ(ᎢᎬᏱᎢ) == -9;
        ᎬᏗᏍᎩ.ᎪᏪᎶᏗ(통과 ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return 통과 ? 0 : 1;
    }
}
