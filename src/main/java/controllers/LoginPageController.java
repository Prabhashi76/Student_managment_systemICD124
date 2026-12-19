package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginPageController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Button btnSignIn;

    @FXML
    private Label lblMessage;

    @FXML
    public void btnSignInOnAction(ActionEvent actionEvent) {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            lblMessage.setText("Username සහ Password දෙකම දාන්න!");
            lblMessage.setStyle("-fx-text-fill: red;");
        } else if (username.equals("admin") && password.equals("1234")) {
            lblMessage.setText("Login Successful!");
            lblMessage.setStyle("-fx-text-fill: green;");
        } else {
            lblMessage.setText("Invalid Username or Password!");
            lblMessage.setStyle("-fx-text-fill: red;");
        }
    }
}


