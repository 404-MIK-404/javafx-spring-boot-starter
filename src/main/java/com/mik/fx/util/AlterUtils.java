package com.mik.fx.util;


import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import lombok.experimental.UtilityClass;

import java.util.Optional;


@UtilityClass
@Deprecated
public final class AlterUtils {

    public static Optional<ButtonType> buildAlter(Alert.AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        return alert.showAndWait();
    }

    public static Optional<ButtonType> buildAlter(Alert.AlertType type, String title, String header, ButtonType... buttons) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.getButtonTypes().setAll(buttons);
        return alert.showAndWait();
    }


    public static Optional<ButtonType> buildAlter(Alert.AlertType type, String title, String header) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        return alert.showAndWait();
    }

    public static Optional<ButtonType> buildAlter(Alert.AlertType type, String title) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        return alert.showAndWait();
    }

    public ButtonType buildButtonType(String text, ButtonBar.ButtonData data) {
        return new ButtonType(text, data);
    }

}
