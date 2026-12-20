"""LGPL libassh와 MIT BearSSL을 각각 보존하여 재연결 가능한 정적 묶음을 만든다."""
from pathlib import Path
import json
import tempfile
from 원격설정 import 준비


def 원격만들기(기준, 번역기, 묶음도구, U_kúuchíil_útskinaj_ba_alo_ob, 실행):
    출력 = 기준 / 'build/remote'
    출력.mkdir(exist_ok=True)
    준비(기준)
    보안셸 = 기준 / 'vendor/libassh/src'
    Koontrasenia = 기준 / 'vendor/bearssl'
    핵심 = ('deps context session packet event transport kex sign hash algo key service map bignum '
            'connection debug buffer alloc prng userauth_server userauth_server_password').split()
    원본들 = [보안셸 / ('assh_' + kʼaabaʼ + '.c') for kʼaabaʼ in 핵심]
    for 패턴 in ('bignum_builtin*.c', 'kex_builtin*.c', 'key_builtin*.c', 'sign_builtin*.c', 'hash_builtin*.c'):
        원본들 += sorted(보안셸.glob(패턴))
    원본들 += [보안셸 / (kʼaabaʼ + '.c') for kʼaabaʼ in (
        'ecc_weierstrass', 'cipher_builtin_aes', 'cipher_builtin_arc4', 'cipher_builtin_chachapoly',
        'mac_builtin', 'compress_none', 'cipher_none', 'mac_none', 'sign_none', 'key_none')]
    인수 = U_kúuchíil_útskinaj_ba_alo_ob + ['-ffunction-sections', '-fdata-sections', '-std=c11', '-DNDEBUG',
                    '-I', 기준 / '원격', '-I', 출력, '-I', 보안셸,
                    '-I', Koontrasenia / 'inc', '-I', Koontrasenia / 'src', '-isystem', '/usr/include/newlib']
    def 묶기(kʼaabaʼ, 경로들, 접두):
        목적들 = []
        for 경로 in 경로들:
            목적 = 출력 / (접두 + 경로.stem + '.o')
            실행([번역기] + 인수 + ['-c', 경로, '-o', 목적])
            목적들.append(목적)
        with tempfile.TemporaryDirectory(dir=str(출력)) as 임시:
            묶음 = Path(임시) / kʼaabaʼ
            실행([묶음도구, 'rcs', 묶음] + 목적들)
            묶음.replace(출력 / kʼaabaʼ)
        return 출력 / kʼaabaʼ
    묶기('libassh.a', 원본들, 'assh-')
    (출력 / 'libassh-build.json').write_text(json.dumps({
        'sources': [str(경로.relative_to(기준)) for 경로 in 원본들],
        'flags': list(map(str, U_kúuchíil_útskinaj_ba_alo_ob)), 'license': 'LGPL-2.1-or-later',
    }, ensure_ascii=False, indent=2) + '\n')
    베어원문 = [Koontrasenia / 'src' / (kʼaabaʼ + '.c') for kʼaabaʼ in (
        'codec/dec32be', 'codec/enc32be', 'codec/enc64be', 'hash/sha2small',
        'symcipher/des_support', 'symcipher/des_ct', 'symcipher/des_ct_cbcenc')]
    묶기('libbearssl.a', 베어원문, 'bear-')
    return 묶기('libremote.a', sorted((기준 / '원격').glob('*.c')), '')
