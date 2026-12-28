package com.mik.fx.service.image;

import javafx.scene.image.Image;
import com.mik.fx.properties.ImageProperties;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

@Component
@AllArgsConstructor
public class ImageService {

    private ImageProperties properties;

    private final ClassLoader loader = ClassLoader.getSystemClassLoader();

    private final Map<String, Image> cache = new ConcurrentHashMap<>();


    public Image get(String name) {
        return cache.computeIfAbsent(name, this::load);
    }

    private Image load(String name) {
        URL url = loader.getResource(properties.path() + name);
        if (Objects.isNull(url)) throw new IllegalArgumentException("Icon not found: " + name);
        return new Image(url.toExternalForm());
    }



}
