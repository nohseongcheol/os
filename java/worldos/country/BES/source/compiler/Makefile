PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/berekening

build/berekening: voorafVertaald.sh $(wildcard JavaHulpmiddelen/*) CLR_steun.s StartpuntLinuxProces.s voorbeeld/berekening.java
	sh voorafVertaald.sh --target linux --entry berekening.starten -o $@ voorbeeld/berekening.java

test: all
	$(PYTHON) -m unittest discover -s tests -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
