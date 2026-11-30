SUMMARY = "Write the system time into the RTC once NTP has synchronised"
DESCRIPTION = "The board has no RTC battery: after a cold boot the RTC holds a \
meaningless time. This writes the NTP-synchronised system time into it as soon \
as NTP has synchronised, so the RTC (which the R5 firmware reads) is right."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://rtc-sync.service"

S = "${WORKDIR}"

inherit systemd

SYSTEMD_SERVICE:${PN} = "rtc-sync.service"
SYSTEMD_AUTO_ENABLE = "enable"

do_install() {
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/rtc-sync.service ${D}${systemd_system_unitdir}/rtc-sync.service
}

FILES:${PN} += "${systemd_system_unitdir}/rtc-sync.service"
