FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"

COMPATIBLE_MACHINE = "^(qemu.*cheri|cva6cheri|mochacva6cheri)$"

DEPENDS += "dtc-native"

ERROR_QA:remove = "version-going-backwards"
SRCREV = "5b98077941bba097db75ba5e316d422e315ad244"

SRC_URI = " \
    git://${META_CHERI_OPENSBI_REPO};protocol=${META_CHERI_OPENSBI_PROTOCOL};branch=${META_CHERI_OPENSBI_BRANCH} \
"

SRC_URI:append:mochacva6cheri = " file://mocha-uboot.dts"

PV = "1.7+git${SRCPV}"

RISCV_VARS = " \
PLATFORM_RISCV_ISA=rv64ymac_zyhybrid_zylg_zicsr_zifencei \
PLATFORM_RISCV_ABI=l64pc128d \
"

EXTRA_OEMAKE:append = " ${RISCV_VARS}"
EXTRA_OEMAKE:append = " CC_SUPPORT_VECTOR=n"

EXTRA_OEMAKE:append:qemuriscv64cheri = " FW_TEXT_START=0x80000000"

EXTRA_OEMAKE:append:mochacva6cheri = " FW_FDT_PATH=${MOCHA_DTB}"

MOCHA_DTB = "${WORKDIR}/mocha-uboot.dtb"

do_compile:prepend:mochacva6cheri() {
    dtc -I dts -O dtb -o ${MOCHA_DTB} ${WORKDIR}/mocha-uboot.dts
}

do_deploy:append:mochacva6cheri() {
    install -m 0644 ${MOCHA_DTB} ${DEPLOYDIR}/mocha-uboot.dtb
}

