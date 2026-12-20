// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 빛 {
    public static void main(String[] ಆರ್ಗ್ಯುಮೆಂಟುಗಳು) throws Exception {
        int ಮೊತ್ತ = 0;
        int ಅಂಕಿ = 1;
        while (ಅಂಕಿ <= 10) {
            ಮೊತ್ತ = ಮೊತ್ತ + ಅಂಕಿ;
            ಅಂಕಿ = ಅಂಕಿ + 1;
        }
        ಕನ್ನಡ.자체.ಔಟ್_ಪುಟ್.수쓰기(ಮೊತ್ತ);
        ಕನ್ನಡ.자체.ಕಡತ.ಬರೆ("aot.txt", "한글 AOT ಕಡತ 😀");
        ಕನ್ನಡ.자체.ಔಟ್_ಪುಟ್.ಬರೆ_ಸಾಲು(ಕನ್ನಡ.자체.ಕಡತ.ಓದು("aot.txt"));
    }
}
