# Changelog

All notable changes to this repository are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

- `virtuoso-bom` manages `com.auth0:java-jwt` (4.6.2).
- `virtuoso-bom` manages the `authorization`, `web-mvc` and `observability` starters, the OpenTelemetry Logback
  appender,
  `mongodb-starter-test`, the OpenAPI generation tools and the crabshue dependencies.
- Reusable, centralized GitHub Actions workflows (`ci-stable` tag); snapshots are published to Maven Central.
- Dependabot configuration.

### Changed

- **Breaking:** Spring Boot 4.2 (`spring-boot-starter-parent` 4.2.1) and Spring Cloud 2026.0 (2026.0.1). The
  OpenTelemetry Logback appender follows Boot's OpenTelemetry 1.68 (2.34.0-alpha).
- Kotlin 2.5, Dokka 2.3, Testcontainers 2, Mockito 5.25, springdoc 3.3, JaCoCo 0.8.15 and other plugin and dependency
  upgrades.
- **Breaking:** MapStruct 1.7 (was 1.6). Mappers now call a Kotlin class's primary constructor, so a non-null
  parameter the source lacks receives `null` instead of its Kotlin default: supply it with a `@Mapping`.
- All versions are BOM properties; sibling modules use `${project.version}`.
- **Breaking:** OpenAPI Generator 7.26 (`openapi.codegen.version`, was 7.9). Optional fields and request bodies of
  generated models are annotated `@Nullable`, so Kotlin code (with `-Xjsr305=strict`) sees them as nullable types:
  handle `null` where a facade passes them on as non-null values.
- `central-publishing-maven-plugin` 0.12.0.
- The shared Maven build (`maven-build.yml`) runs `mvn -U`: a repo's CI always resolves the latest published Virtuoso
  SNAPSHOTs instead of the copy in its restored Maven cache, which could be up to a day old.
- Development follows GitHub flow.
- The starter libraries (`virtuoso-domain-validation`, `-data-mongodb`, `-jwt`, `-authorization`, `-web-security`,
  `-web-mvc`, `-observability`) moved into this repository, with their history, as modules of the root POM. They are
  built, published to GitHub Packages and released to Maven Central together with the BOM and parents, under one tag.
  groupIds, artifactIds and versions are unchanged, so consumers change nothing. Their packages are now published from
  `positivinh/virtuoso`; the old library repositories are archived. Each library keeps
  its own `CHANGELOG.md`; this file lists changes to the BOM, parents and build, and links to each library's section
  on release.

### Removed

- The `dummy-project` sample app is no longer deployed: it is skipped on GitHub Packages and left out of the Maven
  Central bundle, like every library's `*-dummy-project`.
- `virtuoso-bom` no longer pins JSON Path 2.9.0 and Liquibase 4.33.0 below Spring Boot's versions, and drops
  its ineffective `junit-jupiter.version` and `feign.version` properties.
- Lombok plugin and dependencies, unused repositories, IntelliJ IDEA configuration files.

## [1.2.0] - 2025-11-16

### Changed

- **Breaking:** groupId changed to `io.github.positivinh.virtuoso`; artifacts are published to Maven Central.
- Spring Boot 3.5.7.
- Virtuoso dependency versions fixed in the BOM.

## [1.1.0] - 2025-09-28

### Added

- `virtuoso-bom` manages the Virtuoso libraries, including the domain validation starter.
- Sources and javadoc jars are published.
- OCI image coordinates can be customized.

### Changed

- Kotlin compilation configured in the parent POM.
- Configuration split into files named after their concern.
- Dependency upgrades.

## [1.0.0] - 2025-04-14

### Added

- Software factory BOM and parent POMs.
- Mongock BOM for data migrations.
- AssertJ and mockito-kotlin as default test dependencies.
- SonarQube analysis and JaCoCo coverage.
- OCI image build (`docker` profile).
- Maven build pipeline and package publishing.

[Unreleased]: https://github.com/positivinh/virtuoso/compare/virtuoso-1.2.0...HEAD
[1.2.0]: https://github.com/positivinh/virtuoso/compare/virtuoso-1.1.0...virtuoso-1.2.0
[1.1.0]: https://github.com/positivinh/virtuoso/compare/virtuoso-1.0.0...virtuoso-1.1.0
[1.0.0]: https://github.com/positivinh/virtuoso/releases/tag/virtuoso-1.0.0
