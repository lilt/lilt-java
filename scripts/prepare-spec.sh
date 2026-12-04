#!/usr/bin/env bash
# Run scripts/prepare-spec.py in a pinned Python container (PyYAML is not assumed
# to be installed on the host).  Usage: scripts/prepare-spec.sh <in.yaml> <out.yaml>
set -euo pipefail
root="$(cd "$(dirname "$0")/.." && pwd)"
in="$(cd "$(dirname "$1")" && pwd)/$(basename "$1")"
out_dir="$(cd "$(dirname "$2")" && pwd)"
out_name="$(basename "$2")"
docker run --rm \
  --user "$(id -u):$(id -g)" \
  -e PYTHONUSERBASE=/tmp/pyuser -e HOME=/tmp \
  -v "$root/scripts:/scripts:ro" \
  -v "$in:/in/spec.yaml:ro" \
  -v "$out_dir:/out" \
  python:3.12-slim \
  sh -c "pip install --quiet --disable-pip-version-check --user pyyaml==6.0.2 && python /scripts/prepare-spec.py /in/spec.yaml /out/$out_name"
