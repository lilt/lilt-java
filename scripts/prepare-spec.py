#!/usr/bin/env python3
"""Rewrite spec constructs that OpenAPI Generator 5.0.1 (java, okhttp-gson) cannot turn
into compiling code. The snapshot in spec/ is never modified; regenerate.sh feeds the
output of this script to the generator.

Usage: prepare-spec.py <in.yaml> <out.yaml>

Rules, applied to every schema that has an inline-only (no $ref) anyOf or oneOf:
  - all members are objects: merge them into one object whose properties are the union
    (nothing required: any one member's fields may be sent). This is the shape the
    generator produced for such bodies before (for example the webhook update body).
  - mixed members (for example integer or array of integers): drop the union and keep
    the description, which generates a free-form Object that accepts either.
Without this, the generator emits references to classes it never creates
(AnyOfobjectobjectobject, OneOfintegerarray, UNKNOWN_BASE_TYPE) and the build fails.
"""
import sys

import yaml


def is_inline(members):
    return all(isinstance(m, dict) and "$ref" not in m for m in members)


def rewrite(node, path, changes):
    if isinstance(node, dict):
        for key in ("anyOf", "oneOf"):
            members = node.get(key)
            if isinstance(members, list) and members and is_inline(members):
                if all(m.get("type") == "object" or "properties" in m for m in members):
                    props = dict(node.get("properties", {}))
                    for m in members:
                        props.update(m.get("properties", {}))
                    node.pop(key)
                    node["type"] = "object"
                    node["properties"] = props
                    changes.append(f"{path}: {key} of objects merged into one object")
                else:
                    node.pop(key)
                    changes.append(f"{path}: {key} of mixed types replaced by a free-form value")
        for k, v in list(node.items()):
            rewrite(v, f"{path}/{k}", changes)
    elif isinstance(node, list):
        for i, v in enumerate(node):
            rewrite(v, f"{path}/{i}", changes)


def main():
    src, dst = sys.argv[1], sys.argv[2]
    with open(src) as f:
        spec = yaml.safe_load(f)
    changes = []
    rewrite(spec, "", changes)
    with open(dst, "w") as f:
        yaml.safe_dump(spec, f, sort_keys=False, allow_unicode=True, width=1000)
    for c in changes:
        print("prepare-spec:", c, file=sys.stderr)


if __name__ == "__main__":
    main()
