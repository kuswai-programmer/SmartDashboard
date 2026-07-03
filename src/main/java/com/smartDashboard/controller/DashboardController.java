
package com.smartDashboard.controller;

import com.smartDashboard.dashboardUI.MedicineCard;
import com.smartDashboard.model.MedicineData;
import com.smartDashboard.repository.MedicineRepository;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;

import java.util.HashMap;
import java.util.Map;

public class DashboardController {

    public AnchorPane root;
    @FXML
    private FlowPane medicineContainer;

    @FXML
    private Label statusLabel;



    private final Map<String, MedicineCard> medicineCards =  new HashMap<>();
    private final MedicineRepository medicineRepository =  new MedicineRepository();

    @FXML
    public void initialize() {

        statusLabel.setText("");

       medicineRepository.listenToFirebase(this::updateUI);

    }

    @FXML
    private ProgressIndicator loadingIndicator;

    @FXML
    private Button addButton;





    @FXML
    private void handleAddNewMedicine() {

        DialogController dialogController = new DialogController();
        dialogController.showDialogue(loadingIndicator);

    }

    public void updateUI(Map<String, MedicineData> data) {
        //System.out.println("Updtae Ui called");
        Platform.runLater(() -> {
            for (Map.Entry<String, MedicineData> entry : data.entrySet()) {
                String name = entry.getKey();
                MedicineData medicineData = entry.getValue();
                if(!medicineCards.containsKey(name)) {

                    MedicineCard newCard = new MedicineCard(name,"/images.jpeg");
                    medicineCards.put(name,newCard);
                    medicineContainer.getChildren().add(newCard);
                }

                medicineCards.get(name).updateData(medicineData);

                }
        });
    }

    }