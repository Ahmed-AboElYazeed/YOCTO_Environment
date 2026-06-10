# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# Unable to find any files that looked like license statements. Check the accompanying
# documentation and source headers and set LICENSE and LIC_FILES_CHKSUM accordingly.
#
# NOTE: LICENSE is being set to "CLOSED" to allow you to at least start building - if
# this is not accurate with respect to the licensing of the software being built (it
# will not be in most cases) you must specify the correct value before using this
# recipe for anything other than initial testing/development!
LICENSE = "CLOSED"
LIC_FILES_CHKSUM = ""

S = "${WORKDIR}"

# CREATE an alias for the mathLib
PROVIDES = "Aboelyazeed"

# No information for SRC_URI yet (only an external source tree was specified)
SRC_URI = "file://mathlib.c"
SRC_URI:append = " file://mathlib.h"

# NOTE: no Makefile found, unable to determine what needs to be done

do_configure () {
	# Specify any needed configure commands here
	:
}

do_compile () {
	# Specify compilation commands here
	${CC} ${CFLAGS} -c ${S}/mathlib.c -o ${S}mathlib.o
    ${AR} rcs ${S}/libmath.a ${S}/mathlib.o
}

do_install () {
	# Specify install commands here
	install -d ${D}${libdir}
	install -d ${D}${includedir}
	install -m 0644 ${S}/mathlib.h ${D}${includedir}/
	install -m 0644 ${S}/libmath.a ${D}${libdir}/
}

FILES:${PN}-dev = "${includedir}/* ${libdir}/*"

