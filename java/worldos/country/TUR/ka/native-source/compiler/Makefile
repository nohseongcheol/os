PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/ანგარიში

build/ანგარიში: 미리번역.sh $(wildcard 자바도구/*) საერთო_ენობრივი_გარემო_მხარდაჭერა.s 리눅스시작.s მაგალითები/ანგარიში.java
	sh 미리번역.sh --target linux --entry ანგარიში.გაშვება -o $@ მაგალითები/ანგარიში.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
