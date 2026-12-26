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
- Anything experimental is marked with an opt-in annotation (`@RequiresOptIn`).

## Example apps

- `example/` shows usage only. Do not put library logic there.

## Files

- End every file on its last line, with no trailing newline.
- Markdown files are named in uppercase (`README.md`) and wrapped at 100 columns, except tables
  and long links.
- YAML is indented four spaces per level. A list item that holds keys starts with `-` and three
  spaces, so its keys line up (`-   name: "Build"`); a plain value has one space (`- "Android"`).
  Inline lists have inner spaces (`[ main ]`).
- In YAML, put double quotes only around text people read (`name`, `label`, `description`, form
  options and messages) and values YAML would misread without them (`"*"`, `"1.10"`). Everything
  else has no quotes (`uses`, `run`, `runs-on`, `branches`, `id`, `type`).
- In every YAML file, one blank line comes before each top-level section that opens a block (`on:`,
  `jobs:`, `body:`, `updates:`), before `steps:`, and between list items that hold keys (steps, form
  fields, Dependabot entries). Short lists of plain values stay together.
- Every workflow step has a `name`.