SUMMARY = "Cobalt launcher"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=256a42cf309d3ab8e25f221ae777f5cb"

inherit cmake pkgconfig

SRC_URI = "git://code.rdkcentral.com/r/rdk/components/generic/cobalt-launcher;protocol=https;branch=master"
# Jan 30, 2023
SRCREV = "7e42269ea95d93ec9ce71efa2938b7d51dbb4bbe"

S = "${WORKDIR}/git"

DEPENDS = "jsoncpp rpcserver jansson"

PACKAGECONFIG ??= ""
PACKAGECONFIG_append = " ${@bb.utils.contains('DISTRO_FEATURES', 'cobalt_enable_evergreen_lite', 'evergreenlite', 'libcobalt', d)}"

PACKAGECONFIG[evergreenlite]  = \
    "-DWSRPC_COBALT_EVERGREEN_LITE=ON, \
     -DWSRPC_COBALT_EVERGREEN_LITE=OFF, \
     libloader-app,virtual/cobalt-evergreen"

PACKAGECONFIG[libcobalt]  = "-DWSRPC_COBALT_EVERGREEN_LITE=OFF,,libcobalt"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 cobalt-launcher ${D}${bindir}/
}

FILES_${PN} = "${bindir}/*"
