package org.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditController {
    @FXML
    private TextField txtPIP;
    @FXML
    private TextField txtPHONE;
    private Person person;
    @FXML
    private Button btnOk;
    @FXML
    private Button btnCancel;

    private Stage dialogStage;
    private boolean okClicked = false;
    public void setPerson(Person person) {
        this.person = person;
        txtPIP.setText(person.getPip());
        txtPHONE.setText(person.getPhone());
    }
    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }
    public boolean isOkClicked() {
        return okClicked;
    }
    @FXML
    private void handleOk() {
        person.setPip(txtPIP.getText());
        person.setPhone(txtPHONE.getText());
        okClicked = true;
        dialogStage.close();
    }
    @FXML
    private void handleCancel() {
        dialogStage.close();
    }

}
