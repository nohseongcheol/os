MICROPYTHON_DIR ?= ../build/micropython-1.24.1
BUILD = ../build/python
CLEAN_EXTRA += ../build/user/python.elf
# Cleaning must also work before MicroPython has been extracted.
ifeq ($(strip $(MAKECMDGOALS)),clean)
.PHONY: clean
clean:
	rm -rf -- "$(BUILD)" $(CLEAN_EXTRA)
else
include $(MICROPYTHON_DIR)/py/mkenv.mk
QSTR_DEFS = qstrdefsport.h
MICROPY_ROM_TEXT_COMPRESSION = 0
include $(TOP)/py/py.mk
CC = clang
LD = aarch64-linux-gnu-ld
NEWLIB_INCLUDE ?= /usr/include/newlib
INC = -I. -I$(TOP) -I$(BUILD) -I../فضاء_المستخدم -I../../../posix-kor/arm64-native/تصريحات -isystem $(NEWLIB_INCLUDE)
CFLAGS = --target=aarch64-none-elf -mcpu=cortex-a72 -mgeneral-regs-only -std=gnu11 -Os -g \
    -ffreestanding -fno-builtin -fno-stack-protector -fno-pic -fno-unwind-tables \
    -fno-asynchronous-unwind-tables -ffunction-sections -fdata-sections -DNDEBUG $(INC)
SRC_C = تشغيل.c وحدة_النظام.c shared/libc/string0.c shared/libc/printf.c shared/runtime/gchelper_native.c extmod/modhashlib.c extmod/modjson.c
SRC_QSTR += تشغيل.c وحدة_النظام.c extmod/modhashlib.c extmod/modjson.c
OBJ = $(PY_CORE_O) $(addprefix $(BUILD)/,$(SRC_C:.c=.o)) $(BUILD)/مسجلات_جامع_الذاكرة.o
all: ../build/user/python.elf
../build/user/python.elf: $(OBJ) ../build/user/start.o ../فضاء_المستخدم/تخطيط_الربط.ld
	$(ECHO) "LINK $@"
	$(Q)$(LD) -T ../فضاء_المستخدم/تخطيط_الربط.ld -z max-page-size=4096 --gc-sections -o $@ ../build/user/start.o $(OBJ)
include $(TOP)/py/mkrules.mk
endif
