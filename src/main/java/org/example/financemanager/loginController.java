package org.example.financemanager;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class loginController {

    @FXML TextField loginField;
    @FXML TextField passwordField;
    @FXML Button login_btn;

    @FXML
    public void attemptLogin() throws SQLException, IOException {
        String usernameInput = loginField.getText();
        String passwordInput = passwordField.getText();

        String login_query = "SELECT * FROM users WHERE username = ? AND password = ?";


        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(login_query)) {

            stmt.setString(1, usernameInput);
            stmt.setString(2, passwordInput);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("id");
                String userN = rs.getString("username");
                System.out.println("Login successful");
                String retrieveBalanceQuery = "SELECT * from finances where user_id ="+userId+";";
                PreparedStatement stmt2 = conn.prepareStatement(retrieveBalanceQuery);
                ResultSet rs2 = stmt2.executeQuery();
                if (rs2.next()){
                    double balance = rs2.getDouble("balance");
                    double savings = rs2.getDouble("savings");

                    // Load main window
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
                    Scene mainScene = new Scene(fxmlLoader.load(), 1280, 720);
                    mainScene .getStylesheets().add(getClass().getResource("style.css").toExternalForm());
                    Stage mainStage = new Stage();
                    mainStage.setScene(mainScene);
                    mainStage.show();

                    HelloController helloCOntroller = fxmlLoader.getController();
                    helloCOntroller.setUserId(userId,userN,balance,savings);

                    // Close the login window
                    Stage loginStage = (Stage) ((Node) login_btn).getScene().getWindow();
                    loginStage.close();
                }


            } else {
                System.out.println("Invalid username or password");
            }
        }
    }

}