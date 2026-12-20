PYTHON ?= python3
RESOLUTION ?= 640x480
ARGS ?=
.PHONY: all build run test test-compiler test-jvm test-shell test-desktop test-windows test-swing test-stream test-coding test-ftp test-elf test-examples network desktop image sdk
all: build
.PHONY: remote test-remote test-passwords 원격접속
remote: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ.py --remote --resolution $(RESOLUTION) $(ARGS)
원격접속: remote
test-remote: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/원격접속시험.py
test-passwords: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏍᏚᎢᏍᏙᏗ_ᎥᎧᏁᎬᎢ_ᏱᎦᏅᎯᏓ_ᎠᏓᎪᎵᏰᏍᎩ.py
.PHONY: test-genet
test-genet:
	mkdir -p build
	clang -std=c11 -Wall -Wextra -Werror -idirafter 통신망 -I vendor/lwip/src/include 시험/유선망시험.c -o build/genet-mock-test
	build/genet-mock-test
build:
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎪᏢᏍᎩ_ᏄᏍᏗᏓᏅᎢ.py
.PHONY: cosl-check cosl-dist test-relink
cosl-check:
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/COSL배포.py check
cosl-dist: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/영상만들기.py --resolution $(RESOLUTION)
test-relink:
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/COSL배포.py bundle
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/재연결시험.py
desktop: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ.py --desktop --resolution $(RESOLUTION) $(ARGS)
test-shell: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏓᎪᎵᏰᏍᎩ_ᎤᏯᏍᎦ.py
test-windows: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏓᎪᎵᏰᏍᎩ_Windows.py
test-swing: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/화면요소시험.py
test-stream: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏓᎪᎵᏰᏍᎩ_ᎤᏪᎬ.py
test-ftp: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏓᎪᎵᏰᏍᎩ_FTP.py
test-elf: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/실행파일시험.py
test-examples: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/예제시험.py
network: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ.py --network --resolution $(RESOLUTION) $(ARGS)
test-coding: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/코딩시험.py
test-desktop: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏓᎪᎵᏰᏍᎩ_ᎦᏍᎩᎶᎩ_ᎦᏚ.py
run: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ.py --resolution $(RESOLUTION) $(ARGS)
test-compiler:
	$(PYTHON) ../../compiler/test_arm64.py
test-jvm: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/자바가상기계시험.py
test: build test-compiler
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/한글입력시험.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏓᎪᎵᏰᏍᎩ_ᎤᏯᏍᎦ.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏓᎪᎵᏰᏍᎩ_ᎦᏍᎩᎶᎩ_ᎦᏚ.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏓᎪᎵᏰᏍᎩ_Windows.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/화면요소시험.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏓᎪᎵᏰᏍᎩ_ᎤᏪᎬ.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/코딩시험.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/자바가상기계시험.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/부팅시험.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏓᎪᎵᏰᏍᎩ_ᎦᏇᏅᎯ.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᏫᏓᏤᎸ_ᎤᏓᏴᎳᏛ_ᎠᏓᎪᎵᏰᏍᎩ.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/창크기시험.py
image: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/영상만들기.py --resolution $(RESOLUTION)
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/개발꾸러미내보내기.py
sdk: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/개발꾸러미내보내기.py

.PHONY: 모두 ᎪᏢᏍᎩ_ᏄᏍᏗᏓᏅᎢ ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ 시험 통신 ᎦᏍᎩᎶᎩ_ᎦᏚ_ᎯᎪᎵᏯ ᎤᏓᏴᎳᏛ_ᏧᎬᏩᎶᏗᏯ 개발꾸러미
모두: all
ᎪᏢᏍᎩ_ᏄᏍᏗᏓᏅᎢ: build
ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ: run
시험: test
통신: network
ᎦᏍᎩᎶᎩ_ᎦᏚ_ᎯᎪᎵᏯ: desktop
ᎤᏓᏴᎳᏛ_ᏧᎬᏩᎶᏗᏯ: image
개발꾸러미: sdk

.PHONY: test-boot test-remmina test-naming
test-boot: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/부팅시험.py
test-remmina: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/원격한글시험.py
test-naming:
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/명명검사.py --시언어
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/직접호출검사.py
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎦᏟᏌᏅᎯ_ᏘᎪᎵᏯ.py

.PHONY: test-pip
test-pip: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᎠᏓᎪᎵᏰᏍᎩ_ᎦᏇᏅᎯ.py

.PHONY: test-resolution
test-resolution: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/ᏫᏓᏤᎸ_ᎤᏓᏴᎳᏛ_ᎠᏓᎪᎵᏰᏍᎩ.py

.PHONY: test-resize
test-resize: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/창크기시험.py

.PHONY: test-redraw
test-redraw: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/화면갱신시험.py

.PHONY: test-system
test-system: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/체계도구시험.py

.PHONY: test-layers
test-layers: build
	$(PYTHON) ᎪᎱᏍᏗ_ᎬᏔᏂᏓᏍᏗ_ᎧᏁᏌᎢ/실행계층점검.py

.PHONY: clean
clean:
	# Keep device credentials and downloaded packages.
	@if test -d build/remote; then \
		find build/remote -mindepth 1 -maxdepth 1 ! -name access.json ! -name host-key.der -exec rm -rf -- {} +; \
	fi
	@if test -d build; then \
		find build -mindepth 1 -maxdepth 1 ! -name remote ! -name pip-cache -exec rm -rf -- {} +; \
	fi
	rm -rf -- dist
