# MUST
inherit core-image

# # to add gui
# IMAGE_FEATURES:append = " weston"


# Use systemd as the init manager instead of SysVinit
DISTRO_FEATURES:append = " systemd usrmerge"

# License acceptance required for the closed source Broadcom firmware
LICENSE_FLAGS_ACCEPTED:append = "synaptics-killswitch"


# MUST
# add recipes [packages] to the image
# IMAGE_INSTALL:append = " calculator bash python tcpdump"

# to enabel "systemD" as an init process in stead of the default "systemV"
DISTRO_FEATURES:append = " systemd"

# # GOOD TO BE ADDED
# # others
# IMAGE_ROOTFS_SIZE = "10000"
# IMAGE_FSTYPE = " tar xz"