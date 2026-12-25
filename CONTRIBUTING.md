# Contributing

This file is the rulebook for working on this library. It explains how branches are named and
merged, how commits and pull requests are written, how versions are numbered and released, and how
issues are reported. Read it before your first contribution; following it keeps the history clean
and reviews quick.

## Branching Strategy

### One long-lived branch

- `main` is the only long-lived branch. It is always in a releasable state.
- There is no `dev` branch: a library has no DEV or PROD server to deploy to. A release is a tag on
  `main` (for example `v1.2.0`), published from a GitHub release.
- `main` keeps a linear history: no merge commits.
- Never commit directly to `main`. It changes only through pull requests.

### Working branches

Name every working branch `type/branch-name`:

- `type` is one of the values below.
- `branch-name` is short, lowercase and kebab-case, and describes the change, not the author or an
  issue number alone.

| Type       | Use for                                                     |
|------------|-------------------------------------------------------------|
| `feature`  | A new feature or new public API                             |
| `fix`      | A bug fix                                                   |
| `refactor` | A change that neither adds a feature nor fixes a bug        |
| `perf`     | A change that makes the library faster or lighter           |
| `revert`   | Undoing an earlier change                                   |
| `build`    | Changes to the build: Gradle, dependencies, versions        |
| `ci`       | CI configuration, including the publish workflow            |
| `docs`     | Documentation only, including the README and samples        |
| `test`     | Adding or fixing tests                                      |
| `release`  | Bumping the version and changelog for a release             |
| `chore`    | Anything else that does not touch library behaviour         |

Examples: `feature/plural-strings`, `fix/locale-fallback`, `release/v1.2.0`.

### Workflow

1. Branch off the latest `main`.
2. Keep the branch focused on one change and short-lived.
3. Write commit messages as `type: message`, using the same types as branches, in lowercase and the
   imperative (for example `fix: fall back to the default locale`).
4. Sign off every commit with `git commit -s` (see [License and sign-off](#license-and-sign-off)).
5. Open a pull request into `main`. A contributor's pull request needs a maintainer's approval
   before it is merged.
6. Merge with GitHub's **Rebase and Merge**, so `main` stays linear.
7. Delete the branch after it is merged.
8. If the pull request conflicts with `main`, rebase your branch on `main`, resolve the conflicts
   and force-push your own branch with `--force-with-lease`.

### Releases

Only a maintainer releases:

1. Open a `release/vX.Y.Z` pull request that bumps the version and adds the release to
   [CHANGELOG.md](CHANGELOG.md). Merge it once CI passes.
2. Tag the merged commit on `main` with `vX.Y.Z` and push the tag.
3. Create a GitHub release from the tag, with the changelog entry as its notes.
4. The release starts the publish workflow, which publishes to Maven Central.

An urgent fix is a normal `fix/...` pull request into `main`, followed by a patch release.

### Contributing from a fork

Fork the repository, then follow the same steps in your fork: branch off `main` and open the pull
request against `main`.

## Pull Requests

- One change per pull request.
- The title is plain sentence case in the imperative, at most 70 characters, with no type prefix
  and no full stop (for example `Add plural string support`).
- The description follows the [pull request template](.github/PULL_REQUEST_TEMPLATE.md).
- A change to the public API says so under **Breaking Changes**, or states that it is not breaking.
- The public API is recorded in `.api` files, and CI fails if the code no longer matches them. When
  you change the public API on purpose, run `./gradlew updateKotlinAbi` and commit the updated
  `.api` files in the same pull request.
- CI must pass before merging.
- A contributor's pull request needs a maintainer's approval. A maintainer may merge their own pull
  request once CI passes.

## Versioning

This library uses [Semantic Versioning](https://semver.org) as `vMAJOR.MINOR.PATCH`, with one
version for every platform (Android, iOS, Desktop, Web). The version describes what changed in the
public API.

| Change                                   | Bump  | Example             |
|------------------------------------------|-------|---------------------|
| Breaking change to the public API        | MAJOR | `v1.4.2` → `v2.0.0` |
| New feature, backward compatible         | MINOR | `v1.4.2` → `v1.5.0` |
| Bug fix, backward compatible             | PATCH | `v1.4.2` → `v1.4.3` |

- Pre-releases add a suffix: `-alpha01`, `-beta01`, `-rc01` (for example `v1.0.0-beta05`).
  Breaking changes are allowed between pre-releases.
- Never re-publish a version that is already out. Fix it with a new version.
- Every release has an entry in [CHANGELOG.md](CHANGELOG.md), newest first.

## Issues

- Search existing issues before opening a new one.
- Use the **Bug report** template (platform, version, steps to reproduce, expected and actual
  result) or the **Feature request** template (the problem, the proposed solution).
- Questions and ideas go to GitHub Discussions, not issues.
- Every issue gets a type label (the branch types above) and a platform label (`android`, `ios`,
  `desktop`, `web`).

## Security

Never report a vulnerability in a public issue. Follow [SECURITY.md](SECURITY.md) to report it
privately.

## License and Sign-off

This library is licensed under [Apache License 2.0](LICENSE). By contributing, you agree that your
contribution is licensed under the same license.

Every commit must be signed off under the
[Developer Certificate of Origin](https://developercertificate.org), which states that you wrote
the change or have the right to submit it. Sign off with `git commit -s`. A pull request with
unsigned commits cannot be merged.

## Code of Conduct

Everyone taking part in this project follows the [Code of Conduct](CODE_OF_CONDUCT.md).