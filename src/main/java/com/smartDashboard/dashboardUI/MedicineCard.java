package com.smartDashboard.dashboardUI;

import com.smartDashboard.model.MedicineData;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class MedicineCard extends VBox {
    private final Label weightLabel = new Label("0.0 g");
    private final Label  amountLabel = new Label("0");
    private final Label lastUpdatedLabel = new Label("Last Updated: 00:00:00  dd/mm");

    public MedicineCard(String name, String iconPath) {

        getStyleClass().add("medicine-card");
        setSpacing(15);

        ImageView imageView = createIconView(iconPath);
        Label nameLabel = createNameLabel(name);
        VBox weightBox = createDataBox("Weight",weightLabel);
        VBox amountBox = createDataBox("Amount",amountLabel);
        lastUpdatedLabel.getStyleClass().add("last-updated");
        getChildren().addAll(imageView, nameLabel, weightBox, amountBox, lastUpdatedLabel);

    }

    private ImageView createIconView(String iconPath) {
        ImageView imageView = new ImageView();
        try{

            Image image = new Image(getClass().getResourceAsStream(iconPath));
            imageView.setImage(image);
            imageView.setFitWidth(32);
            imageView.setFitHeight(32);
            imageView.setPreserveRatio(true);
        }
        catch (Exception e){ System.out.println("ICON NOT FOUND: " + e.getMessage()); }

        return imageView;
    }

    private Label createNameLabel(String name) {
        String formattedName ="";

        if(name!=null && !name.isEmpty()) {
        formattedName =name.substring(0, 1).toUpperCase() + name.substring(1);
        }
        else{ formattedName="unknown";}

        Label nameLabel = new Label(formattedName);
        nameLabel.getStyleClass().add("medicine-name");

        return nameLabel;
    }

    private VBox createDataBox(String titleText, Label valueLabel) {
        VBox dataBox = new VBox();
        Label titleLabel = new Label(titleText);
        titleLabel.getStyleClass().add("medicine-data");
        valueLabel.getStyleClass().add("data-value");
        dataBox.getChildren().addAll(titleLabel, valueLabel);
        return dataBox;

    }


    public void updateData(MedicineData data) {
        weightLabel.setText(data.getWeight() + " g");
        amountLabel.setText(String.valueOf(data.getAmount()));

        if(data.getLastUpdated() != null){ lastUpdatedLabel.setText("Last Updated:" + data.getLastUpdated());};

    }

}