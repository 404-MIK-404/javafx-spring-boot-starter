package com.mik.fx.config;


import com.mik.fx.service.FxTestingService;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@ConditionalOnClass(name = "javafx.application.Application")
@ConditionalOnProperty(prefix = "spring.fx", name = "enabled", havingValue = "true", matchIfMissing = true)
public class AutoJavaFxConfiguration {


    @Bean
    @ConditionalOnMissingBean
    public FxTestingService fxTestingService() {
        return new FxTestingService();
    }



}
