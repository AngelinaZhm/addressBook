package org.example.demo;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {
    private CollectionAddressBook addressBookImpl = new CollectionAddressBook();
    @FXML
    private Label labelCount;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnDelete;
    @FXML
    private Button btnEdit;
    @FXML
    private Button btnSearch;
    @FXML
    private TextField txtSearch;
    @FXML
    private TableView<Person> tableAdressBook;
    @FXML
    private TableColumn<Person, String> columnPIP;
    @FXML
    private TableColumn<Person, String> columnPhone;
    @FXML
    private Parent editRoot;
    private Stage editDialogStage;

    private EditController editController;


    @FXML
    public void initialize() {
        columnPIP.setCellValueFactory(new PropertyValueFactory<Person, String>("pip"));
        columnPhone.setCellValueFactory(new PropertyValueFactory<Person, String>("phone"));
        addressBookImpl.getPersonList().addListener(new ListChangeListener<Person>() {
            @Override
            public void onChanged(Change<? extends Person> c) {
                updateCountLabel();
            }
        });
        addressBookImpl.fillTestData();
        tableAdressBook.setItems(addressBookImpl.getPersonList());
    }

    private void updateCountLabel() {
        labelCount.setText("Кількість записів: " + addressBookImpl.getPersonList().size());
    }

    @FXML
    void deleteRecord(ActionEvent event) {
        Person selectedPerson = tableAdressBook.getSelectionModel().getSelectedItem();
        if (selectedPerson == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Попередження");
            alert.setHeaderText("Немає вибраного запису");
            alert.setContentText("Будь ласка, виберіть запис у таблиці для видалення.");
            alert.showAndWait();
            return;
        }
        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Підтвердження видалення");
        confirmationAlert.setHeaderText(null);
        confirmationAlert.setContentText("Ви впевнені, що хочете видалити цей запис?");
        confirmationAlert.initOwner(((Node) event.getSource()).getScene().getWindow());

        confirmationAlert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                addressBookImpl.delete(selectedPerson);
                tableAdressBook.refresh();
                updateCountLabel();
            }
        });

    }

    @FXML
    void openNewWindow() {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("test.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load(), 800, 400);
            stage.setTitle("Test");
            stage.setScene(scene);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnAdd.getScene().getWindow());

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    void openNewWindowOtherLabs() {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/org/example/demo/other.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load(), 600, 400);
            stage.setTitle("Other Labs");
            stage.setScene(scene);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnSearch.getScene().getWindow());

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void showDialog(ActionEvent event) {
        Person selectedPerson = tableAdressBook.getSelectionModel().getSelectedItem();
        if (selectedPerson == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Попередження");
            alert.setHeaderText("Немає вибраного запису");
            alert.setContentText("Будь ласка, виберіть запис у таблиці для редагування.");
            alert.showAndWait();
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("edit.fxml"));
            Parent root = loader.load();
            EditController editController = loader.getController();
            Stage stage = new Stage();
            stage.setTitle("Редагування запису");
            stage.setResizable(false);
            stage.setScene(new Scene(root));
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node) event.getSource()).getScene().getWindow());

            editController.setDialogStage(stage);
            editController.setPerson(selectedPerson);

            stage.showAndWait();

            if (editController.isOkClicked()) {
                tableAdressBook.refresh();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    void addPerson(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("edit.fxml"));
            Parent root = loader.load();

            EditController editController = loader.getController();

            Person newPerson = new Person("","");
            Stage stage = new Stage();
            stage.setTitle("Додавання запису");
            stage.setResizable(false);
            stage.setScene(new Scene(root));
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node) event.getSource()).getScene().getWindow());

            editController.setDialogStage(stage);
            editController.setPerson(newPerson);

            stage.showAndWait();

            if (editController.isOkClicked()) {
                addressBookImpl.add(newPerson);
                tableAdressBook.refresh();
                updateCountLabel();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}