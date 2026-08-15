package com.corebank.apispringbootcorebank.infrastructure.observability;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.micrometer.metrics.autoconfigure.MeterRegistryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ObservabilityConfiguration {

    @Bean
    public MeterRegistryCustomizer<MeterRegistry>
    meterRegistryCustomizer(
            @Value("${spring.application.name}") String applicationName,
            @Value("${application.environment:local}") String environment
    ) {
        return registry -> registry.config().commonTags(
                "application", applicationName,
                "environment", environment
        );
    }
}