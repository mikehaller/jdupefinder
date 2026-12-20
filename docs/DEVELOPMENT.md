# Development Guide

## Prerequisites

- **JDK 17** or newer (the project targets `--release 17`)
- **Apache Maven 3.6+**

## Build

```sh
mvn package
```

`mvn verify` (what CI runs) additionally executes Checkstyle lint checks.
Checkstyle runs early in the lifecycle (`validate` phase), so lint errors
fail the build before compilation is attempted.

## Run

The Swing UI entry point is `de.haller.tools.jdupefinder.ui.main.UI`:

```sh
mvn exec:java
```

The main class is preconfigured in the `exec-maven-plugin` section of the
`pom.xml`, so no extra flags are required.

## Lint

```sh
mvn checkstyle:check
```

The ruleset lives in [`tools/checkstyle.xml`](../tools/checkstyle.xml). It
covers imports, naming conventions, common bug patterns (e.g. `==` on
strings, missing `equals`/`hashCode` pairs), tabs, and line length (140).
The codebase uses Allman brace style; brace-placement checks are
deliberately not enabled.

## Pre-commit hook

A pre-commit hook that runs Checkstyle and compiles the project lives in
[`.githooks/pre-commit`](../.githooks/pre-commit). Enable it once per
clone:

```sh
git config core.hooksPath .githooks
```

The hook is a no-op (with a warning) if Maven is not on `PATH`.

## Tests

There are currently **no automated tests** (`src/test` does not exist).
The project is a historical archive; contributions that add tests are
welcome. JUnit 5 and Maven Surefire are not yet configured — if you add
tests, add both to `pom.xml` first.

## CI

GitHub Actions (`.github/workflows/build.yml`) runs `mvn verify` on every
push and pull request targeting `main`, using Temurin JDK 17.