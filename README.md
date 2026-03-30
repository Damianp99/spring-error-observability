# spring-error-observability

Micrometer + OpenTelemetry bridge for standardized error observability in Spring applications.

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

## Base roadmap

1. Add MVC/WebFlux interceptor adapters to auto-publish handled exceptions.
2. Add direct bridge module for `spring-rest-error-handler` payloads.
3. Add richer cardinality guards and tag sanitization policies.
4. Add OpenTelemetry semantic-convention presets.
