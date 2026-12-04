# Changelog

All notable changes to this repository are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

> Since 2.0.0 this library lives in the [`virtuoso`](https://github.com/positivinh/virtuoso) repository and is released
> with it, under the same version. Its changes are still listed here; the root [`CHANGELOG.md`](../CHANGELOG.md) links to
> each release's section.

## [Unreleased]

### Added

- Built on Spring Boot 4.2.
- `authorization-core`: `Requester`, `RequesterProvider` and `PermissionPolicy`.
- `authorization-core`: `OwnerOrAdminPermissionPolicy`, a base policy for "administrators may do anything, the owner
  may perform a set of operations", and `VirtuosoAuthorities` (`ROLE_USER`, `ROLE_ADMIN`, `ROLE_SYSTEM`,
  `ADMINISTRATORS`).
- `authorization-autoconfigure` / `authorization-starter`: method security and the `appCustomPermissionEvaluator`, which
  resolves `hasPermission(...)` against every `PermissionPolicy` bean, without a web dependency.
- Dummy project and reusable CI workflows.

### Removed

- `authorization-dummy-project` is no longer published: it is a sample app for the integration tests.

[Unreleased]: https://github.com/positivinh/virtuoso/commits/main/virtuoso-authorization
