
package com.smartDashboard.controller;

import com.smartDashboard.dashboardUI.MedicineCard;
import com.smartDashboard.model.MedicineData;
import com.smartDashboard.repository.MedicineRepository;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

import java.util.HashMap;
import java.util.Map;

public class DashboardController {

    @FXML
    private HBox medicineContainer;

    @FXML
    private Label statusLabel;

    private Map<String, MedicineCard> medicineCards;
    private final MedicineRepository medicineRepository =  new MedicineRepository();

    @FXML
    public void initialize() {
        medicineCards = new HashMap<>();

        String[] medicines = {"Mseto", "Paracetamol", "Ibuprofen", "Aspirin", "Amoxicillin"};
        String[] icons = {"💊", "💊", "💊", "💊", "💊"};

        for (int i = 0; i < medicines.length; i++) {
            MedicineCard card = new MedicineCard(medicines[i], icons[i]);
            medicineCards.put(medicines[i], card);
            medicineContainer.getChildren().add(card);
        }

        statusLabel.setText("BY GROUP 9, DEVELOPERS TEAM");

       medicineRepository.listenToFirebase(this::updateUI);

    }

    public void updateUI(Map<String, MedicineData> data) {
        Platform.runLater(() -> {
            for (Map.Entry<String, MedicineData> entry : data.entrySet()) {
                String name = entry.getKey();
                MedicineData medicineData = entry.getValue();
                MedicineCard card = medicineCards.get(name);
                if (card != null) {
                    card.updateData(medicineData);
                }
            }
        });
    }

    }