PYTHON ?= python3
RESOLUTION ?= 640x480
ARGS ?=
.PHONY: all build run test test-compiler test-jvm test-shell test-desktop test-windows test-swing test-stream test-coding test-ftp test-elf test-examples network desktop image sdk
all: build
.PHONY: remote test-remote test-passwords extern_VERBINDEN
remote: build
	$(PYTHON) hulpmiddelen/Uitvoeren_opdracht.py --remote --resolution $(RESOLUTION) $(ARGS)
extern_VERBINDEN: remote
test-remote: build
	$(PYTHON) hulpmiddelen/externe_verbinding_test.py
test-passwords: build
	$(PYTHON) hulpmiddelen/wachtwoord_tijdsduur_test.py
.PHONY: test-genet
test-genet:
	mkdir -p build
	clang -std=c11 -Wall -Wextra -Werror -idirafter net_stack -I vendor/lwip/src/include tests/bekabeld_net_test.c -o build/genet-mock-test
	build/genet-mock-test
build:
	$(PYTHON) hulpmiddelen/bouwen.py
.PHONY: cosl-check cosl-dist test-relink
cosl-check:
	$(PYTHON) hulpmiddelen/COSLDistributie.py check
cosl-dist: build
	$(PYTHON) hulpmiddelen/maken_kopie.py --resolution $(RESOLUTION)
test-relink:
	$(PYTHON) hulpmiddelen/COSLDistributie.py bundle
	$(PYTHON) hulpmiddelen/Herverbindingstest.py
desktop: build
	$(PYTHON) hulpmiddelen/Uitvoeren_opdracht.py --desktop --resolution $(RESOLUTION) $(ARGS)
test-shell: build
	$(PYTHON) hulpmiddelen/test_Shell.py
test-windows: build
	$(PYTHON) hulpmiddelen/test_Windows.py
test-swing: build
	$(PYTHON) hulpmiddelen/test_Swing.py
test-stream: build
	$(PYTHON) hulpmiddelen/test_Stream.py
test-ftp: build
	$(PYTHON) hulpmiddelen/test_FTP.py
test-elf: build
	$(PYTHON) hulpmiddelen/testELF.py
test-examples: build
	$(PYTHON) hulpmiddelen/testVoorbeelden.py
network: build
	$(PYTHON) hulpmiddelen/Uitvoeren_opdracht.py --network --resolution $(RESOLUTION) $(ARGS)
test-coding: build
	$(PYTHON) hulpmiddelen/testProgrammeren.py
test-desktop: build
	$(PYTHON) hulpmiddelen/test_pc.py
run: build
	$(PYTHON) hulpmiddelen/Uitvoeren_opdracht.py --resolution $(RESOLUTION) $(ARGS)
test-compiler:
	$(PYTHON) ../../compiler/test_arm64.py
test-jvm: build
	$(PYTHON) hulpmiddelen/test_JVM.py
test: build test-compiler
	$(PYTHON) hulpmiddelen/testHangulInvoer.py
	$(PYTHON) hulpmiddelen/test_Shell.py
	$(PYTHON) hulpmiddelen/test_pc.py
	$(PYTHON) hulpmiddelen/test_Windows.py
	$(PYTHON) hulpmiddelen/test_Swing.py
	$(PYTHON) hulpmiddelen/test_Stream.py
	$(PYTHON) hulpmiddelen/testProgrammeren.py
	$(PYTHON) hulpmiddelen/test_JVM.py
	$(PYTHON) hulpmiddelen/testOpstarten.py
	$(PYTHON) hulpmiddelen/test_bundel.py
	$(PYTHON) hulpmiddelen/resolutie_test.py
	$(PYTHON) hulpmiddelen/testVenstervergroting.py
image: build
	$(PYTHON) hulpmiddelen/maken_kopie.py --resolution $(RESOLUTION)
	$(PYTHON) hulpmiddelen/exporteren_SDK.py
sdk: build
	$(PYTHON) hulpmiddelen/exporteren_SDK.py

.PHONY: bouwAlles bouwen Uitvoeren_opdracht tests communicatie pc_Weergave kopie_WAARDE Development_Kit
bouwAlles: all
bouwen: build
Uitvoeren_opdracht: run
tests: test
communicatie: network
pc_Weergave: desktop
kopie_WAARDE: image
Development_Kit: sdk

.PHONY: test-boot test-remmina test-naming
test-boot: build
	$(PYTHON) hulpmiddelen/testOpstarten.py
test-remmina: build
	$(PYTHON) hulpmiddelen/testRemmina.py
test-naming:
	$(PYTHON) hulpmiddelen/controleerNaamgeving.py --C_Taal
	$(PYTHON) hulpmiddelen/controleerRechtstreekseAanroepen.py
	$(PYTHON) hulpmiddelen/bron_beoordeling.py

.PHONY: test-pip
test-pip: build
	$(PYTHON) hulpmiddelen/test_bundel.py

.PHONY: test-resolution
test-resolution: build
	$(PYTHON) hulpmiddelen/resolutie_test.py

.PHONY: test-resize
test-resize: build
	$(PYTHON) hulpmiddelen/testVenstervergroting.py

.PHONY: test-redraw
test-redraw: build
	$(PYTHON) hulpmiddelen/scherm_vernieuwen_test.py

.PHONY: test-system
test-system: build
	$(PYTHON) hulpmiddelen/test_Systeem_Hulpprogramma_s.py

.PHONY: test-layers
test-layers: build
	$(PYTHON) hulpmiddelen/Uitvoeringscontroles.py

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
