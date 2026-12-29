package bookapp;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


public class MainBookApp extends Application{
    private static Stage stage;
    @Override
    public void start(Stage primaryStage) throws Exception{
        MainBookApp.stage = primaryStage;
        FXMLLoader fxmlLoader = new FXMLLoader(MainBookApp.class.getResource("SignIn.fxml"));
        primaryStage.setTitle("My Book System");
        Scene scene = new Scene(fxmlLoader.load(), 817, 475);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch();
    }

    public static void changeScene(String fxml) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(MainBookApp.class.getResource(fxml + ".fxml"));
            Scene scene = new Scene(fxmlLoader.<Parent>load(), 817, 475);
            stage.setScene(scene);
        }
        catch (IOException ex) {
            System.out.println("Failed to load fxml file.");
            ex.printStackTrace();
        }
    }
}


