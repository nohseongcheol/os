"""LGPL libassh와 MIT BearSSL을 각각 보존하여 재연결 가능한 정적 묶음을 만든다."""
from pathlib import Path
import json
import tempfile
from 원격설정 import 준비


def 원격만들기(기준, 번역기, 묶음도구, Arventennoù_2, 실행):
    Ec_hankad = 기준 / 'build/remote'
    Ec_hankad.mkdir(exist_ok=True)
    준비(기준)
    보안셸 = 기준 / 'vendor/libassh/src'
    Ger_tremen = 기준 / 'vendor/bearssl'
    핵심 = ('deps context session packet event transport kex sign hash algo key service map bignum '
            'connection debug buffer alloc prng userauth_server userauth_server_password').split()
    원본들 = [보안셸 / ('assh_' + Anv + '.c') for Anv in 핵심]
    for Goustur in ('bignum_builtin*.c', 'kex_builtin*.c', 'key_builtin*.c', 'sign_builtin*.c', 'hash_builtin*.c'):
        원본들 += sorted(보안셸.glob(Goustur))
    원본들 += [보안셸 / (Anv + '.c') for Anv in (
        'ecc_weierstrass', 'cipher_builtin_aes', 'cipher_builtin_arc4', 'cipher_builtin_chachapoly',
        'mac_builtin', 'compress_none', 'cipher_none', 'mac_none', 'sign_none', 'key_none')]
    Arventennoù = Arventennoù_2 + ['-ffunction-sections', '-fdata-sections', '-std=c11', '-DNDEBUG',
                    '-I', 기준 / '원격', '-I', Ec_hankad, '-I', 보안셸,
                    '-I', Ger_tremen / 'inc', '-I', Ger_tremen / 'src', '-isystem', '/usr/include/newlib']
    def 묶기(Anv, 경로들, Rakger):
        목적들 = []
        for TREUG in 경로들:
            목적 = Ec_hankad / (Rakger + TREUG.stem + '.o')
            실행([번역기] + Arventennoù + ['-c', TREUG, '-o', 목적])
            목적들.append(목적)
        with tempfile.TemporaryDirectory(dir=str(Ec_hankad)) as 임시:
            묶음 = Path(임시) / Anv
            실행([묶음도구, 'rcs', 묶음] + 목적들)
            묶음.replace(Ec_hankad / Anv)
        return Ec_hankad / Anv
    묶기('libassh.a', 원본들, 'assh-')
    (Ec_hankad / 'libassh-build.json').write_text(json.dumps({
        'sources': [str(TREUG.relative_to(기준)) for TREUG in 원본들],
        'flags': list(map(str, Arventennoù_2)), 'license': 'LGPL-2.1-or-later',
    }, ensure_ascii=False, indent=2) + '\n')
    베어원문 = [Ger_tremen / 'src' / (Anv + '.c') for Anv in (
        'codec/dec32be', 'codec/enc32be', 'codec/enc64be', 'hash/sha2small',
        'symcipher/des_support', 'symcipher/des_ct', 'symcipher/des_ct_cbcenc')]
    묶기('libbearssl.a', 베어원문, 'bear-')
    return 묶기('libremote.a', sorted((기준 / '원격').glob('*.c')), '')
