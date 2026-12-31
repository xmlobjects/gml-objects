# Changelog

## [Unreleased]

### Fixed
- Fixed references of properties being changed when resolving them, for example from `other.gml#id` to `#id`.

## [3.0.1] - 2026-12-27

### Changed
- Updated xml-objects to 3.0.1.

## [3.0.0] - 2026-11-23

### Changed
- **Breaking:** Java 21 is now the minimum required version for using gml-objects.

### Fixed
- Fixed reading of the `uomLabels` attribute, which overwrote `axisLabels` instead.
- `DirectPosition.getAxisLabels()` no longer returns `null`.
- The dimension of a `posList` without `srsDimension` is now taken from the nearest parent geometry or feature
  envelope that declares an `srsDimension`, independent of where `srsName` is declared.
- Fixed an `ArithmeticException` for a `posList` whose `count` is larger than the number of values.
- Writing a definition as GML 3.1 no longer changes the parent of its identifier and names.
- Clock times in `gml:timePosition` keep their time zone offset when read.
- `gml:definitionMember` entries of GML 3.1 dictionaries are now read.

## [2.1.0] - 2026-08-23

### Changed
- **Breaking:** `GMLConstants` now uses `https` URLs for the default GML schema locations.
- Updated xml-objects to 2.0.2.

## [2.0.1] - 2026-04-16

### Changed
- Updated xml-objects to 2.0.1.

## [2.0.0] - 2026-03-31

### Changed
- **Breaking:** Updated xml-objects to 2.0.0.
- Removed the `CopyBuilder` class and the entire `org.xmlobjects.util.copy` package in favor of the
  standalone [object-copier](https://github.com/xmlobjects/object-copier) library, which provides a more powerful and flexible copy framework.

## [1.3.0] - 2025-12-29

### Changed
- Removed `Copyable` interface from `GMLObject`.
- Updated xml-objects to 1.3.0.

## [1.2.0] - 2025-11-20

### Changed
- Updated xml-objects to 1.2.0.

## [1.1.7] - 2025-10-10

### Fixed
- Prevent `NullPointerException` when parsing empty nil-reason list types, such as `BooleanOrNilReasonList`,
  `DoubleOrNilReasonList`, `IntegerOrNilReasonList`, `MeasureOrNilReasonList`, and `NameOrNilReasonList`.

## [1.1.6] - 2025-09-27

### Changed
- Updated xml-objects to 1.1.6.

## [1.1.5] - 2025-03-03

### Fixed
- Fixed parsing of `TimePosition` values to support more ISO 8601 compliant representations.
- Fixed `include` method of `Envelope` to correctly handle empty envelopes.

## [1.1.4] - 2025-01-19

### Changed
- Simplified internal matrix API and moved it to the `org.xmlobjects.gml.util.matrix` package.
- Updated xml-objects to 1.1.4.
- Updated Gradle to 8.12.

### Fixed
- The `include` method of `Envelope` is more robust against invalid input.

## [1.1.2] - 2024-12-01

### Changed
- Updated xml-objects to 1.1.2.

## [1.1.1] - 2024-07-15

### Added
- Added support for `week-date` in `TimePosition`.

## [1.1.0] - 2024-01-29

### Changed
- **Breaking:** Java 17 is now the minimum required version for using gml-objects.

### Fixed
- When computing envelopes, metadata of existing envelopes is now copied to the new envelopes.

## [1.0.4] - 2023-11-03

### Changed
- Updated xml-objects to 1.0.4.

## [1.0.3] - 2023-04-04

### Changed
- Updated xml-objects to 1.0.3.

## [1.0.2] - 2023-02-06

### Changed
- Updated xml-objects to 1.0.2.

## [1.0.1] - 2022-09-08

### Changed
- Updated xml-objects to 1.0.1.

## [1.0.0] - 2022-08-20

This is the initial release of gml-objects.

[Unreleased]: https://github.com/xmlobjects/gml-objects/compare/v3.0.1...HEAD
[3.0.1]: https://github.com/xmlobjects/gml-objects/releases/tag/v3.0.1
[3.0.0]: https://github.com/xmlobjects/gml-objects/releases/tag/v3.0.0
[2.1.0]: https://github.com/xmlobjects/gml-objects/releases/tag/v2.1.0
[2.0.1]: https://github.com/xmlobjects/gml-objects/releases/tag/v2.0.1
[2.0.0]: https://github.com/xmlobjects/gml-objects/releases/tag/v2.0.0
[1.3.0]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.3.0
[1.2.0]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.2.0
[1.1.7]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.1.7
[1.1.6]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.1.6
[1.1.5]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.1.5
[1.1.4]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.1.4
[1.1.2]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.1.2
[1.1.1]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.1.1
[1.1.0]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.1.0
[1.0.4]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.0.4
[1.0.3]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.0.3
[1.0.2]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.0.2
[1.0.1]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.0.1
[1.0.0]: https://github.com/xmlobjects/gml-objects/releases/tag/v1.0.0