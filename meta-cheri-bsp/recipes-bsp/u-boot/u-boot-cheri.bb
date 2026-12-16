require recipes-bsp/u-boot/u-boot-common.inc
require recipes-bsp/u-boot/u-boot.inc

FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"

SUMMARY = "Cheri U-Boot recipe"

UBOOT_VERSION = "2026.10"

LIC_FILES_CHKSUM = "file://Licenses/README;md5=2ca5f2c35c8cc335f0a19756634782f1"

EXTRA_OEMAKE:remove = 'CC="${TARGET_PREFIX}gcc ${TOOLCHAIN_OPTIONS} ${DEBUG_PREFIX_MAP}"'
EXTRA_OEMAKE:append = " CC='${CC}' LD='${LD}'"

SRCREV = "067d43784ced4768825fd5b40e2ea98a11608341"
PV = "${UBOOT_VERSION}+git${SRCPV}"
ERROR_QA:remove = "version-going-backwards"

SRC_URI = " \
    git://${META_CHERI_U_BOOT_REPO};protocol=${META_CHERI_U_BOOT_PROTOCOL};branch=${META_CHERI_U_BOOT_BRANCH} \
"

SRC_URI:append:cva6cheri = " \
    file://cva6.cfg \
"

SRC_URI:append:mochacva6cheri = " \
    file://mocha.cfg \
"

COMPATIBLE_MACHINE = "^(qemu.*cheri|cva6cheri|mochacva6cheri)$"
