package org.example.financemanager;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class HelloController {
    PieChart.Data balance = new PieChart.Data("Balance",3500);
    PieChart.Data savings = new PieChart.Data("Savings",1200);
    private int userId;

    @FXML Label percentage;
    @FXML PieChart financePieChart;
    @FXML TextField savingsField;
    @FXML TextField balanceField;
    @FXML Label usernameLabel;
    public void recalcPrcntg(){
        double savingsPrcntg = ((savings.getPieValue()/balance.getPieValue())*100)/2;
        long rounded =  Math.round(savingsPrcntg);
        percentage.setText("Savings: "+rounded+"%");
    }
    @FXML public void onUpload() throws SQLException {
        double balanceToUpd = Double.parseDouble(balanceField.getText());
        double savingsToUpd = Double.parseDouble(savingsField.getText());

        String update_query = "UPDATE finances SET balance = ?,savings = ? WHERE user_id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(update_query)){
            stmt.setDouble(1,balanceToUpd);
            stmt.setDouble(2,savingsToUpd);
            stmt.setInt(3,userId);

            int rowsUpdated = stmt.executeUpdate();

            if(rowsUpdated > 0){
                System.out.println("Record updated");
            }else{
                System.out.println("No records found");
            }
        };

    }
    @FXML public void onBalanceChange(){

        savings.setPieValue(Double.parseDouble(savingsField.getText()));
        balance.setPieValue(Double.parseDouble(balanceField.getText())-savings.getPieValue());
        recalcPrcntg();
    }
    public void setUserId(int userId, String userN, double b, double s){
        this.userId = userId;
        usernameLabel.setText(userN);
        balanceField.setText(Double.toString(b));
        savingsField.setText(Double.toString(s));
        onBalanceChange();
    }
@FXML public void initialize(){
    savingsField.setText(Double.toString(savings.getPieValue()));
    balanceField.setText(Double.toString(balance.getPieValue()));
    recalcPrcntg();
    financePieChart.setData(FXCollections.observableArrayList(balance,savings));
    balance.getNode().setStyle("-fx-pie-color: #3498db;");
    savings.getNode().setStyle("-fx-pie-color: #1abc9c;");
    financePieChart.setLegendVisible(false);
    financePieChart.setTitle("Finance Overview");
    financePieChart.setLabelsVisible(false);
    financePieChart.setClockwise(true);
    financePieChart.setStartAngle(90);
}

}