package org.example.financemanager;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    PieChart.Data balance = new PieChart.Data("Balance",3500);
    PieChart.Data savings = new PieChart.Data("Savings",1200);

    @FXML Label percentage;
    @FXML PieChart financePieChart;
    @FXML TextField savingsField;
    @FXML TextField balanceField;
    public void recalcPrcntg(){
        double savingsPrcntg = (savings.getPieValue()/balance.getPieValue())*100;
        long rounded =  Math.round(savingsPrcntg);
        percentage.setText("Savings: "+rounded+"%");
    }
    @FXML public void onBalanceChange(){
        balance.setPieValue(Double.parseDouble(balanceField.getText()));
        savings.setPieValue(Double.parseDouble(savingsField.getText()));
        recalcPrcntg();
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