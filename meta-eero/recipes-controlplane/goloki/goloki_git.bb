SUMMARY = "goloki"
HOMEPAGE = "eero.com"
LICENSE = "CLOSED"

GO_IMPORT = "github.com/eero-inc/${BPN}"
EERO_SRCBRANCH ?= "CONN-test"
SRC_URI = "gitsm://git@${GO_IMPORT}.git;protocol=ssh;depth=1;destsuffix=git/src/${GO_IMPORT};branch=${EERO_SRCBRANCH}"
