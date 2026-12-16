# Codasip

RISCV_MARCH_ZEXTS:append = "${@bb.utils.contains('TUNE_FEATURES', 'codasip-lux', \
    '_zicbom_zicbop_zicboz_zicntr_zicsr_zifencei_zfhmin_zca_zcb_zcd_zba_zbb_zbkc_zbs', '', d)}"
