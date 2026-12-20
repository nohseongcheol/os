"""LGPL libassh와 MIT BearSSL을 각각 보존하여 재연결 가능한 статик_утга 묶음을 만든다."""
from pathlib import Path
import json
import tempfile
from алсын_Тохиргоо import Бэлтгэх


def үүсгэх_алсын(기준, 번역기, Архив_хэрэгсэл, Тохиргоо, Гүйцэтгэх_команд):
    Хариу = 기준 / 'build/remote'
    Хариу.mkdir(exist_ok=True)
    Бэлтгэх(기준)
    аюулгүй_бүрхүүл = 기준 / 'vendor/libassh/src'
    нууц_үг_утга = 기준 / 'vendor/bearssl'
    кернел = ('deps context session packet event transport kex sign hash algo key service map bignum '
            'connection debug buffer alloc prng userauth_server userauth_server_password').split()
    원본들 = [аюулгүй_бүрхүүл / ('assh_' + Нэр + '.c') for Нэр in кернел]
    for хээ_утга in ('bignum_builtin*.c', 'kex_builtin*.c', 'key_builtin*.c', 'sign_builtin*.c', 'hash_builtin*.c'):
        원본들 += sorted(аюулгүй_бүрхүүл.glob(хээ_утга))
    원본들 += [аюулгүй_бүрхүүл / (Нэр + '.c') for Нэр in (
        'ecc_weierstrass', 'cipher_builtin_aes', 'cipher_builtin_arc4', 'cipher_builtin_chachapoly',
        'mac_builtin', 'compress_none', 'cipher_none', 'mac_none', 'sign_none', 'key_none')]
    인수 = Тохиргоо + ['-ffunction-sections', '-fdata-sections', '-std=c11', '-DNDEBUG',
                    '-I', 기준 / 'алсын_утга', '-I', Хариу, '-I', аюулгүй_бүрхүүл,
                    '-I', нууц_үг_утга / 'inc', '-I', нууц_үг_утга / 'src', '-isystem', '/usr/include/newlib']
    def 묶기(Нэр, зам_Жагсаалт, 접두):
        목적들 = []
        for ЗАМ in зам_Жагсаалт:
            товлосон_газар_утга = Хариу / (접두 + ЗАМ.stem + '.o')
            Гүйцэтгэх_команд([번역기] + 인수 + ['-c', ЗАМ, '-o', товлосон_газар_утга])
            목적들.append(товлосон_газар_утга)
        with tempfile.TemporaryDirectory(dir=str(Хариу)) as 임시:
            бүлэг_утга = Path(임시) / Нэр
            Гүйцэтгэх_команд([Архив_хэрэгсэл, 'rcs', бүлэг_утга] + 목적들)
            бүлэг_утга.replace(Хариу / Нэр)
        return Хариу / Нэр
    묶기('libassh.a', 원본들, 'assh-')
    (Хариу / 'libassh-build.json').write_text(json.dumps({
        'sources': [str(ЗАМ.relative_to(기준)) for ЗАМ in 원본들],
        'flags': list(map(str, Тохиргоо)), 'license': 'LGPL-2.1-or-later',
    }, ensure_ascii=False, indent=2) + '\n')
    베어원문 = [нууц_үг_утга / 'src' / (Нэр + '.c') for Нэр in (
        'codec/dec32be', 'codec/enc32be', 'codec/enc64be', 'hash/sha2small',
        'symcipher/des_support', 'symcipher/des_ct', 'symcipher/des_ct_cbcenc')]
    묶기('libbearssl.a', 베어원문, 'bear-')
    return 묶기('libremote.a', sorted((기준 / 'алсын_утга').glob('*.c')), '')
