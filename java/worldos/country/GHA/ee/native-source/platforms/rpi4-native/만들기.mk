PYTHON ?= python3
RESOLUTION ?= 640x480
ARGS ?=
.PHONY: all build run test test-compiler test-jvm test-shell test-desktop test-windows test-swing test-stream test-coding test-ftp test-elf test-examples network desktop image sdk
all: build
.PHONY: remote test-remote test-passwords 원격접속
remote: build
	$(PYTHON) Dɔwɔnuwo/실행.py --remote --resolution $(RESOLUTION) $(ARGS)
원격접속: remote
test-remote: build
	$(PYTHON) Dɔwɔnuwo/원격접속시험.py
test-passwords: build
	$(PYTHON) Dɔwɔnuwo/암호길이시험.py
.PHONY: test-genet
test-genet:
	mkdir -p build
	clang -std=c11 -Wall -Wextra -Werror -idirafter 통신망 -I vendor/lwip/src/include 시험/유선망시험.c -o build/genet-mock-test
	build/genet-mock-test
build:
	$(PYTHON) Dɔwɔnuwo/빌드.py
.PHONY: cosl-check cosl-dist test-relink
cosl-check:
	$(PYTHON) Dɔwɔnuwo/COSL배포.py check
cosl-dist: build
	$(PYTHON) Dɔwɔnuwo/영상만들기.py --resolution $(RESOLUTION)
test-relink:
	$(PYTHON) Dɔwɔnuwo/COSL배포.py bundle
	$(PYTHON) Dɔwɔnuwo/재연결시험.py
desktop: build
	$(PYTHON) Dɔwɔnuwo/실행.py --desktop --resolution $(RESOLUTION) $(ARGS)
test-shell: build
	$(PYTHON) Dɔwɔnuwo/셸시험.py
test-windows: build
	$(PYTHON) Dɔwɔnuwo/창시험.py
test-swing: build
	$(PYTHON) Dɔwɔnuwo/화면요소시험.py
test-stream: build
	$(PYTHON) Dɔwɔnuwo/흐름시험.py
test-ftp: build
	$(PYTHON) Dɔwɔnuwo/파일전송시험.py
test-elf: build
	$(PYTHON) Dɔwɔnuwo/실행파일시험.py
test-examples: build
	$(PYTHON) Dɔwɔnuwo/예제시험.py
network: build
	$(PYTHON) Dɔwɔnuwo/실행.py --network --resolution $(RESOLUTION) $(ARGS)
test-coding: build
	$(PYTHON) Dɔwɔnuwo/코딩시험.py
test-desktop: build
	$(PYTHON) Dɔwɔnuwo/바탕화면시험.py
run: build
	$(PYTHON) Dɔwɔnuwo/실행.py --resolution $(RESOLUTION) $(ARGS)
test-compiler:
	$(PYTHON) ../../compiler/test_arm64.py
test-jvm: build
	$(PYTHON) Dɔwɔnuwo/자바가상기계시험.py
test: build test-compiler
	$(PYTHON) Dɔwɔnuwo/한글입력시험.py
	$(PYTHON) Dɔwɔnuwo/셸시험.py
	$(PYTHON) Dɔwɔnuwo/바탕화면시험.py
	$(PYTHON) Dɔwɔnuwo/창시험.py
	$(PYTHON) Dɔwɔnuwo/화면요소시험.py
	$(PYTHON) Dɔwɔnuwo/흐름시험.py
	$(PYTHON) Dɔwɔnuwo/코딩시험.py
	$(PYTHON) Dɔwɔnuwo/자바가상기계시험.py
	$(PYTHON) Dɔwɔnuwo/부팅시험.py
	$(PYTHON) Dɔwɔnuwo/꾸러미시험.py
	$(PYTHON) Dɔwɔnuwo/해상도시험.py
	$(PYTHON) Dɔwɔnuwo/창크기시험.py
image: build
	$(PYTHON) Dɔwɔnuwo/영상만들기.py --resolution $(RESOLUTION)
	$(PYTHON) Dɔwɔnuwo/개발꾸러미내보내기.py
sdk: build
	$(PYTHON) Dɔwɔnuwo/개발꾸러미내보내기.py

.PHONY: 모두 빌드 실행 시험 통신 바탕화면 영상 개발꾸러미
모두: all
빌드: build
실행: run
시험: test
통신: network
바탕화면: desktop
영상: image
개발꾸러미: sdk

.PHONY: test-boot test-remmina test-naming
test-boot: build
	$(PYTHON) Dɔwɔnuwo/부팅시험.py
test-remmina: build
	$(PYTHON) Dɔwɔnuwo/원격한글시험.py
test-naming:
	$(PYTHON) Dɔwɔnuwo/명명검사.py --시언어
	$(PYTHON) Dɔwɔnuwo/직접호출검사.py
	$(PYTHON) Dɔwɔnuwo/원문검토.py

.PHONY: test-pip
test-pip: build
	$(PYTHON) Dɔwɔnuwo/꾸러미시험.py

.PHONY: test-resolution
test-resolution: build
	$(PYTHON) Dɔwɔnuwo/해상도시험.py

.PHONY: test-resize
test-resize: build
	$(PYTHON) Dɔwɔnuwo/창크기시험.py

.PHONY: test-redraw
test-redraw: build
	$(PYTHON) Dɔwɔnuwo/화면갱신시험.py

.PHONY: test-system
test-system: build
	$(PYTHON) Dɔwɔnuwo/체계도구시험.py

.PHONY: test-layers
test-layers: build
	$(PYTHON) Dɔwɔnuwo/실행계층점검.py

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
