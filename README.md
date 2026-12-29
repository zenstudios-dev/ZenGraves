# ZenGraves

[![Build](https://github.com/zenstudios-dev/ZenGraves/actions/workflows/build.yml/badge.svg)](https://github.com/zenstudios-dev/ZenGraves/actions/workflows/build.yml) [![License](https://img.shields.io/badge/License-GPL--3.0-blue.svg)](LICENSE) [![Java](https://img.shields.io/badge/Java-21%2B-orange.svg)](https://adoptium.net/)

A persistent, configurable grave-based inventory recovery plugin for **Paper, Purpur, and Folia** Minecraft servers.

> **Status:** Phase 0 — Project Foundation (`0.1.0-SNAPSHOT`). Only the Gradle project scaffold, `ZenLib` runtime verification, and plugin lifecycle shell are implemented. Grave creation, persistence, and recovery systems are planned.

---

## Project Overview

ZenGraves protects player items and optional experience upon death by storing them in persistent, configurable world graves. Every grave lifecycle transition—creation, owner recovery, public looting after protection expiry, expiration, and deletion—will be modeled as explicit, atomic state transitions to prevent item duplication and data loss across disconnects, crashes, and server restarts.

---

## Feature Overview: Implemented vs. Planned

### Implemented (Phase 0 Foundation)

- Gradle 9.9.4 Kotlin DSL project targeting Java 21 bytecode and Paper 1.21 API (`paper-plugin.yml`).
- Required runtime dependency declaration on `ZenLib` (`load: BEFORE`, `required: true`, `join-classpath: true`) with startup API compatibility verification (`ZenGravesPlugin`).
- JUnit 5 test harness, Spotless formatting, `-Xlint:all -Werror`, and GitHub Actions CI workflow.

### Planned Functionality (Not Yet Implemented)

- **Death Capture & Recovery:** Automatic grave creation on player death capturing eligible inventory items and optional experience, safe item serialization across updates, and atomic recovery preventing duplication or item loss.
- **Ownership & Lifecycle States:** Configurable grave ownership, protection duration, optional public looting after protection expires, configurable expiration, and automatic cleanup of empty or expired graves.
- **World Presentation & Tracking:** Configurable grave appearance, coordinate reporting/tracking for owners, configurable world restrictions, and administrative grave inspection/recovery tools.
- **Persistence:** Persistent grave storage surviving player disconnects and server restarts (SQLite default via ZenLib, extensible to remote databases).

---

## Compatibility

### Minecraft & Server Platform Compatibility Matrix

ZenGraves targets **Minecraft 1.21 through 26.4.1** on **Paper, Purpur, and Folia** (wherever published server builds exist). Spigot and CraftBukkit are unsupported.

| Minecraft Version | Required Server Java | Paper | Purpur | Folia | Testing Status |
|---|---|---|---|---|---|
| 1.21 – 26.3 | Java 21 (1.21.x) / Java 25 (26.x) | Intended | Intended | Intended (where Folia builds exist) | Unverified on live servers |
| 26.4 | Java 25 | Experimental (alpha) | Experimental | Unavailable | Unverified on live servers |
| 26.4.1 (Primary Target) | Java 25 | Experimental (`26.4.1.build.93-beta`) | Experimental | Unavailable (latest Folia is `26.3`) | Unverified on live servers |

- `folia-supported: true` is **intentionally omitted** from `paper-plugin.yml` until region-owned grave block/entity operations and cross-region recovery are implemented and verified on live Folia servers.
- Single-JAR builds emit Java 21 bytecode (`--release 21`) compiled against `paper-api:1.21-R0.1-SNAPSHOT`.

### Java Requirements

- **Runtime:** Java 21 (Minecraft 1.21.x) or Java 25 (Minecraft 26.x)
- **Build Toolchain:** JDK 21 (default) or JDK 25 (`-PbuildJava=25`)

---

## Dependencies & Optional Integrations

- **Required Runtime Dependency:** **ZenLib** (`>= 0.1.0`, installed separately in `plugins/`).
- **Planned Optional Integrations (Not Yet Implemented):**
  - Protection plugins (WorldGuard and compatible region/claim plugins to respect grave placement rules)
  - PlaceholderAPI (active grave counts and coordinates)
  - Custom item plugins (preserving custom item data through safe serialization)

---

## Installation

> No releases have been published yet. To run the Phase 0 foundation snapshot:

1. Build `ZenLib` and `ZenGraves` from source.
2. Place both `ZenLib-0.1.0-SNAPSHOT.jar` and `ZenGraves-0.1.0-SNAPSHOT.jar` in your server's `plugins/` folder.
3. Start the server; ZenGraves will verify `ZenLib` availability and log startup.

---

## Configuration

No configuration files are generated in Phase 0. Future phases will provide validated YAML configuration for protection durations, expiration rules, experience storage ratios, world restrictions, grave visuals, and localized MiniMessage templates.

---

## Commands and Permissions

No commands or permissions are implemented in Phase 0.

---

## Building from Source & Development Setup

ZenGraves resolves `ZenLib` automatically via a Gradle composite build when `ZenLib` is located at `../ZenLib`:

```bash
./gradlew clean check build --no-daemon
./gradlew clean check build --no-daemon -PbuildJava=25
```

Override the ZenLib path with `-PzenLibDir=/path/to/ZenLib`, or run `./gradlew publishToMavenLocal` in `ZenLib`.

Output artifact: `build/libs/ZenGraves-0.1.0-SNAPSHOT.jar`.

---

## Developer API

A public developer API (`com.zenstudios.zengraves.api`) for inspecting graves and intercepting grave creation/looting events is **planned** for future phases. None is published in Phase 0.

---

## Development Roadmap

- **Phase 0 — Project Foundation & Documentation (Current):** Gradle Kotlin DSL scaffold, `ZenLib` dependency wiring, unit tests, CI workflow, and documentation.
- **Phase 1 — Grave State Machine & Persistence:** Explicit grave lifecycle state machine (active, protected, public, claiming, empty/expired), version-safe item serialization, async SQLite persistence via ZenLib, and pure-Java concurrency/duplication tests.
- **Phase 2 — Death Capture, World Representation & Recovery:** Safe grave placement on death, configurable grave visuals, coordinate tracking, owner recovery, and automatic empty/expired cleanup.
- **Phase 3 — Customization & Administration:** Protection/expiration timers, public looting rules, experience storage, world restrictions, and administrative inspection/restore commands.
- **Phase 4 — External Integrations:** Optional WorldGuard/protection checks and custom item preservation verification.
- **Phase 5 — Duplication Auditing, Multi-Version & Folia Verification:** Crash/restart recovery tests, concurrent looting tests on Paper/Purpur/Folia across 1.21–26.4.1, and `1.0.0` release preparation.

---

## Known Limitations

- Phase 0 contains only the plugin foundation and `ZenLib` verification; no grave capture, storage, or commands exist yet.
- Not yet tested on live Paper, Purpur, or Folia servers.

---

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for development and pull request guidelines.

---

## License

ZenGraves is licensed under the **GNU General Public License v3.0 (GPL-3.0)**. See [LICENSE](LICENSE).
