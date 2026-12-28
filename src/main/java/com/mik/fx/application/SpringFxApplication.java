package com.mik.fx.application;


import javafx.application.Application;
import javafx.stage.Stage;
import org.springframework.context.ConfigurableApplicationContext;


public class SpringFxApplication extends Application {

    private ConfigurableApplicationContext context;

    @Override
    public void start(Stage stage) throws Exception {

    }

    @Override
    public void init() throws Exception {
        super.init();
        context = org.springframework.boot.SpringApplication.run(SpringFxApplication.class);
        context.start();
    }

    @Override
    public void stop() throws Exception {
        context.stop();
        super.stop();
    }

    protected static void start(String... args) {
        launch();
    }

}
