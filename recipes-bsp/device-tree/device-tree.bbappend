FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

# uScope nodes for the Linux device tree only. The baremetal multiconfigs
# (cortexa53-fsbl, cortexa53-0-baremetal) are aarch64 too, but their device
# trees have none of the Linux nodes the dtsi files refer to (rproc0, /domains,
# the OpenAMP/libmetal regions): select on TARGET_OS (linux vs elf) instead.
SRC_URI:append:linux = " file://uscope_module_zynqmp.dtsi file://uscope_r5_0.dtsi file://uscope_r5_1.dtsi"
EXTRA_DT_INCLUDE_FILES:append:linux = " uscope_module_zynqmp.dtsi uscope_r5_0.dtsi uscope_r5_1.dtsi"
