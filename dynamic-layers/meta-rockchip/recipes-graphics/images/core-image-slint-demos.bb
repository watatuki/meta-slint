SUMMARY = "A minimal image with the Slint demos, running on the Raspberry Pi via KMS/DRM"

LICENSE = "MIT"

inherit core-image

# The launcher is the boot entry point: it autostarts (slint-launcher.service),
# presents a menu, and launches the demos / remote viewer. It RDEPENDS slint-demos
# and slint-viewer, so installing it pulls them in as the launchable binaries.
CORE_IMAGE_BASE_INSTALL += " \
    slint-launcher slint-viewer \
    liberation-fonts \
"
#    libegl-mesa libgallium libgbm libgles2-mesa libgles1-mesa mesa-megadriver mesa-vulkan-drivers

# Networking: this image runs systemd (see INIT_MANAGER in the build script), so
# bring the network up with systemd-networkd. systemd-conf ships the default
# wired.network (DHCP on en*/eth*), and avahi provides zeroconf/mDNS so the board
# is reachable as <hostname>.local and can resolve other .local hosts.
CORE_IMAGE_BASE_INSTALL += " \
    systemd-conf \
    avahi-daemon \
    avahi-utils \
    libnss-mdns \
"
