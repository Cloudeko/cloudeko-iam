# Changelog

## [0.3.0](https://github.com/Cloudeko/cloudeko-iam/compare/v0.2.0...v0.3.0) (2027-01-02)


### ⚠ BREAKING CHANGES

* a database of an earlier version does not work with this one. Delete it and start with an empty one.

### Features

* an account can list its sessions, and a session has labels ([569a77f](https://github.com/Cloudeko/cloudeko-iam/commit/569a77ff809cdbdd920bbbb0f7d4c22aa6a719ac))


### Fixes

* the latest declaration no longer depends on the clock ([5fe3c9b](https://github.com/Cloudeko/cloudeko-iam/commit/5fe3c9b17b32179b2aa354c28e5911942215cb9c))

## [0.2.0](https://github.com/Cloudeko/cloudeko-iam/compare/v0.1.3...v0.2.0) (2026-12-28)


### Features

* a password can expire, and an outdated hash is replaced at sign-in ([bcf6184](https://github.com/Cloudeko/cloudeko-iam/commit/bcf6184347b726453772c1d01d30a91aecd73bff))


### Fixes

* an expired password signs in only with a different one that is activated ([4eb626c](https://github.com/Cloudeko/cloudeko-iam/commit/4eb626ceb4e85d0333dc49479093f454b07904b4))

## [0.1.3](https://github.com/Cloudeko/cloudeko-iam/compare/v0.1.2...v0.1.3) (2026-12-24)


### Fixes

* a native image can run the services ([0642b24](https://github.com/Cloudeko/cloudeko-iam/commit/0642b24009406b00fda7cfaced4669039a2604d8))

## [0.1.2](https://github.com/Cloudeko/cloudeko-iam/compare/v0.1.1...v0.1.2) (2026-12-19)


### Dependencies

* update dependency dev.cloudeko:cloudeko-parent to v0.1.1 ([#22](https://github.com/Cloudeko/cloudeko-iam/issues/22)) ([237cc81](https://github.com/Cloudeko/cloudeko-iam/commit/237cc81b479eee0f1452c1e338d72fa9e66d6e09))
* update flyway.version to v13.15.0 ([#23](https://github.com/Cloudeko/cloudeko-iam/issues/23)) ([c7ce2ee](https://github.com/Cloudeko/cloudeko-iam/commit/c7ce2eef7591e01d17cdbca0224d6197ed9613ae))

## [0.1.1](https://github.com/Cloudeko/cloudeko-iam/compare/v0.1.0...v0.1.1) (2026-12-17)


### Dependencies

* use the 0.1.1 releases of cloudeko-aip, cloudeko-database, cloudeko-data, cloudeko-schema, cloudeko-openfga ([#19](https://github.com/Cloudeko/cloudeko-iam/issues/19)) ([a2649f9](https://github.com/Cloudeko/cloudeko-iam/commit/a2649f9d1e266d6c974fb76ee6d1b0dc08a476b1))

## 0.1.0 (2026-12-17)


### ⚠ BREAKING CHANGES

* every coordinate, package and name of pyrite changed.

### Features

* move pyrite to the Cloudeko organization as cloudeko-iam ([3e82ff8](https://github.com/Cloudeko/cloudeko-iam/commit/3e82ff8bb7d497e558295c683c373f5141e44310))

## Changelog
