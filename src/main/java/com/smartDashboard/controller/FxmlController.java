package com.smartDashboard.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

public class FxmlController {

    public Parent loadFxml() throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Dashboard.fxml"));
       // fxmlLoader.setController(this);
        return fxmlLoader.load();
    }
}
