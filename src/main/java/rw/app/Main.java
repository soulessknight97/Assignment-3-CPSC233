package rw.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class Main extends Application {

    public static final String version = "1.0";
    public static final String title = "Robot Wars World Editor v";

    public static void main(String[] args) {
        launch(args);


    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Main.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 1000);
        //Students edit here to set up the scene
        stage.setScene(scene);
        stage.setTitle(title + version);



        stage.show();
    }
}