// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.ଜାଭା.문자;

/** 다른 언어가 표준 출력으로 결과를 받을 수 있는 작은 Java ଏଣ୍ଟ୍ରି_ପଏଣ୍ଟ୍. */
public final class 문자명령 {
    public static void main(String[] ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ) {
        if (ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ.length != 1) {
            System.err.println("사용법: 문자명령 ଷ୍ଟ୍ରିଂ_ମୂଲ୍ୟ");
            System.exit(2);
        }
        System.out.println(문자.코드포인트수(ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ[0]));
    }
}
