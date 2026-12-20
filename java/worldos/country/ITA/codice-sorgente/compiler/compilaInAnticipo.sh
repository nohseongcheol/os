#!/bin/sh
set -eu
compiler_root=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
exec java -XX:-UsePerfData "-Djkoros.compiler.resources=$compiler_root/StrumentiJava" "$compiler_root/StrumentiJava/CompilatoreAnticipato.java" "$@"
