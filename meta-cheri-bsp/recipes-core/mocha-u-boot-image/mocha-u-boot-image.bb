inherit image

COMPATIBLE_MACHINE = "mochacva6cheri"

SUMMARY       = "Image with opensbi and u-boot only for testing."
DESCRIPTION   = "Image with opensbi and u-boot only for testing."
LICENSE       = "MIT"
SECTION       = "firmware"

PACKAGE_ARCH  = "${MACHINE_ARCH}"

IMAGE_INSTALL   = ""
IMAGE_LINGUAS   = ""
PACKAGE_INSTALL = ""

IMAGE_FEATURES = ""

KERNELDEPMODDEPEND   = ""
KERNEL_DEPLOY_DEPEND = ""

EXTRA_IMAGEDEPENDS = ""

IMAGE_FSTYPES = "wic"

WKS_FILE_DEPENDS = ""

do_image_wic[depends] += "opensbi:do_deploy virtual/bootloader:do_deploy"
