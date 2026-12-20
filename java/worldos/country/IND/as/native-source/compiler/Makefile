PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/গণনা

build/গণনা: 미리번역.sh $(wildcard 자바도구/*) উমৈহতীয়া_ভাষা_ৰানটাইম_সমর্থন.s 리눅스시작.s উদাহৰণসমূহ/গণনা.java
	sh 미리번역.sh --target linux --entry গণনা.সঞ্চালন -o $@ উদাহৰণসমূহ/গণনা.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
