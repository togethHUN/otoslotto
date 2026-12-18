package com.example;



import java.util.HashSet;
import java.util.Set;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;

public class LotteryController {

    @FXML
    private TextField countField;

    @FXML
    private GridPane gridLottery;

    Set<Integer> numberSet = new HashSet<>();

    @FXML
    void initialize() {
        System.out.println("Start...");

        gridLottery.getColumnConstraints().clear();
        gridLottery.getRowConstraints().clear();
        countField.setText("0");

        int columnNumber = 10;
        for (int i = 1; i <= 90; i++) {
            CheckBox cb = new CheckBox(String.valueOf(i));
            cb.setPrefWidth(50);
            cb.setPrefHeight(35);
            cb.setOnAction(this::handlerCheckBoxAction);
            int column = (i - 1) % columnNumber;
            int row = (i - 1) / columnNumber;
            gridLottery.add(cb, column, row);
        }

    }

    private void handlerCheckBoxAction(ActionEvent event) {
        CheckBox source = (CheckBox) event.getSource();
        int selectedNumber = Integer.parseInt(source.getText());
        System.out.println(selectedNumber);

        boolean selected = source.isSelected();
        if(selected) {
            if(numberSet.size() < 5) {
                numberSet.add(selectedNumber);
            }
        }else {
            numberSet.remove(selectedNumber);
        }
        System.out.println(numberSet);
        int count = numberSet.size();
        
        
        countField.setText(String.valueOf(count));

    }

    @FXML
    void onClickAboutButton(ActionEvent event) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Otoslotto");
        alert.setContentText("Otoslotto\nVerzió: 1.0\nSzerző: Tóth Gergely\n Csoport: Szoft/II/N\n");
        alert.initOwner(App.currentStage);
        alert.show();
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void onClickSaveButton(ActionEvent event) {
        StringBuffer sb = new StringBuffer();
        int count = 0;
        for(Integer number : numberSet) {
            sb.append(number);
            if(numberSet.size()-1 > count) {
                sb.append(":");
            }
            count++;
        }
        System.out.println(sb);
        Store.writeNumbers(sb.toString());
    }

}
