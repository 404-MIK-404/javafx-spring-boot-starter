package com.mik.fx.config;


import com.mik.fx.properties.ImageProperties;
import com.mik.fx.properties.LocalizationProperties;
import com.mik.fx.service.FxTestingService;
import com.mik.fx.service.localization.LocalizationService;
import javafx.application.HostServices;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.util.Locale;
import java.util.ResourceBundle;

@AutoConfiguration
@ConditionalOnClass(name = "javafx.application.Application")
@EnableConfigurationProperties(value = {LocalizationProperties.class, ImageProperties.class })
@ConditionalOnProperty(prefix = "spring.fx", name = "enabled", havingValue = "true", matchIfMissing = true)
public class AutoJavaFxConfiguration {

    //private final String DEFAULT_PATH_LOCALIZATION_SCENE = "localization.scene";

    @Bean
    @ConditionalOnMissingBean
    public FxTestingService fxTestingService() {
        return new FxTestingService();
    }

    @Bean
    @ConditionalOnMissingBean(name = "bundle")
    public ObjectProperty<ResourceBundle> bundle(LocalizationProperties properties) {
        ResourceBundle defaultResourceBundle = ResourceBundle.getBundle(properties.path(), Locale.ROOT);
        return new SimpleObjectProperty<>(defaultResourceBundle);
    }

    @Bean
    @ConditionalOnMissingBean(name = "resourceBundle")
    public ResourceBundle resourceBundle(ObjectProperty<ResourceBundle> bundle) {
        return bundle.get();
    }

    @Bean
    public LocalizationService i18nService(LocalizationProperties properties) {
        return new LocalizationService() {
            @Override
            public ResourceBundle getResourceBundle() {
                return bundle(properties).get();
            }
        };
    }


}
