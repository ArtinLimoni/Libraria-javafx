package org.example.libraria;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class LibrariaApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(LibrariaApplication.class.getResource("libraria-view.fxml"));
        stage.setScene(new Scene(loader.load(), 500, 500));
        stage.setTitle("Libraria");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
