package com.mik.fx.builder.alert;


import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;

public class AlertBuilder {

    private final Alert alert;

    private AlertBuilder(Alert.AlertType type) {
        this.alert = new Alert(type);
    }

    public AlertBuilder title(String title) {
        alert.setTitle(title);
        return this;
    }

    public AlertBuilder content(String content) {
        alert.setContentText(content);
        return this;
    }

    public AlertBuilder button(String key, ButtonBar.ButtonData button) {
        ButtonType type = new ButtonType(key, button);
        alert.getButtonTypes().add(type);
        return this;
    }

    public AlertBuilder buttons(ButtonType... buttons) {
        alert.getButtonTypes().addAll(buttons);
        return this;
    }

    public AlertBuilder header(String header) {
        alert.setHeaderText(header);
        return this;
    }


    public Alert build() {
        return this.alert;
    }


    public static AlertBuilder of(Alert.AlertType type) {
        return new AlertBuilder(type);
    }

    public static AlertBuilder info() { return of(Alert.AlertType.INFORMATION);}
    public static AlertBuilder warning() { return of(Alert.AlertType.WARNING);}
    public static AlertBuilder error() { return of(Alert.AlertType.ERROR);}
    public static AlertBuilder confirmation() { return of(Alert.AlertType.CONFIRMATION);}
    public static AlertBuilder none() { return of(Alert.AlertType.NONE);}

}
