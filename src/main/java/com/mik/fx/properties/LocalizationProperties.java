package com.mik.fx.properties;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "spring.fx.localization")
public record LocalizationProperties(
        @DefaultValue("localization.scene") String path
) {
}
