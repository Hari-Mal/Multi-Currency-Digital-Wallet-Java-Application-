/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package lab_02.lab02_523598893;

/**
 *
 * @author Nadeesha Samanmali
 */    
    // Interface to fetch exchange rates between currencies

public interface ExchangeRateProvider {
    double getRate(String fromCurrency, String toCurrency); // Fetch exchange rate
}
    

