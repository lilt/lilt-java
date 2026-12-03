#!/usr/bin/env bash
# Check that a downloaded file is a real OpenAPI document: valid YAML with an
# "openapi" key and at least MIN_PATHS paths (default 40). An HTML error page
# or an empty file fails here instead of silently producing an empty SDK.
#
# Usage: scripts/validate-spec.sh <spec-file>
set -euo pipefail

YQ_IMAGE="${YQ_IMAGE:-mikefarah/yq:4.44.3}"
MIN_PATHS="${MIN_PATHS:-40}"
spec="${1:?usage: $0 <spec-file>}"
[ -s "$spec" ] || { echo "spec is missing or empty: $spec" >&2; exit 1; }
dir="$(cd "$(dirname "$spec")" && pwd)"
name="$(basename "$spec")"
yq() { docker run --rm -v "$dir:/work:ro" -w /work "$YQ_IMAGE" "$@"; }

openapi="$(yq '.openapi // ""' "$name" 2>/dev/null)" || { echo "not valid YAML: $spec" >&2; exit 1; }
if [ -z "$openapi" ] || [ "$openapi" = "null" ]; then
  echo "no top-level 'openapi' key in $spec (is it an HTML page?)" >&2
  exit 1
fi
paths="$(yq '.paths | length' "$name" 2>/dev/null || echo 0)"
if ! [[ "$paths" =~ ^[0-9]+$ ]] || [ "$paths" -lt "$MIN_PATHS" ]; then
  echo "only ${paths} paths in $spec, expected at least $MIN_PATHS" >&2
  exit 1
fi
echo "spec ok: openapi $openapi, $paths paths"
