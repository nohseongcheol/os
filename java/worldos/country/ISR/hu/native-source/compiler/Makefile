PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/kalkuláció

build/kalkuláció: 미리번역.sh $(wildcard 자바도구/*) CLR_támogat.s LinuxFolyamatBelépésiPont.s példa/kalkuláció.java
	sh 미리번역.sh --target linux --entry kalkuláció.Futtatás -o $@ példa/kalkuláció.java

test: all
	$(PYTHON) -m unittest discover -s Tesztek -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
