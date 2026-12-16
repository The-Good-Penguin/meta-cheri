# RISC-V Architecture with CHERI extension definition

RISCV_MARCH_BASE = "rv64imafdc"

RISCV_MARCH_ZEXTS = ""
RISCV_MARCH_ZEXTS:append = "${@bb.utils.contains('TUNE_FEATURES', 'riscv64cheri', \
    '_zyhybrid_zylg', '', d)}"

RISCV_MARCH = "${RISCV_MARCH_BASE}${@''.join(d.getVar('RISCV_MARCH_ZEXTS'))}"

RISCV_MABI = "${@bb.utils.contains('TUNE_FEATURES', 'riscv64cheri', 'l64pc128d', 'lp64d', d)}"

TUNE_CCARGS:append = "${@bb.utils.contains_any('TUNE_FEATURES', 'codasip-lux riscv64cheri', \
    ' -march=${RISCV_MARCH} -mabi=${RISCV_MABI}', '', d)}"
