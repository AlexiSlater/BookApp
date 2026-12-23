package bookapp;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.io.RandomAccessFile;

import static bookapp.MainBookApp.changeScene;

public class SignUpController {
    @FXML
    public TextField nameField;

    @FXML
    public TextField emailField;

    @FXML
    public PasswordField passwordField;

    @FXML
    public void signUp(){
        String email = emailField.getText();
        String password = passwordField.getText();
        String name = nameField.getText();

        if (email.isEmpty() || password.isEmpty()){
            System.out.println("Please enter for all fields!");
            return;
        }

        try {
            RandomAccessFile txtFile = new RandomAccessFile("users.txt", "rw");
            txtFile.seek(txtFile.length());

            txtFile.writeBytes(name + "," + email + "," + password + "\n" );
            txtFile.close();
            System.out.println("Account created!");
            MainBookApp.changeScene("SignIn");

        }catch (IOException e) {
            System.out.println("Error with creating account.");
            e.printStackTrace();
        }
    }

    @FXML
    public void NewSignIn() {
        MainBookApp.changeScene("SignIn");

    }
}