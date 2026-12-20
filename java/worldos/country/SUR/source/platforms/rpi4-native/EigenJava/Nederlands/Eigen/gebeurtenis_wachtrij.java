// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;
/** Eigen scherm Gebeurtenis 큐에 실행할 일을 맡긴다. */
public final class gebeurtenis_wachtrij {
    private gebeurtenis_wachtrij() {}
    public static native void roepLaterAan(UitvoerbareTaak taak_Actie);
    public static native boolean verdeeltGebeurtenissen();
}
