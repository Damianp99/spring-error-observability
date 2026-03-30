package it.dlpm.springerrorobservability.autoconfigure;

import io.micrometer.core.instrument.MeterRegistry;
import io.opentelemetry.api.trace.Span;
import it.dlpm.springerrorobservability.service.ErrorObservationPublisher;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * Auto-configuration for the error observability publisher.
 */
@AutoConfiguration
@ConditionalOnClass({MeterRegistry.class, Span.class, ErrorObservationPublisher.class})
@EnableConfigurationProperties(ErrorObservabilityProperties.class)
public class ErrorObservabilityAutoConfiguration {

    /**
     * Creates a publisher bean if none exists.
     */
    @Bean
    @ConditionalOnMissingBean
    public ErrorObservationPublisher errorObservationPublisher(MeterRegistry meterRegistry,
                                                               ErrorObservabilityProperties properties) {
        return new ErrorObservationPublisher(meterRegistry, properties);
    }
}
