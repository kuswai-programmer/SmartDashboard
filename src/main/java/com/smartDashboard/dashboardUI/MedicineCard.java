package com.smartDashboard.dashboardUI;

import com.smartDashboard.model.MedicineData;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MedicineCard extends VBox {
    private final Label weightLabel = new Label("0 g");
    private final Label  amountLabel = new Label("0");

    public MedicineCard(String name, String icon) {
        getStyleClass().add("medicine-card");
        setSpacing(15);

        Label iconLabel = new Label(icon);
        iconLabel.getStyleClass().add("medicine-icon");

        Label nameLabel = new Label(name.substring(0, 1).toUpperCase() + name.substring(1));
        nameLabel.getStyleClass().add("medicine-name");

        VBox weightBox = new VBox();
        Label weightTitle = new Label("Weight");
        weightTitle.getStyleClass().add("medicine-data");

        weightLabel.getStyleClass().add("data-value");
        weightBox.getChildren().addAll(weightTitle, weightLabel);

        VBox amountBox = new VBox();
        Label amountTitle = new Label("Amount");
        amountTitle.getStyleClass().add("medicine-data");
        amountLabel.getStyleClass().add("data-value");
        amountBox.getChildren().addAll(amountTitle, amountLabel);

        getChildren().addAll(iconLabel, nameLabel, weightBox, amountBox);
    }

    public void updateData(MedicineData data) {
        weightLabel.setText(data.getWeight() + " g");
        amountLabel.setText(String.valueOf(data.getAmount()));
    }
}