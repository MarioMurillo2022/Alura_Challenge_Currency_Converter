package com.alura.currencyConverter.service;

import com.alura.currencyConverter.client.ExchangeRateClient;
import com.alura.currencyConverter.model.Currency;

public class CurrencyService {

    private final ExchangeRateClient client;

    public CurrencyService() {
        this.client = new ExchangeRateClient();
    }

    public Currency convert (String baseCode, String targetCode, double amount){
        return client.exchangeRate(baseCode, targetCode, amount);
    }


}
