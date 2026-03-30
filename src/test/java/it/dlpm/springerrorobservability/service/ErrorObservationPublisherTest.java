package it.dlpm.springerrorobservability.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import it.dlpm.springerrorobservability.autoconfigure.ErrorObservabilityProperties;
import it.dlpm.springerrorobservability.model.ObservedErrorEvent;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ErrorObservationPublisherTest {

    @Test
    void shouldPublishCounterWithAllDefaultTags() {
        SimpleMeterRegistry registry = new SimpleMeterRegistry();
        ErrorObservabilityProperties properties = new ErrorObservabilityProperties();
        ErrorObservationPublisher publisher = new ErrorObservationPublisher(registry, properties);

        ObservedErrorEvent event = new ObservedErrorEvent(
                "business.resource.not-found",
                404,
                "/customers/{id}",
                "GET",
                "MEDIUM",
                false
        );

        publisher.publish(event, null);

        Counter counter = registry.find("app.errors.total")
                .tags(
                        "error_code", "business.resource.not-found",
                        "http_status", "404",
                        "route", "/customers/{id}",
                        "method", "GET",
                        "severity", "MEDIUM",
                        "retryable", "false"
                )
                .counter();

        assertThat(counter).isNotNull();
        assertThat(counter.count()).isEqualTo(1.0d);
    }

    @Test
    void shouldNotPublishWhenDisabled() {
        SimpleMeterRegistry registry = new SimpleMeterRegistry();
        ErrorObservabilityProperties properties = new ErrorObservabilityProperties();
        properties.setEnabled(false);
        ErrorObservationPublisher publisher = new ErrorObservationPublisher(registry, properties);

        publisher.publish(new ObservedErrorEvent("x", 500, "/x", "GET", "HIGH", false), null);

        Counter counter = registry.find("app.errors.total").counter();
        assertThat(counter).isNull();
    }

    @Test
    void shouldFallbackUnknownTagValuesWhenBlankOrNull() {
        SimpleMeterRegistry registry = new SimpleMeterRegistry();
        ErrorObservabilityProperties properties = new ErrorObservabilityProperties();
        ErrorObservationPublisher publisher = new ErrorObservationPublisher(registry, properties);

        publisher.publish(new ObservedErrorEvent(" ", 500, null, "", null, true), null);

        Counter counter = registry.find("app.errors.total")
                .tags(
                        "error_code", "unknown",
                        "http_status", "500",
                        "route", "unknown",
                        "method", "unknown",
                        "severity", "unknown",
                        "retryable", "true"
                )
                .counter();

        assertThat(counter).isNotNull();
        assertThat(counter.count()).isEqualTo(1.0d);
    }
}
