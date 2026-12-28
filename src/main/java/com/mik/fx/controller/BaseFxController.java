package com.mik.fx.controller;


import com.mik.fx.service.desktope.DesktopService;
import com.mik.fx.service.image.ImageService;
import com.mik.fx.service.localization.LocalizationService;
import javafx.application.HostServices;
import javafx.stage.Stage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

@RequiredArgsConstructor
public abstract class BaseFxController {

    @Autowired
    protected final LocalizationService localizationService;

    @Autowired
    private final DesktopService desktopService;

    @Autowired
    protected final ImageService imageService;

    @Autowired
    private final HostServices host;


    protected void onLoadScene() {

    }

    protected void onCloseScene(Stage stage) {
        stage.close();
    }

    protected void onClickOpenLink(String url) {
        host.showDocument(url);
    }

    protected abstract void onLoadSettings();


}
