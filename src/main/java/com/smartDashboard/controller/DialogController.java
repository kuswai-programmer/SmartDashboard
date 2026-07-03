package com.smartDashboard.controller;

import com.smartDashboard.model.MedicineData;
import com.smartDashboard.repository.MedicineRepository;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.util.Optional;

import static com.smartDashboard.exception.UiException.showErrorAlert;
import static com.smartDashboard.exception.UiException.showSuccessAlert;

public class DialogController {


    private final MedicineRepository medicineRepository =  new MedicineRepository();


    public void showDialogue(ProgressIndicator loadingIndicator) {

        Dialog<MedicineData> dialog = new Dialog<>();
        dialog.setTitle("NEW MEDICINE");

        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        TextField nameField = new TextField();
        TextField weightField = new TextField();
        TextField amountField = new TextField();

        gridPane.addRow(0,new Label("Name:"),nameField);
        gridPane.addRow(1,new Label("Weight:"),weightField);
        gridPane.addRow(2,new Label("Amount:"),amountField);


        dialog.getDialogPane().setContent(gridPane);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        // pass doctor inputs into medicine data class
        dialog.setResultConverter(Button ->{

            if(Button == ButtonType.OK){
                MedicineData data  = new MedicineData();
                data.setName(nameField.getText());
                data.setWeight(Double.parseDouble(weightField.getText()));
                data.setAmount(Integer.parseInt(amountField.getText()));

                return data;
            }
            return null;
        });

        Optional<MedicineData> result = dialog.showAndWait();
        result.ifPresent(data->{

            loadingIndicator.setVisible(true);
            Task<Void> task = new Task<>(){
                @Override
                protected Void call() throws Exception {

                    medicineRepository.sendNewMedicineToFirebase(data);
                    return null;
                }
            };

            task.setOnSucceeded(event -> {

                Platform.runLater(()->loadingIndicator.setVisible(false)); showSuccessAlert("INFO","Medicine added successfully");});

            task.setOnFailed(event -> {

                Platform.runLater(()->loadingIndicator.setVisible(false)); showErrorAlert("ERROR","Connection to Firebase failed"); });

            new Thread(task).start();


        });

    }

}
