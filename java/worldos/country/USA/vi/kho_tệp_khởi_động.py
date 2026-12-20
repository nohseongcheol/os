"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def ghi_kho_tệp_khởi_động(các_mục, đường_dẫn_đầu_ra):
    số_nút_chỉ_mục = 1
    with Path(đường_dẫn_đầu_ra).open('wb') as luồng_đầu_ra:
        for tên_mục, chế_độ_tệp, dãy_byte_nội_dung, số_thiết_bị_chính, số_thiết_bị_phụ in list(các_mục) + [('TRAILER!!!', 0, b'', 0, 0)]:
            dãy_byte_tên = tên_mục.encode('utf-8') + b'\0'
            các_trường_đầu = [số_nút_chỉ_mục, chế_độ_tệp, 0, 0, 1, 0, len(dãy_byte_nội_dung), 0, 0, số_thiết_bị_chính, số_thiết_bị_phụ, len(dãy_byte_tên), 0]
            luồng_đầu_ra.write(b'070701' + b''.join(('%08x' % giá_trị_trường).encode() for giá_trị_trường in các_trường_đầu))
            luồng_đầu_ra.write(dãy_byte_tên)
            luồng_đầu_ra.write(b'\0' * (-(110 + len(dãy_byte_tên)) % 4))
            luồng_đầu_ra.write(dãy_byte_nội_dung)
            luồng_đầu_ra.write(b'\0' * (-len(dãy_byte_nội_dung) % 4))
            số_nút_chỉ_mục += 1

def liệt_kê_mục_thư_mục(thư_mục_gốc):
    thư_mục_gốc = Path(thư_mục_gốc)
    for đường_dẫn_mục in sorted(thư_mục_gốc.rglob('*')):
        trạng_thái_tệp = đường_dẫn_mục.lstat()
        chế_độ_tệp = trạng_thái_tệp.st_mode
        if đường_dẫn_mục.is_symlink():
            dãy_byte_nội_dung = os.readlink(str(đường_dẫn_mục)).encode()
        elif stat.S_ISREG(chế_độ_tệp):
            dãy_byte_nội_dung = đường_dẫn_mục.read_bytes()
        elif stat.S_ISDIR(chế_độ_tệp):
            dãy_byte_nội_dung = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(đường_dẫn_mục))
        yield str(đường_dẫn_mục.relative_to(thư_mục_gốc)), chế_độ_tệp, dãy_byte_nội_dung, 0, 0
