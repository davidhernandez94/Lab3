/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab4;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 *
 * @author David Hernandez
 */
public class Lab4 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * creates a stage where users can create an account
     * @param stage stage of application
     */
    @Override
    public void start(Stage stage) {
        // setting up root borderpane and gridpane
        GridPane gp = new GridPane();
        BorderPane root = new BorderPane(gp);
        gp.setAlignment(Pos.CENTER);
        gp.setPadding(new Insets(20, 20, 20, 20));
        gp.setHgap(15);
        gp.setVgap(15);
        
        // initializing actors of the scene
        Label fName = new Label("first name:");
        Label lName = new Label("last name:");
        Label email= new Label("email:");
        Label password = new Label("password");
        TextField text1 = new TextField();
        TextField text2 = new TextField();
        TextField text3 = new TextField();
        PasswordField pwField = new PasswordField();
        Button register = new Button("register");
        Button clear = new Button("clear");
        Label label = new Label("");
        
        // adding actors to gridpane
        gp.add(fName, 0, 0);
        gp.add(text1, 1, 0);
        gp.add(lName, 0, 1);
        gp.add(text2, 1, 1);
        gp.add(email, 0, 2);
        gp.add(text3, 1, 2);
        gp.add(password, 0, 3);
        gp.add(pwField, 1, 3);
        gp.add(register, 0, 4);
        gp.add(clear, 1, 4);
        gp.add(label, 0, 5, 2, 1);
        
        // default disables the register button
        register.setDisable(true);
        
        // clear button clears all fields 
        clear.setOnMouseReleased(eh -> {
            text1.clear();
            text2.clear();
            text3.clear();
            pwField.clear();
            register.setDisable(true);
            label.setText("");
        });
        
        // enables register button when all fields aren't empty
        EventHandler textFieldHandler = new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent t) {
                if (!text1.getText().isEmpty() && 
                        !text2.getText().isEmpty() && 
                        !text3.getText().isEmpty() &&
                        !pwField.getText().isEmpty()) {
                    register.setDisable(false);
                } else {
                    register.setDisable(true);
                }
            }
        };
        
        // checks validity of password and email when register is pressed
        EventHandler registerHandler = new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent t) {
                if (text3.getText().contains("@") && 
                        text3.getText().matches("[a-z0-9A-Z]+@[a-zA-Z0-9]+.[a-zA-Z0-9]+") && 
                        (pwField.getText().matches(".*\\d.*[a-zA-Z].*") || pwField.getText().matches(".*[a-zA-Z].*\\d.*"))) {
                    label.setText("Welcome!");
                } else {
                    label.setText("invalid");
                }
            }
        };
        
        // call handlers
        text1.setOnKeyReleased(textFieldHandler);
        text2.setOnKeyReleased(textFieldHandler);
        text3.setOnKeyReleased(textFieldHandler);
        pwField.setOnKeyReleased(textFieldHandler);
        register.setOnMouseReleased(registerHandler);
        
        // show stage
        stage.setTitle("User Registration Form");
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
