package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class MainController {

    @FXML
    private Button addButton;

    @FXML
    private Button delButton;

    @FXML
    private TextField fruitField;

    @FXML
    private ListView<String> list;

    @FXML
    private Button saveButton;

    @FXML
    public void initialize() {
        initEvent();
        String[] content = { "alma", "körte", "barack", "szilva" };
        list.getItems().addAll(content);
    }

    private void initEvent() {
        addButton.setOnAction(e -> onClickAddButton());
        delButton.setOnAction(e -> onClickDelButton());
        saveButton.setOnAction(e -> onClickModifyButton());
        list.setOnMouseClicked(e -> onClickList(e));
    }

    private void onClickAddButton() {
        System.out.println("Hozzáadás...");
        list.getItems().add(fruitField.getText());
        fruitField.setText("");
    }

    private void onClickModifyButton() {
        int index = list.getSelectionModel().getSelectedIndex();
        list.getItems().set(index, fruitField.getText());
        fruitField.setText("");
        list.setDisable(false);
    }

    private void onClickDelButton() {
        int index = list.getSelectionModel().getSelectedIndex();
        list.getItems().remove(index);
    }

    private void onClickList(MouseEvent e) {
        if (e.getClickCount() == 2 &&
                e.getButton().equals(MouseButton.PRIMARY)) {
            String selected = list.getSelectionModel().getSelectedItem();
            fruitField.setText(selected);
            list.setDisable(true);
        }
    }

}
