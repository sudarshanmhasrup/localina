# Coding guidelines

This file holds the style rules for code and files in this repository. It is read by anyone who
writes code here, human or agent, and changes when a rule changes. Branching, commits, pull
requests and releases are in [CONTRIBUTING.md](CONTRIBUTING.md).

## Library code

- Everything is `internal` unless it is meant for users. Public API is small and documented with
  KDoc.
- Shared logic goes in `commonMain`. Use `expect`/`actual` only when a platform really differs.
- A change that is not backward compatible follows the versioning rules in
  [CONTRIBUTING.md](CONTRIBUTING.md#versioning).
- Anything experimental is marked with `ExperimentalLocalinaApi`.

## Example apps

- `example/` shows usage only. Do not put library logic there.

## Files

- End every file on its last line, with no trailing newline.
- Markdown files are named in uppercase (`README.md`) and wrapped at 100 columns, except tables
  and long links.
- YAML is indented four spaces, and every `name:` value is in double quotes.