// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;
/** pulsante 등의 Azione 알림을 받아 처리하는 역할. */
public interface DestinatarioAzioni {
    void ricevere_Action(Action_informativa informativa);
}
