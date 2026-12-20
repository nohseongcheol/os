PYTHON ?= python3
RESOLUTION ?= 640x480
ARGS ?=
.PHONY: all build run test test-compiler test-jvm test-shell test-desktop test-windows test-swing test-stream test-coding test-ftp test-elf test-examples network desktop image sdk
all: build
.PHONY: remote test-remote test-passwords uzak_bağla
remote: build
	$(PYTHON) araçlar/yürütmek_komut.py --remote --resolution $(RESOLUTION) $(ARGS)
uzak_bağla: remote
test-remote: build
	$(PYTHON) araçlar/uzak_bağlantı_test.py
test-passwords: build
	$(PYTHON) araçlar/parola_süre_test.py
.PHONY: test-genet
test-genet:
	mkdir -p build
	clang -std=c11 -Wall -Wextra -Werror -idirafter ağ_Yığın -I vendor/lwip/src/include sınamalar/kablolu_ağ_test.c -o build/genet-mock-test
	build/genet-mock-test
build:
	$(PYTHON) araçlar/oluştur.py
.PHONY: cosl-check cosl-dist test-relink
cosl-check:
	$(PYTHON) araçlar/COSLDağıtımı.py check
cosl-dist: build
	$(PYTHON) araçlar/açmak_RESİM.py --resolution $(RESOLUTION)
test-relink:
	$(PYTHON) araçlar/COSLDağıtımı.py bundle
	$(PYTHON) araçlar/YenidenBağlanmaSınaması.py
desktop: build
	$(PYTHON) araçlar/yürütmek_komut.py --desktop --resolution $(RESOLUTION) $(ARGS)
test-shell: build
	$(PYTHON) araçlar/test_kabuk.py
test-windows: build
	$(PYTHON) araçlar/test_Windows.py
test-swing: build
	$(PYTHON) araçlar/test_Swing.py
test-stream: build
	$(PYTHON) araçlar/test_akış.py
test-ftp: build
	$(PYTHON) araçlar/test_FTP.py
test-elf: build
	$(PYTHON) araçlar/elfiSına.py
test-examples: build
	$(PYTHON) araçlar/örnekleriSına.py
network: build
	$(PYTHON) araçlar/yürütmek_komut.py --network --resolution $(RESOLUTION) $(ARGS)
test-coding: build
	$(PYTHON) araçlar/kodlamayıSına.py
test-desktop: build
	$(PYTHON) araçlar/test_Masaüstü.py
run: build
	$(PYTHON) araçlar/yürütmek_komut.py --resolution $(RESOLUTION) $(ARGS)
test-compiler:
	$(PYTHON) ../../compiler/test_arm64.py
test-jvm: build
	$(PYTHON) araçlar/test_Java_Sanal_Makinesi.py
test: build test-compiler
	$(PYTHON) araçlar/hangılGirdisiniSına.py
	$(PYTHON) araçlar/test_kabuk.py
	$(PYTHON) araçlar/test_Masaüstü.py
	$(PYTHON) araçlar/test_Windows.py
	$(PYTHON) araçlar/test_Swing.py
	$(PYTHON) araçlar/test_akış.py
	$(PYTHON) araçlar/kodlamayıSına.py
	$(PYTHON) araçlar/test_Java_Sanal_Makinesi.py
	$(PYTHON) araçlar/önyüklemeyiSına.py
	$(PYTHON) araçlar/test_paket_iş.py
	$(PYTHON) araçlar/çözme_test.py
	$(PYTHON) araçlar/test_pencere_yeniden_boyutlandırma.py
image: build
	$(PYTHON) araçlar/açmak_RESİM.py --resolution $(RESOLUTION)
	$(PYTHON) araçlar/dışarı_aktarmak_SDK.py
sdk: build
	$(PYTHON) araçlar/dışarı_aktarmak_SDK.py

.PHONY: tümünüDerle oluştur yürütmek_komut sınamalar iletişim Masaüstü_Görünüm RESİM_değer geliştirme_seti
tümünüDerle: all
oluştur: build
yürütmek_komut: run
sınamalar: test
iletişim: network
Masaüstü_Görünüm: desktop
RESİM_değer: image
geliştirme_seti: sdk

.PHONY: test-boot test-remmina test-naming
test-boot: build
	$(PYTHON) araçlar/önyüklemeyiSına.py
test-remmina: build
	$(PYTHON) araçlar/remminaSına.py
test-naming:
	$(PYTHON) araçlar/adlandırmayıDenetle.py --C_Dil
	$(PYTHON) araçlar/doğrudanÇağrılarıDenetle.py
	$(PYTHON) araçlar/kaynak_inceleme.py

.PHONY: test-pip
test-pip: build
	$(PYTHON) araçlar/test_paket_iş.py

.PHONY: test-resolution
test-resolution: build
	$(PYTHON) araçlar/çözme_test.py

.PHONY: test-resize
test-resize: build
	$(PYTHON) araçlar/test_pencere_yeniden_boyutlandırma.py

.PHONY: test-redraw
test-redraw: build
	$(PYTHON) araçlar/EkranYenilemeSınaması.py

.PHONY: test-system
test-system: build
	$(PYTHON) araçlar/test_Sistem_Araçlar.py

.PHONY: test-layers
test-layers: build
	$(PYTHON) araçlar/ÇalışmaZamanıDenetimleri.py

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
