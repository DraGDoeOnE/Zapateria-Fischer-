package com.example.zapateriafischer;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ZapateriaApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ZapateriaApplication.class.getResource("/com/example/zapateriafischer/MainView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Zapateria Fischer - Venta de calzado OnLine");
        stage.setScene(scene);
        stage.show();
    }
}
