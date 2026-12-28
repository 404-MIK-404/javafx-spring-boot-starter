package com.mik.fx.service.localization;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.ResourceBundle;
import java.util.concurrent.Callable;

@Service
@AllArgsConstructor
public abstract class LocalizationService {

    protected abstract ResourceBundle getResourceBundle();

    public String get(String key) {
        return getResourceBundle().getString(key);
    }

    public String get(String key, Object... args) {
        String pattern = get(key);
        return MessageFormat.format(pattern, args);
    }

    public Callable<String> lazyGet(String key) {
        return () -> get(key);
    }

}
