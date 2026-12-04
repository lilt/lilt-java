#!/usr/bin/env bash
# Print the next version for a spec change.
#
# Usage: scripts/next-version.sh <old-spec> <new-spec> <current-version> [auto|patch|minor|major]
#
# In "auto" mode: breaking changes reported by `oasdiff breaking` mean a major
# bump; any other API change reported by `oasdiff changelog` means minor;
# otherwise patch. The version keeps the "v" prefix if the current version has one.
# The next version goes to stdout; the reason goes to stderr.
set -euo pipefail

OASDIFF_IMAGE="${OASDIFF_IMAGE:-tufin/oasdiff:v1.41.0}"

if [ $# -lt 3 ] || [ $# -gt 4 ]; then
  echo "usage: $0 <old-spec> <new-spec> <current-version> [auto|patch|minor|major]" >&2
  exit 2
fi
old="$1"; new="$2"; current="$3"; bump="${4:-auto}"

if [[ ! "$current" =~ ^(v?)([0-9]+)\.([0-9]+)\.([0-9]+)$ ]]; then
  echo "current version must look like 1.2.3 or v1.2.3, got: $current" >&2
  exit 2
fi
prefix="${BASH_REMATCH[1]}"; major="${BASH_REMATCH[2]}"; minor="${BASH_REMATCH[3]}"; patch="${BASH_REMATCH[4]}"

case "$bump" in auto|patch|minor|major) ;; *) echo "bump must be auto, patch, minor or major, got: $bump" >&2; exit 2;; esac

if [ "$bump" = "auto" ]; then
  for f in "$old" "$new"; do [ -f "$f" ] || { echo "spec not found: $f" >&2; exit 2; }; done
  old_abs="$(cd "$(dirname "$old")" && pwd)/$(basename "$old")"
  new_abs="$(cd "$(dirname "$new")" && pwd)/$(basename "$new")"
  oasdiff() {
    docker run --rm -v "$old_abs:/specs/old.yaml:ro" -v "$new_abs:/specs/new.yaml:ro" "$OASDIFF_IMAGE" "$@"
  }
  # json output is "[]" when there is nothing to report; each entry has one "level" key.
  breaking="$(oasdiff breaking -f json /specs/old.yaml /specs/new.yaml | { grep -o '"level"' || true; } | wc -l | tr -d ' ')"
  changes="$(oasdiff changelog -f json /specs/old.yaml /specs/new.yaml | { grep -o '"level"' || true; } | wc -l | tr -d ' ')"
  if [ "$breaking" -gt 0 ]; then
    bump=major; why="$breaking breaking change(s) per oasdiff breaking"
  elif [ "$changes" -gt 0 ]; then
    bump=minor; why="$changes API change(s) per oasdiff changelog, none breaking"
  else
    bump=patch; why="no API changes per oasdiff changelog (text-only differences)"
  fi
else
  why="requested explicitly"
fi

case "$bump" in
  major) major=$((major + 1)); minor=0; patch=0 ;;
  minor) minor=$((minor + 1)); patch=0 ;;
  patch) patch=$((patch + 1)) ;;
esac

echo "bump: $bump ($why)" >&2
echo "${prefix}${major}.${minor}.${patch}"
