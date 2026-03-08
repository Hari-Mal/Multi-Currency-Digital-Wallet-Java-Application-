/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_02.lab02_523598893;

import java.util.Random;

/**
 *
 * @author Nadeesha Samanmali
 */
public class ExchangeRateProviderImpl implements ExchangeRateProvider {

    private Random random = new Random();

    // Simulate fetching exchange rate between 0.5 and 1.0
    @Override
    public double getRate(String fromCurrency, String toCurrency) {
        double rate = 0.5 + (0.5 * random.nextDouble()); // Random rate between 0.5 and 1.0
        return Math.round(rate * 100.0) / 100.0; // Round to 2 decimal places
    }
}
