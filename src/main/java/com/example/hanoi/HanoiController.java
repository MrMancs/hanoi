package com.example.hanoi;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.List;

public class HanoiController {
    @FXML
    private Rectangle disk1, disk2, disk3;

    private List<Rectangle> disks;

    private Rectangle selectedRect;
    private double offsetX, offsetY;

    private final double[] rods = {100, 300, 500};

    private double originalX;
    private double originalY;

    private final double base = 260;
    private final double diskHeight = 20;

    public void initialize() {
        disks = List.of(disk1, disk2, disk3);
    }

    public void selectDisk(MouseEvent mouseEvent) {
        Rectangle selected = (Rectangle) mouseEvent.getSource();


        if (!isTop(selected)) {
            return;
        }


        if (selectedRect != null && selectedRect != selected) {
            selectedRect.setStroke(null);
            selectedRect.setStrokeWidth(0);
        }


        selectedRect = selected;

        originalX = selectedRect.getLayoutX();
        originalY = selectedRect.getLayoutY();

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
        if (selectedRect == null) return;

        int targetRod = nearestRod(selectedRect);
        Rectangle topOnTarget = topDisk(targetRod);

        if (topOnTarget != null && topOnTarget.getWidth() < selectedRect.getWidth()) {
            selectedRect.setLayoutX(originalX);
            selectedRect.setLayoutY(originalY);
            return;
        }

        selectedRect.setLayoutX(rods[targetRod] - selectedRect.getWidth() / 2);

        int count = countDisks(targetRod);

        selectedRect.setLayoutY(base - (count+1) * diskHeight);
    }

    private int getRodIndex (Rectangle rect) {
        double centerX = rect.getLayoutX() + rect.getWidth() / 2;

        for(int i = 0; i < rods.length; i++) {
            double snap = 40;
            if(Math.abs(centerX - rods[i]) < snap) {
                return i;
            }
        }

        return -1;
    }

    private boolean isTop(Rectangle rect) {
        int rod = getRodIndex(rect);
        if (rod == -1) return false;

        double y = rect.getLayoutY();

        for (Rectangle other : disks) {
            if (other == rect) continue;

            if (getRodIndex(other) == rod) {
                if (other.getLayoutY() < y) {
                    return false;
                }
            }
        }
        return true;
    }

    private int nearestRod(Rectangle rect) {
        double centerX = rect.getLayoutX() + rect.getWidth() / 2;

        int nearest = 0;
        double minDist = Math.abs(centerX - rods[0]);

        for (int i = 1; i < rods.length; i++) {
            double dist = Math.abs(centerX - rods[i]);
            if (dist < minDist) {
                minDist = dist;
                nearest = i;
            }
        }
        return nearest;
    }

    private int countDisks(int rodIndex) {
        int count = 0;
        for (Rectangle r : disks) {
            if (r == selectedRect) continue;

            if (getRodIndex(r) == rodIndex) {
                count++;
            }
        }
        return count;
    }

    private double getTopY(int rodIndex) {
        int count = countDisks(rodIndex);

        double disk_height = 20;
        return base - count * disk_height;
    }

    private Rectangle topDisk(int rodIndex) {
        Rectangle top = null;

        for (Rectangle r : disks) {
            if (r == selectedRect) continue;

            if (getRodIndex(r) == rodIndex) {
                if (top == null || r.getLayoutY() < top.getLayoutY()) {
                    top = r;
                }
            }
        }
        return top;
    }
}