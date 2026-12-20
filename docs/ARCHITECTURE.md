# Architecture

JDupeFinder is organized into two top-level packages:

```
de.haller.tools.vfs           virtual filesystem abstraction
de.haller.tools.jdupefinder   application: engine, persistence, UI
```

## Virtual filesystem layer (`de.haller.tools.vfs`)

A minimal VFS abstraction that decouples file scanning from actual I/O.
Everything the engine reads goes through this API, so alternative
backends (archives, remote stores) can be plugged in without touching
scanner logic.

- `api/` — the contracts:
  - `IPath` — a resource locator (path segments, parent/child relations)
  - `IResource` — a filesystem-like resource with an `InputStream`
  - `IResourceSystem` — factory/lookup root for resources
  - `IResourceMetaData`, `AbstractResourceMetaData` — typed attribute
    access (size, last-modified, read/write/execute flags, hidden)
  - `ResourceAttribute<T>` — typed attribute key
- `impl/fs/` — the only implementation: maps resources onto
  `java.io.File` (`FSResourceSystem`, `FSResource`, `FSResourceMetaData`)

## Application (`de.haller.tools.jdupefinder`)

### Engine (`engine/`)

The scanning pipeline:

- `path/` — `DirectoryScanner` walks a resource tree via the VFS API;
  `IScanFilter` / `NoFilter` / `StackedScanFilter` decide which entries
  enter the scan
- `queue/` — `WorkQueue` schedules per-file scan work
- `model/types/` — checksum strategies behind `IScanChecksum`:
  `ChecksumMD5` (byte-exact duplicates) and `ChecksumCRC32`
- `signature/` — perceptual image signatures:
  `ImagePHash` computes a DCT-based 64-bit fingerprint (pHash algorithm
  by Neal Krawetz / HackerFactor.com, ported from Elliot Shepherd's Java
  implementation). `SignatureFactory` and `ISignatureCalculator` allow
  plugging in further signature types. Hamming distance between hashes
  determines "visually similar".
- `model/` — scan domain model: `ScanProject` (a saved project),
  `ScanGroup` / `ScanDirectory` (scan configuration),
  `EComparisonMode` (exact vs. perceptual)
- `event/` — lightweight engine event dispatch (`IEngineEvent`,
  `EngineEventDispatcher`)
- `integration/` — `AsynchronousEngine` runs scans off the EDT and
  feeds results into the UI model via `DupesModelController`
- `system/` — `IAsynchronousJob` support abstraction

### Persistence (`persistence/`)

XML persistence for projects and application configuration
(`ProjectXMLPersister`, `ConfigurationXMLPersister`), managed by
`config/ApplicationConfigurationManager`.

### UI (`ui/`)

Swing front end built with JGoodies Forms layout and JGoodies Looks
theming:

- `main/` — `UI` (entry point, contains `main()`), `UIInitializer`,
  `UIControlFactory`, `UIListenerController`
- `model/` — `UIModel` bridges engine events to Swing
- `components/`, `dialogs/`, `actions/`, `renderer/`, `resource/` —
  status bar, scan-project panel, preferences dialog, menus/actions
  (new/open/save projects, filter actions), table cell renderers,
  image/icon resources