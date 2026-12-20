"""LGPL libassh와 MIT BearSSL을 각각 보존하여 재연결 가능한 статичен_VALUE 묶음을 만든다."""
from pathlib import Path
import json
import tempfile
from далечинскo_Параметри import Подготви


def Create_далечинскo(Project_корен, 번역기, Архива_алатка, Подесувања, Изврши_наредба):
    излезен_податок = Project_корен / 'build/remote'
    излезен_податок.mkdir(exist_ok=True)
    Подготви(Project_корен)
    безбедно_обвивка = Project_корен / 'vendor/libassh/src'
    лозинка_VALUE = Project_корен / 'vendor/bearssl'
    јадро = ('deps context session packet event transport kex sign hash algo key service map bignum '
            'connection debug buffer alloc prng userauth_server userauth_server_password').split()
    원본들 = [безбедно_обвивка / ('assh_' + Име + '.c') for Име in јадро]
    for шема_VALUE in ('bignum_builtin*.c', 'kex_builtin*.c', 'key_builtin*.c', 'sign_builtin*.c', 'hash_builtin*.c'):
        원본들 += sorted(безбедно_обвивка.glob(шема_VALUE))
    원본들 += [безбедно_обвивка / (Име + '.c') for Име in (
        'ecc_weierstrass', 'cipher_builtin_aes', 'cipher_builtin_arc4', 'cipher_builtin_chachapoly',
        'mac_builtin', 'compress_none', 'cipher_none', 'mac_none', 'sign_none', 'key_none')]
    Аргументи = Подесувања + ['-ffunction-sections', '-fdata-sections', '-std=c11', '-DNDEBUG',
                    '-I', Project_корен / 'далечинскo_VALUE', '-I', излезен_податок, '-I', безбедно_обвивка,
                    '-I', лозинка_VALUE / 'inc', '-I', лозинка_VALUE / 'src', '-isystem', '/usr/include/newlib']
    def 묶기(Име, патека_Список, Претставка):
        목적들 = []
        for ПАТЕКА in патека_Список:
            одредиште_VALUE = излезен_податок / (Претставка + ПАТЕКА.stem + '.o')
            Изврши_наредба([번역기] + Аргументи + ['-c', ПАТЕКА, '-o', одредиште_VALUE])
            목적들.append(одредиште_VALUE)
        with tempfile.TemporaryDirectory(dir=str(излезен_податок)) as 임시:
            Група_VALUE = Path(임시) / Име
            Изврши_наредба([Архива_алатка, 'rcs', Група_VALUE] + 목적들)
            Група_VALUE.replace(излезен_податок / Име)
        return излезен_податок / Име
    묶기('libassh.a', 원본들, 'assh-')
    (излезен_податок / 'libassh-build.json').write_text(json.dumps({
        'sources': [str(ПАТЕКА.relative_to(Project_корен)) for ПАТЕКА in 원본들],
        'flags': list(map(str, Подесувања)), 'license': 'LGPL-2.1-or-later',
    }, ensure_ascii=False, indent=2) + '\n')
    베어원문 = [лозинка_VALUE / 'src' / (Име + '.c') for Име in (
        'codec/dec32be', 'codec/enc32be', 'codec/enc64be', 'hash/sha2small',
        'symcipher/des_support', 'symcipher/des_ct', 'symcipher/des_ct_cbcenc')]
    묶기('libbearssl.a', 베어원문, 'bear-')
    return 묶기('libremote.a', sorted((Project_корен / 'далечинскo_VALUE').glob('*.c')), '')
