> [!WARNING]
> **Archived repository (read-only snapshot).** Active development, Spring Boot 3.5.16 releases, auto-configuration, CI, and the runnable demo now live in [Damianp99/spring-error-suite](https://github.com/Damianp99/spring-error-suite).

# spring-error-observability

Micrometer + OpenTelemetry bridge for standardized error observability in Spring Boot applications, part of [Spring Error Suite](https://github.com/Damianp99/spring-error-suite).

> **Multi-module suite:** Active development, Spring Boot 3.5.16 alignment, CI, and the runnable end-to-end demo live in [Damianp99/spring-error-suite](https://github.com/Damianp99/spring-error-suite).

## What it provides

- Counter metric for handled errors (`app.errors.total` by default)
- Stable tags (`error_code`, `http_status`, `route`, `method`, `severity`, `retryable`)
- Span enrichment for current trace (`error.code`, `http.status_code`, `http.route`, etc.)
- Spring Boot auto-configuration + tunable properties

## Quick start

```java
ObservedErrorEvent event = new ObservedErrorEvent(
        "business.resource.not-found",
        404,
        "/customers/{id}",
        "GET",
        "MEDIUM",
        false
);

errorObservationPublisher.publish(event, null);
```

## Configuration

```yaml
error-observability:
  enabled: true
  metric-name: app.errors.total
  include-error-code: true
  include-status: true
  include-route: true
  include-method: true
  include-severity: true
  include-retryable: true
```

## Local installation

Artifacts are not yet published to Maven Central. To build and install the full suite locally:

```bash
git clone https://github.com/Damianp99/spring-error-suite.git
cd spring-error-suite
./mvnw -B -Dgpg.skip=true install
```

## Related modules in Spring Error Suite

- [spring-error-suite](https://github.com/Damianp99/spring-error-suite) — multi-module reactor (Spring Boot 3.5.16, Java 21, CI)
- [spring-error-catalog](https://github.com/Damianp99/spring-error-catalog) — centralized error catalog
- `spring-rest-error-handler` — RFC 9457 `ProblemDetail` REST exception handler (in `spring-error-suite`)
- `spring-error-demo` — runnable Spring Boot demo with Actuator metrics (in `spring-error-suite`)
