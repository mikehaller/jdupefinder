> **Archive notice:** This project is an archive of experiments from 20+ years
> ago. It is not a mature project, is not maintained, and is provided as-is
> for historical reference.
>
> **Legal notice:** This project is **not legally cleared for open-sourcing**.
> Any license file in this repository is historical and does not grant rights
> of reuse.

# JDupeFinder

A duplicate file finder with **perceptual image hashing** (pHash) and a
**virtual filesystem abstraction layer**. Includes a Swing-based graphical
user interface.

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

## Building

Requires Java 17+ and Maven:

```sh
mvn package
```

## Running

```sh
mvn exec:java -Dexec.mainClass="de.haller.tools.jdupefinder.ui.main.JDupeFinder"
```

## License

Apache License 2.0 — see [LICENSE](LICENSE).
