PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/haqq_hesab

build/haqq_hesab: 미리번역.sh $(wildcard 자바도구/*) ümumi_dil_icrası_Dəstək.s 리눅스시작.s illüstrasiya/haqq_hesab.java
	sh 미리번역.sh --target linux --entry haqq_hesab.İcra_Et -o $@ illüstrasiya/haqq_hesab.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
