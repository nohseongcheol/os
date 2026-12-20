PYTHON ?= python3
CC := gcc
AR ?= ar
AS ?= as
LD ?= ld
မူရင်းကုဒ်စာရင်း := $(shell rg --files မူရင်းကုဒ်)
အကောင်အထည်ဖော်မှုအမည်များ := ဖိုင်အဝင်အထွက် ဆက်သွယ်ရေးအဆုံးမှတ် ဘိုက်အက္ခရာစဉ် အသုံးပြုသူအဆင့်ဝင်ပေါက်
အရာဝတ္ထုဖိုင်စာရင်း := $(addprefix build/,$(addsuffix .o,$(အကောင်အထည်ဖော်မှုအမည်များ))) build/လည်ပတ်စနစ်ဆိုင်ရာခေါ်ယူမှုများ.o
အမည်များစမ်းသပ် := ဖိုင်ဒွိစုံကြားခံစံစမ်းသပ် ဒေတာစာစမ်းသပ် စံအဝင်စမ်းသပ် ဖိုင်တည်မြဲမှုစမ်းသပ်
စာရင်းစမ်းသပ် := $(addprefix build/,$(addsuffix .elf,$(အမည်များစမ်းသပ်)))
CFLAGS := -m32 -std=c11 -O2 -ffreestanding -fno-builtin -fno-pie -fno-pic -fno-stack-protector -fno-asynchronous-unwind-tables -fextended-identifiers -nostdinc -Wall -Wextra -Werror -Ibuild/မူရင်းကုဒ်/ခေါင်းစီးဖိုင်
.PHONY: all test test-tools
all: build/libposix-kor.a $(စာရင်းစမ်းသပ်)
build/변환완료: $(မူရင်းကုဒ်စာရင်း) ကိရိယာစု/သင်္ကေတအမည်ပြောင်းလဲမှု.py
	mkdir -p build
	$(PYTHON) ကိရိယာစု/သင်္ကေတအမည်ပြောင်းလဲမှု.py မူရင်းကုဒ် build/မူရင်းကုဒ်
	touch $@
build/%.o: build/변환완료
	$(CC) $(CFLAGS) -c build/မူရင်းကုဒ်/အကောင်အထည်ဖော်မှု/$*.c -o $@
build/လည်ပတ်စနစ်ဆိုင်ရာခေါ်ယူမှုများ.o: စက်/လည်ပတ်စနစ်ဆိုင်ရာခေါ်ယူမှုများ.s
	mkdir -p build
	$(AS) --32 -o $@ $<
build/သုံးစွဲသူပရိုဂရမ်စတင်.o: စက်/သုံးစွဲသူပရိုဂရမ်စတင်.s
	mkdir -p build
	$(AS) --32 -o $@ $<
build/libposix-kor.a: $(အရာဝတ္ထုဖိုင်စာရင်း)
	$(AR) rcs $@ $^
build/%.elf: build/변환완료 build/သုံးစွဲသူပရိုဂရမ်စတင်.o build/libposix-kor.a ../compiler/သုံးစွဲသူချိတ်နေရာချပုံ.ld
	$(CC) $(CFLAGS) -c build/မူရင်းကုဒ်/စမ်းသပ်မှု/$*.c -o build/$*.o
	$(LD) -m elf_i386 -T ../compiler/သုံးစွဲသူချိတ်နေရာချပုံ.ld -o $@ build/သုံးစွဲသူပရိုဂရမ်စတင်.o build/$*.o build/libposix-kor.a
test:
	$(MAKE) -C ../os test-posix
test-tools:
	$(PYTHON) ကိရိယာစု/အသွင်ပြောင်းမှုစမ်းသပ်.py

.PHONY: clean
clean:
	rm -rf -- build
