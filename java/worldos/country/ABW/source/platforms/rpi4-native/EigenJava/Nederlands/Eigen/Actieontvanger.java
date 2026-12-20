// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;
/** knop 등의 Actie 알림을 받아 처리하는 역할. */
public interface Actieontvanger {
    void ontvangen_Actie(Actie_kennisgeving kennisgeving);
}
