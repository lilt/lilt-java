# AGENTS.md

This client is generated from LILT's public OpenAPI spec with OpenAPI Generator
(`java`, library `okhttp-gson`, version in `.openapi-generator/VERSION`). Do not
hand-edit generated files. API changes come from the spec through the
`Regenerate SDK` workflow (`.github/workflows/regenerate.yml`), which opens a PR
from the `openapi-bindings` branch. A human reviews and merges it.

## What is generated and what is not

Generated (overwritten on every regeneration): `src/main/java/com/lilt/client/api/**`,
`.../model/**`, the other classes under `src/main/java/com/lilt/client/`, `docs/**`,
`api/openapi.yaml`, `README.md`, `.openapi-generator/FILES`.

Hand-maintained (regeneration must not change them):

| File | Why | Mechanism |
| --- | --- | --- |
| `pom.xml` | Signing (`maven-gpg-plugin`, `bc` signer), `central-publishing-maven-plugin`, `license-maven-plugin`, surefire settings and the `live` profile. | Listed in `.openapi-generator-ignore`. `scripts/regenerate.sh` only bumps its `<version>`. |
| `src/test/**`, `src/test-resources/**` | Hand-written tests. | `src/test/**` in `.openapi-generator-ignore`. |
| `src/license/**` | License header config. | Not produced by the generator. |
| `spec/openapi-bundled.yaml` | Snapshot of the public spec, read by contract tests and compared by the workflow. | Replaced by `regenerate.yml`. |
| `openapi-generator-config.yaml`, `templates/**`, `scripts/**` | The pipeline itself. | Not produced by the generator. |
| `.github/**` | CI. | Not produced by the generator. |

Behaviour kept through template overrides in `templates/` (so it survives
regeneration instead of being hand-edited into generated files):

- The legacy `ApiKeyAuth` entry. The spec declares only `BasicAuth`, but customers
  still call `ApiKeyAuth.setApiKey(...)`. `templates/libraries/okhttp-gson/ApiClient.mustache`
  registers `ApiKeyAuth("basic", "Authorization")`, `templates/auth/ApiKeyAuth.mustache`
  sends it as HTTP Basic (key as username and password), and
  `templates/libraries/okhttp-gson/api.mustache` adds `"ApiKeyAuth"` to every secured
  operation. `src/test/java/com/lilt/client/auth/ApiKeyAuthTest.java` guards it.
- The "use your API key as username and password" wording in the README and docs examples.

- Spec constructs generator 5.0.1 cannot compile (`anyOf` or `oneOf` with inline members) are
  rewritten by `scripts/prepare-spec.py` before generation. The snapshot is not modified.

Regeneration never deletes files. Classes and models that left the public spec stay in
the tree (still compiling) until someone decides to remove them by hand.

The live suites (`src/test/java/com/lilt/test*`) are hand-written against the generated
API. The default build does not compile them (`-Plive` does), so a regeneration that
changes a signature does not break the offline gate; update them separately.

If a generated file needs a permanent change, change the template (or the spec),
not the output.

## Run it locally

Needs Docker, JDK 11+ and Maven. CI uses JDK 11 (Temurin).

Regenerate (since 4.0.0 the Maven version has no `v` prefix; the git tag keeps it):

    scripts/regenerate.sh spec/openapi-bundled.yaml 4.1.0

Compute the next version from two specs (`auto` reads `oasdiff`: breaking is major,
other API change is minor, otherwise patch):

    scripts/next-version.sh old-spec.yaml spec/openapi-bundled.yaml 4.0.0 auto

Run the offline tests. Contract tests call a Prism mock built from the snapshot, so
start Prism first:

    npx --yes @stoplight/prism-cli@5.14.2 mock spec/openapi-bundled.yaml -p 4010 &
    mvn -B test

Building rewrites about 150 source files (`license-maven-plugin` adds headers). Never
commit that. Clean up with `git checkout -- . && git clean -fd src` (this discards
uncommitted work, so commit yours first). When you check what a regeneration changed,
capture `git diff` before you build.

The live staging suites are behind a profile and are not part of `mvn test`:

    API_HOST=... API_KEY=... mvn -Plive test

## Release

Merging to `master` runs `.github/workflows/publish.yml`. It reads the version from
`pom.xml`; if git tag `v<version>` does not exist, it publishes to Maven Central, then
creates the tag and GitHub release at that commit. If the tag exists, nothing happens.
A regeneration PR bumps the version in `pom.xml`, so merging it releases. To release
without a spec change, bump the version in `pom.xml` by PR.

Never publish by hand (`mvn deploy`) and do not push tags by hand.
