package com.alura.currencyConverter.model;

import com.alura.currencyConverter.service.CurrencyService;

import java.util.Scanner;

public class Menu {

    private final CurrencyService service;
    private final Scanner scanner;

    public Menu(CurrencyService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        boolean salir = false;

        String menuOptions = """
        === Conversor de Monedas ===
        Sea bienvenido al conversor de moneda =]
        
        1. USD → HNL
        2. HNL → USD
        3. USD → GBP
        4. USD → EUR
        5. USD → COP
        6. EUR → HNL
        7. Salir
        *Elija una opción válida*
        """;

        while (!salir) {

            System.out.println(menuOptions);

            int option= scanner.nextInt();
            double amount;

            switch (option) {
                case 1 -> procesarConversion("USD", "HNL");
                case 2 -> procesarConversion("HNL", "USD");
                case 3 -> procesarConversion("USD", "GBP");
                case 4 -> procesarConversion("USD", "EUR");
                case 5 -> procesarConversion("USD", "COP");
                case 6 -> procesarConversion("EUR", "HNL");
                case 7 -> {
                    salir = true;
                    System.out.println("Saliendo...");
                }
                default -> System.out.println("Opción inválida");
            }

        }

    }

    private void procesarConversion(String base, String target) {
        System.out.print("Ingrese el valor que deseas convertir: ");
        double amount = scanner.nextDouble();
        Currency result = service.convert(base, target, amount);
        System.out.printf(
                "El valor de %.2f [%s] corresponde al valor final de =>>>> %.2f [%s]%n",
                amount,
                result.base_code(),
                result.conversion_result(),
                result.target_code()
        );
    }

}
