# Changelog

All notable changes to this repository are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

> Since 2.0.0 this library lives in the [`virtuoso`](https://github.com/positivinh/virtuoso) repository and is released
> with it, under the same version. Its changes are still listed here; the root [`CHANGELOG.md`](../CHANGELOG.md) links to
> each release's section. Links to 1.x point to the archived repository.

## [Unreleased]

### Changed

- **Breaking:** Spring Boot 4.2 and Spring Security 7.
- **Breaking:** permission evaluation is delegated to `virtuoso-authorization`, which `web-security-starter` now
  includes.
- **Breaking:** a request without an identity is answered with `401` instead of `403`; an authenticated caller
  without the permission still gets `403`. Clients and tests that expect `403` for anonymous calls must expect `401`.
- Authorization filter precedence and registration: it runs only inside the Spring Security chain.
- Actuator endpoint exposure restricted.
- Reusable CI workflows; versions come from the BOM.

### Fixed

- Error responses keep their status: the forward to `/error` is no longer denied to unauthenticated callers, which
  turned every error, e.g. a `400` for an unreadable request body, into an empty `403`. A direct request to `/error`
  still requires authentication.

### Removed

- `web-security-dummy-project` is no longer published: it is a sample app for the integration tests.
- IntelliJ IDEA configuration files.

## [1.2.0] - 2025-11-17

### Changed

- **Breaking:** groupId changed to `io.github.positivinh.virtuoso`; artifacts are published to Maven Central.

## [1.1.0] - 2025-08-19

### Changed

- Configuration properties enabled explicitly.
- Plugin configuration delegated to the parent.

## [1.0.0] - 2025-04-15

### Added

- Endpoint authorization configuration, including permit-all paths.
- CORS configuration.
- Authentication through `X-Virtuoso-*` headers (`VirtuosoHeaderAuthorizationFilter`), replaceable by an
  `appAuthorizationFilter` bean; header names are configurable.
- Custom permission evaluator bean `appCustomPermissionEvaluator`.

[Unreleased]: https://github.com/positivinh/virtuoso/commits/main/virtuoso-web-security
[1.2.0]: https://github.com/positivinh/virtuoso-web-security/compare/v1.1.0...v1.2.0
[1.1.0]: https://github.com/positivinh/virtuoso-web-security/compare/v1.0.0...v1.1.0
[1.0.0]: https://github.com/positivinh/virtuoso-web-security/releases/tag/v1.0.0
