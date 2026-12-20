#include <파일규약.h>
#include <stdio.h>
int main(int 개수, char **পরিং) {
    (void)개수; (void)পরিং;
    int ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ = 파일열기("stored.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ < 0 || 파일자료쓰기(ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ, "saved-from-C", 12) != 12) return 1;
    if (파일저장확정(ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ) < 0) return 2;
    if (파일닫기(ꯈꯣꯝꯖꯤꯟꯗꯨꯅꯥ_ꯍꯥꯞꯐꯝ) < 0) return 3;
    puts("POSIX FSYNC PASS");
    return 0;
}
