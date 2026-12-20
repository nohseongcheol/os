PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/गणना

build/गणना: 미리번역.sh $(wildcard जावासाधन/*) निष्पादनसहायता.s लिनक्स_प्रक्रिया_प्रवेश.s उदाहरण/गणना.java
	sh 미리번역.sh --target linux --entry गणना.चलाएँ -o $@ उदाहरण/गणना.java

test: all
	$(PYTHON) -m unittest discover -s परीक्षण -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
