package bookapp;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.io.RandomAccessFile;

import static bookapp.MainBookApp.changeScene;

public class SignInController {
    @FXML
    public TextField emailField;

    @FXML
    public PasswordField passwordField;

    @FXML
    public void signIn(){
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()){
            System.out.println("Please enter a username and password!");
            return;
        }
        boolean userFound = false;
        try {
            RandomAccessFile txtFile = new RandomAccessFile("users.txt", "r");
            String line;

            while ((line = txtFile.readLine()) != null) {

                String[] user = line.split(",");
                String savedEmail = user[1];
                String savedPassword = user[2];

                if (email.equals(savedEmail) && password.equals(savedPassword)) {
                    userFound = true;
                    break;
                }
            }

            txtFile.close();

        }catch (IOException e) {
            System.out.println("Error reading file.");
            e.printStackTrace();
        }

        if (userFound) {
            System.out.println("Login Successful!");
            changeScene("Dashboard");
        } else {
            System.out.println("Invalid Email or Password!");
        }
    }

    @FXML
    public void NewSignup() {
        changeScene("SignUP");

    }
}