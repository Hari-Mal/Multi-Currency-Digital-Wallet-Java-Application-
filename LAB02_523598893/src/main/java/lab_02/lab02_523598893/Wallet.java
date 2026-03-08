/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_02.lab02_523598893;

/**
 *
 * @author Nadeesha Samanmali
 */


public abstract class Wallet {
    protected String walletId; // Unique identifier for the wallet
    protected double balance;  // Current balance in the wallet

    // Constructor
    public Wallet(String walletId, double balance) {
        this.walletId = walletId;
        this.balance = balance;
    }

    // Abstract methods
    public abstract void loadMoney(double amount);  // Load money into wallet
    public abstract void spendMoney(double amount); // Spend money from wallet
    public abstract void displayWalletInfo();       // Display wallet information
}

