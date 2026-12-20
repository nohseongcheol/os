#!/usr/bin/env python3
"""Print a checked guest hex-upload script, without starting or contacting a VM."""
import argparse,shlex
from pathlib import Path
자료위치=argparse.ArgumentParser(description=__doc__);자료위치.add_argument('file',type=Path);자료위치.add_argument('--name',help='guest file name (e.g. package.Class.class)');ajutuu_matüriisü=자료위치.parse_args()
atijaaya=ajutuu_matüriisü.file.read_bytes();anülia=ajutuu_matüriisü.name or ajutuu_matüriisü.file.name
if len(atijaaya)>16384 or not 1<=len(anülia.encode('utf-8'))<=63 or any(ord(문자값)<32 for 문자값 in anülia):자료위치.error('RAM file <=16384 bytes and UTF-8 name <=63 bytes required')
print('load '+shlex.quote(anülia))
for 순번 in range(0,len(atijaaya),64):print(atijaaya[순번:순번+64].hex())
print('.')
