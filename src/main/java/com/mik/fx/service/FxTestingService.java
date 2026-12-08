package com.mik.fx.service;

import com.mik.fx.builder.alert.AlertBuilder;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class FxTestingService {

    public void sayHello() {
        System.out.println("Hello from FxTestingService from package JavaFX starter boot");
        System.out.println("Hello world !");
        Alert alert = AlertBuilder.confirmation().title("Test title")
                .content("Test content")
                .header("Test header")
                .button("ОК", ButtonBar.ButtonData.OK_DONE)
                .buttons(ButtonType.APPLY)
                .build();
        alert.show();
    }

}
