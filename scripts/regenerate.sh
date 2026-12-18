#!/usr/bin/env bash
# Regenerate the client in place from an OpenAPI spec.
#
# Usage: scripts/regenerate.sh <spec-file> <new-version>
#   <new-version> is the Maven version, without the "v" prefix since 4.0.0 (for example 4.1.0).
#
# Uses the generator version in .openapi-generator/VERSION, through the pinned
# Docker image, with the options in openapi-generator-config.yaml. Hand-
# maintained files are listed in .openapi-generator-ignore (see AGENTS.md).
set -euo pipefail

if [ $# -ne 2 ]; then
  echo "usage: $0 <spec-file> <new-version>" >&2
  exit 2
fi

root="$(cd "$(dirname "$0")/.." && pwd)"
cd "$root"

spec="$1"
# Since 4.0.0 the Maven version has no "v" prefix; drop one passed out of habit.
version="${2#v}"
if [[ ! "$version" =~ ^[0-9]+\.[0-9]+\.[0-9]+$ ]]; then
  echo "version must look like 1.2.3, got: $version" >&2
  exit 2
fi
[ -f "$spec" ] || { echo "spec not found: $spec" >&2; exit 2; }

generator_version="$(tr -d '[:space:]' < .openapi-generator/VERSION)"
image="openapitools/openapi-generator-cli:v${generator_version}"

# The generator always reads the snapshot at spec/openapi-bundled.yaml.
src_abs="$(cd "$(dirname "$spec")" && pwd)/$(basename "$spec")"
if [ "$src_abs" != "$root/spec/openapi-bundled.yaml" ]; then
  mkdir -p spec
  cp "$spec" spec/openapi-bundled.yaml
fi

# Rewrite the few spec constructs generator 5.0.1 cannot handle (see
# scripts/prepare-spec.py). The generator reads the prepared copy, not the snapshot.
prepared="spec/.prepared-openapi.yaml"
config="$(mktemp "${TMPDIR:-/tmp}/lilt-java-gen.XXXXXX")"
trap 'rm -f "$config" "$root/$prepared"' EXIT
scripts/prepare-spec.sh spec/openapi-bundled.yaml "$prepared"

{
  sed "s#^inputSpec: .*#inputSpec: /local/${prepared}#" openapi-generator-config.yaml
  echo "  artifactVersion: ${version}"
} > "$config"

docker run --rm \
  --user "$(id -u):$(id -g)" \
  -v "$root:/local" \
  -v "$config:/gen/config.yaml:ro" \
  "$image" generate -c /gen/config.yaml

# pom.xml is hand-maintained (signing and publishing plugins) and is in
# .openapi-generator-ignore. Only its project version is bumped here.
perl -0pi -e "s{(<artifactId>lilt-java</artifactId>\\s*<version>)[^<]+(</version>)}{\${1}${version}\${2}}" pom.xml
