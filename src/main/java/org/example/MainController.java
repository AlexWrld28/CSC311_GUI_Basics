package org.example;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

public class MainController {
    @FXML
    private ImageView sampleImageView;

    @FXML
    private PieChart interestChart;

    @FXML
    private Label statusLabel;

    @FXML
    private void initialize() {
        sampleImageView.setImage(buildSampleImage(320, 190));
        interestChart.setData(FXCollections.observableArrayList(
                new PieChart.Data("Label + CSS", 25),
                new PieChart.Data("Rotation", 15),
                new PieChart.Data("Controls", 25),
                new PieChart.Data("Shapes / Chart", 35)
        ));
    }

    @FXML
    private void handleActionButton(ActionEvent event) {
        statusLabel.setText("Button clicked: interactive view is working.");
    }

    private WritableImage buildSampleImage(int width, int height) {
        WritableImage image = new WritableImage(width, height);
        PixelWriter writer = image.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                double nx = (double) x / (double) (width - 1);
                double ny = (double) y / (double) (height - 1);
                Color color = Color.color(0.18 + (0.55 * nx), 0.24 + (0.48 * ny), 0.44 + (0.40 * (1.0 - nx)));
                writer.setColor(x, y, color);
            }
        }
        return image;
    }
}
