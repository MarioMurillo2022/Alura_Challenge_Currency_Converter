package com.alura.currencyConverter.app;

import com.alura.currencyConverter.model.Currency;
import com.alura.currencyConverter.model.Menu;
import com.alura.currencyConverter.service.CurrencyService;

public class Main {

    public static void main(String[] args) {

        CurrencyService service = new CurrencyService();
        Menu menu = new Menu(service);
        menu.showMenu();

    }

}
