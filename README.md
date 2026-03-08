# taf-java-playwright

Starter monorepo for a Java test automation framework.

## Modules

- `core` - shared framework code, models, utilities, and test resources
- `api-tests` - API automation test module
- `ui-tests` - UI automation test module
- `reporting` - reporting utilities and integration module

## Project Structure

```text
taf-java-playwright/
├── pom.xml
├── core/
├── api-tests/
├── ui-tests/
└── reporting/
```

## Quick Start

From the repository root:

```bash
mvn clean test
```

If you want to run a single module:

```bash
mvn -pl core test
mvn -pl api-tests test
mvn -pl ui-tests test
mvn -pl reporting test
```

## Configuration

Environment-specific test configuration currently lives under:

- `core/src/test/resources/application.yml`
- `core/src/test/resources/application-dev.yml`
- `core/src/test/resources/application-qa.yml`

## Next Steps

- Add module-specific run profiles in each module README (optional)
- Add CI workflow for build + test on pull requests
- Add contribution guidelines (`CONTRIBUTING.md`)

