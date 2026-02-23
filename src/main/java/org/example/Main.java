package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxml = new FXMLLoader(Main.class.getResource("main-view.fxml"));
        Scene scene = new Scene(fxml.load(), 980, 620);

        // attach CSS
        scene.getStylesheets().add(Main.class.getResource("styles.css").toExternalForm());

        stage.setTitle("CSC311 GUI Basics");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
