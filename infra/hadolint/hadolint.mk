# The hadolint image pinned in the Dockerfile next to this file, which Dependabot bumps.
# `override` and the git root, not MAKEFILE_LIST: the sandbox Makefile exports every variable and
# runs its children with `make -e`, where the environment wins.
override HADOLINT_DOCKERFILE := $(shell git rev-parse --show-toplevel)/infra/hadolint/Dockerfile
override HADOLINT_IMAGE := $(shell sed -n 's/^FROM \([^ ]*\) AS hadolint$$/\1/p' '$(HADOLINT_DOCKERFILE)')
ifeq ($(HADOLINT_IMAGE),)
$(error No `FROM <image> AS hadolint` in '$(HADOLINT_DOCKERFILE)')
endif
