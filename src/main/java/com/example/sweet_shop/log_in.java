package com.example.sweet_shop;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class log_in {

    @FXML
    private TextField username;

    @FXML
    private PasswordField  passwordField;

    @FXML
    private Button login;

    @FXML
    private Label Wrong_entry;
    @FXML
    private Button signin;

    @FXML
    public void user_login(ActionEvent event) throws IOException {
        checkLogin();
    }

    private void checkLogin() throws IOException {
        Main m = new Main();
        String user = username.getText();
        String pass = passwordField.getText();

        if(user.isEmpty() || pass.isEmpty()) {
            Wrong_entry.setText("please enter data");
            return;
        }

        if (user.equals("tahseen.c") && pass.equals("123")) {
            Wrong_entry.setText("success");
            if( user.endsWith(".c")){
            m.changeScene("cashier.fxml",1200,700);}
             else if(user.endsWith(".s")){
              m.changeScene("serviceStaffPage.fxml",600,400);
            }
             else if(user.endsWith(".A")){
                 m.changeScene("Accountant.fxml",600,400);
            }
             else
            { m.changeScene("managerPage.fxml",600,400);}
        } else {
            Wrong_entry.setText("wrong password or username");
        }
    }
    @FXML
    public void user_signin(ActionEvent event) throws IOException {
        checksignin();
    }
    private void checksignin() throws IOException {
        Main m = new Main();
        m.changeScene("signin.fxml",600,480);
    }

}
