package com.example.hanoi;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class HanoiController {
    @FXML public AnchorPane root;

    @FXML public Pane board;

    @FXML public Rectangle peg1, peg2, peg3, disk3, disk2, disk1;
}