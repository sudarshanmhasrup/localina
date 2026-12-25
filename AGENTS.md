# AGENTS.md

Localina is a Kotlin Multiplatform library that changes the locale of a Compose Multiplatform app
in real time. The library is in `library/` (targets: Android, iOS, Desktop, Web). The apps in
`example/` only show how to use it. Branching, commits, pull requests and releases are in
[CONTRIBUTING.md](CONTRIBUTING.md); style rules are in
[CODING-GUIDELINES.md](CODING-GUIDELINES.md).

## Check your work

Run what CI runs before saying a change is done. Build output goes to `.build/`, not `build/`.

```sh
./gradlew build --continue
./gradlew :library:checkKotlinAbi
```

## Rules

- The public API is recorded in `library/api/`. If you change it on purpose, run
  `./gradlew :library:updateKotlinAbi` and commit the result. Say so under Breaking Changes in
  the pull request.
- No new dependency, Gradle plugin or GitHub Action without asking first.
- Never touch `.github/workflows/publish.yml`, signing or publishing settings in
  `library/build.gradle.kts` without asking.
- Never re-publish a version that is already out.
- Keep `README.md` and the version in `gradle/libs.versions.toml` in step.

## When a test fails

Fix the code, not the test. If a test looks wrong, stop and say so instead of changing, skipping
or deleting it.

## Git

- Branch off the latest `origin/main` as `type/short-name`. One change per branch.
- Commit messages are `type: message`, lowercase, imperative, signed off (`git commit -s`). No
  co-author or "generated with" lines.
- Never commit to or force-push `main`. Merges are rebase merges.

## Always for a human to review

Public API changes (`library/api/`), `gradle/libs.versions.toml`, `.github/`, publishing and
signing settings, and any diff that edits or deletes tests.