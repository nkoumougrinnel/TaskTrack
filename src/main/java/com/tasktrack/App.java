package com.tasktrack;

import com.tasktrack.dao.DatabaseManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception{
        DatabaseManager.initDatabase();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/tasktrack/view/MainUI.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.setTitle("TaskTrack");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
