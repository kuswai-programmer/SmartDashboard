
package com.smartDashboard;

import com.smartDashboard.configuration.FirebaseConfig;
import com.smartDashboard.controller.FxmlController;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {


    public static void main(String[] args) {
        FirebaseConfig.configure();
        launch(args);
    }

    @Override
    public void start(Stage primaryStage)  {

        try{

            FxmlController fxmlController = new FxmlController();
            Parent root = fxmlController.loadFxml();

            primaryStage.setScene( new Scene(root));
            primaryStage.show();

        }
        catch (IOException e){ e.printStackTrace();}
    }
}