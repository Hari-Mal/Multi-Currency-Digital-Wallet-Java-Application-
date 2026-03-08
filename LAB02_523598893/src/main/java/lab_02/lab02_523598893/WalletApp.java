/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package lab_02.lab02_523598893;

/**
 *
 * @author Nadeesha Samanmali
 */

//Main Class
public class WalletApp {

  
    public static void main(String[] args) {
        // Create a wallet with initial balance
        WalletImpl myWallet = new WalletImpl("WALLET001", 5000.0);

        // Display initial wallet info
        System.out.println("Initial Wallet Information:");
        myWallet.displayWalletInfo();
        System.out.println();

        // Load money
        myWallet.loadMoney(500.0);
        myWallet.displayWalletInfo();
        System.out.println();

        // Spend money
        myWallet.spendMoney(500.0);
        myWallet.displayWalletInfo();
        System.out.println();

        // Convert currency
        ExchangeRateProvider provider = new ExchangeRateProviderImpl();
        double converted = myWallet.convertFunds(500, "RS", "DOLLERS", provider);
        System.out.println("Converted amount: " + converted + " DOLLERS");
        System.out.println();

        // Final wallet info
        System.out.println("Final Wallet Information:");
        myWallet.displayWalletInfo();
    }
}


