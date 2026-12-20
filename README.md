# JDupeFinder

[![Build](https://github.com/mikehaller/jdupefinder/actions/workflows/build.yml/badge.svg)](https://github.com/mikehaller/jdupefinder/actions/workflows/build.yml)

A duplicate file finder with **perceptual image hashing** (pHash) and a
**virtual filesystem abstraction layer**. Includes a Swing-based graphical
user interface.

![JDupeFinder main window](docs/screenshot.png)

> **Archive notice:** This project is an archive of experiments from 20+
> years ago. It is not a mature project and is provided as-is for
> historical reference. See the [development guide](docs/DEVELOPMENT.md)
> for build instructions.

## Features

- **Byte-exact duplicate detection** — MD5-based file content comparison
- **Perceptual image hashing** — DCT-based 64-bit fingerprint to find
  visually similar but non-identical images (pHash algorithm by Neal Krawetz
  / HackerFactor.com, ported from Elliot Shepherd's Java implementation)
- **Virtual filesystem layer** — abstracts file access, enabling scanning
  of local filesystems, archives, or remote stores
- **Swing GUI** — project-based workflow with scan configuration, result
  browsing, and filter actions
- JGoodies Forms UI layout and JGoodies Looks theming

## History

Developed in **August 2007** by Mike Haller. The perceptual hash module was
originally a separate project (`image-dup-finder`, December 2011) and has
been merged into JDupeFinder.

In **December 2026**, the project was extended and cleaned up for
publishing using the Qwen4 LLM and the [pi.dev](https://pi.dev) coding
agent: build and lint tooling, documentation, CI, runtime fixes, and
reconstructed UI resource bundles.

## Building

Requires Java 17+ and Maven:

```sh
mvn package
```

## Running

```sh
mvn exec:java
```

Launches the Swing UI (`de.haller.tools.jdupefinder.ui.main.UI`).

## Documentation

- [Development guide](docs/DEVELOPMENT.md) — build, run, lint, tests,
  pre-commit hooks
- [Architecture](docs/ARCHITECTURE.md) — package overview and scan
  pipeline

## License

Apache License 2.0 — see [LICENSE](LICENSE).