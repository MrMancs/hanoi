package com.example.hanoi;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class HanoiController {
    @FXML public AnchorPane root;

    private Rectangle selectedRect;
    private double offsetX, offsetY;

    public void selectDisk(MouseEvent mouseEvent) {
        Rectangle selected = (Rectangle) mouseEvent.getSource();

        if (selectedRect != null && selectedRect != selected) {
            selectedRect.setStroke(null);
            selectedRect.setStrokeWidth(0);
        }

        if (selectedRect == selected) {
            selectedRect.setStroke(null);
            selectedRect = null;
            return;
        }

        selectedRect = selected;

        offsetX = mouseEvent.getSceneX() - selectedRect.getLayoutX();
        offsetY = mouseEvent.getSceneY() - selectedRect.getLayoutY();

        selected.setStroke(Color.BLACK);
        selected.setStrokeWidth(1);
    }

    public void moveDisk(MouseEvent mouseEvent){
        if (selectedRect == null) return;

        selectedRect.setLayoutX(mouseEvent.getSceneX() - offsetX);
        selectedRect.setLayoutY(mouseEvent.getSceneY() - offsetY);
    }

    public void endSelectDisk(MouseEvent mouseEvent) {

    }
}