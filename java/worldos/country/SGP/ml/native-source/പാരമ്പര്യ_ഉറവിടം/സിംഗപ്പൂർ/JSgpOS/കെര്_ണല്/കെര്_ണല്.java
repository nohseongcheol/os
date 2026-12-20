// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package സിംഗപ്പൂർ.JSgpOS.കെര്_ണല്;

import സിംഗപ്പൂർ.JSgpOS.기억공간.മെമ്മറി_മാനേജര്;
import സിംഗപ്പൂർ.JSgpOS.기억공간.പേജ്_മാനേജര്;
import സിംഗപ്പൂർ.JSgpOS.ഇന്പുട്ട്.입력관리자;
import സിംഗപ്പൂർ.JSgpOS.작업.പ്രോസസ്_മൂല്യം;
import സിംഗപ്പൂർ.JSgpOS.작업.ഷെഡ്യൂളർ;
import സിംഗപ്പൂർ.JSgpOS.체계호출.체계호출;
import സിംഗപ്പൂർ.JSgpOS.ഫയല്_സിസ്റ്റം.파일서술자표;
import സിംഗപ്പൂർ.JSgpOS.ഫയല്_സിസ്റ്റം.ഫയല്_സിസ്റ്റം;

/** Java 관리 커널의 조립과 시작을 담당한다. */
public final class കെര്_ണല് {
    private final 하드웨어 മൊബൈൽ_മൂല്യം;
    private final മെമ്മറി_മാനേജര് 기억공간 = new മെമ്മറി_മാനേജര്(32 * 1024 * 1024);
    private final പേജ്_മാനേജര് 쪽관리 = new പേജ്_മാനേജര്();
    private final ഫയല്_സിസ്റ്റം ഫയല്_സിസ്റ്റം = new ഫയല്_സിസ്റ്റം();
    private final ഷെഡ്യൂളർ ഷെഡ്യൂളർ = new ഷെഡ്യൂളർ(쪽관리);
    private final 입력관리자 입력관리 = new 입력관리자(256);
    private final പ്രോസസ്_മൂല്യം 첫과정;
    private final 체계호출 체계호출;

    public കെര്_ണല്(하드웨어 മൊബൈൽ_മൂല്യം) {
        this.മൊബൈൽ_മൂല്യം = മൊബൈൽ_മൂല്യം;
        첫과정 = ഷെഡ്യൂളർ.첫과정(new 파일서술자표(ഫയല്_സിസ്റ്റം));
        체계호출 = new 체계호출(ഫയല്_സിസ്റ്റം, 쪽관리, ഷെഡ്യൂളർ, മൊബൈൽ_മൂല്യം, 입력관리);
    }

    public void നടപ്പിലാക്കുക() {
        മൊബൈൽ_മൂല്യം.직렬출력("=== JSgpOS 관리 കെര്_ണല്_മൂല്യം ===\n");
    }

    public void 한단계실행() {
        മൊബൈൽ_മൂല്യം.중앙처리장치멈춤();
    }

    public മെമ്മറി_മാനേജര് 기억공간() {
        return 기억공간;
    }

    public പേജ്_മാനേജര് 쪽관리() {
        return 쪽관리;
    }

    public ഫയല്_സിസ്റ്റം ഫയല്_സിസ്റ്റം() {
        return ഫയല്_സിസ്റ്റം;
    }

    public ഷെഡ്യൂളർ ഷെഡ്യൂളർ() {
        return ഷെഡ്യൂളർ;
    }

    public 입력관리자 입력관리() {
        return 입력관리;
    }

    public പ്രോസസ്_മൂല്യം 첫과정() {
        return 첫과정;
    }

    public 체계호출 체계호출() {
        return 체계호출;
    }
}
