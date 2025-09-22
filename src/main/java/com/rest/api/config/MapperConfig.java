package com.rest.api.config;

import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for creating and configuring the ModelMapper instance.
 */
@Configuration
public class MapperConfig {

    /**
     * Creates a configured ModelMapper bean.
     *
     * @return A ModelMapper instance configured with specific mapping strategies and conditions.
     */
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Configure mapping strategies and conditions
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.LOOSE) // Set matching strategy to loose
                .setPropertyCondition(Conditions.isNotNull()) // Set property condition to skip if null
                .setSkipNullEnabled(true); // Enable skipping null properties

        return modelMapper;
    }
}
