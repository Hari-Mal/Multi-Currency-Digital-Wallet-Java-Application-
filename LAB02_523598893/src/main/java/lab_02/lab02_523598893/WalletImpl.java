/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_02.lab02_523598893;

/**
 *
 * @author Nadeesha Samanmali
 */



public class WalletImpl extends Wallet {

    // Constructor
    public WalletImpl(String walletId, double balance) {
        super(walletId, balance);
    }

    // Load money into wallet
    @Override
    public void loadMoney(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " has been loaded into wallet.");
        } else {
            System.out.println("Invalid amount. Cannot load money.");
        }
    }

    // Spend money from wallet
    @Override
    public void spendMoney(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(amount + " has been spent from wallet.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Display wallet information
    @Override
    public void displayWalletInfo() {
        System.out.println("Wallet ID: " + walletId);
        System.out.println("Current Balance: " + balance);
    }

    // Convert funds from one currency to another using the provided exchange rate
    public double convertFunds(double amount, String fromCurrency, String toCurrency, ExchangeRateProvider provider) {
        double rate = provider.getRate(fromCurrency, toCurrency); // Get exchange rate
        double convertedAmount = amount * rate;
        System.out.println(amount + " " + fromCurrency + " = " + convertedAmount + " " + toCurrency + " at rate " + rate);
        return convertedAmount;
    }
}
    

