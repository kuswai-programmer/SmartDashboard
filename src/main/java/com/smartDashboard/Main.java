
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
        System.out.println("the app is starting");

        try{
        FirebaseConfig.configure();
            System.out.println("firebase config configured");


        }
        catch(Exception e){ System.out.println("firebase config exception");
            e.printStackTrace();}
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception  {

        try{

            FxmlController fxmlController = new FxmlController();
            Parent root = fxmlController.loadFxml();

            primaryStage.setScene( new Scene(root));
            primaryStage.show();

        }
        catch (IOException e){ e.getMessage();}
    }
}