DEPENDS += "${@bb.utils.contains('DISTRO_FEATURES', 'cobalt_rialto', 'rialto-ocdm', '', d)}"
RDEPENDS_${PN} += "${@bb.utils.contains('DISTRO_FEATURES', 'cobalt_rialto', 'rialto-gstreamer', '', d)}"

FILESEXTRAPATHS_prepend := "${THISDIR}/files:"
SRC_URI += "${@bb.utils.contains('DISTRO_FEATURES', 'cobalt_rialto', 'file://0001-ocdmrialto.patch;patchdir=${WORKDIR}/starboard', '', d)}"
