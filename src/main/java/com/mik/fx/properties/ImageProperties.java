package com.mik.fx.properties;


import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "spring.fx.image")
public record ImageProperties(
        @DefaultValue("image") String path
) {
}
