package org.example.loancalculator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private TextField interestRate;
    @FXML
    private TextField numYears;
    @FXML
    private TextField loanAmount;
    @FXML
    private TextField monthlyPayment;
    @FXML
    private TextField totalPayment;

    @FXML
    protected void onCalcButtonClick() {
        double interest = 0;
        int years = 0;
        double loan = 0;
        int numPayments = 0;
        double monthly = 0;
        double total = 0;
        double monthRate = 0;
        double term = 0;

        //attempts to retrieve the values entered into each textfield and parse them as integers
        try {
            interest = Double.parseDouble(interestRate.getText());
            years = Integer.parseInt(numYears.getText());
            loan = Double.parseDouble(loanAmount.getText());

        //informs the user that unparseable info was entered into one of the textfields
        }catch (NumberFormatException e){
            totalPayment.setText("Invalid Info Entered!");
        }

        //monthly rate calculated from the annual rate
        monthRate = (interest / 100) / 12;

        //total number of payments throughout the loan
        numPayments = years * 12;

        //calculate the exponential term of the loan equation using Math.pow()
        term = Math.pow(1 + monthRate, numPayments);

        //monthlyPayment calculation
        //if monthly interest rate is 0
        if(monthRate == 0){
            monthly = loan / numPayments;
            total = loan;
        }else{
            //using formula for a non-zero interest rate
            monthly = loan * (monthRate * term) / (term - 1);
            total = monthly * numPayments;
        }
        //displays rounded monthly payment and total payments to the user
        monthlyPayment.setText(String.format("%.2f", monthly));
        totalPayment.setText(String.format("%.2f", total));

    }
}